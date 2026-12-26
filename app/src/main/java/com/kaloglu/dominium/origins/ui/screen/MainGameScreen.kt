package com.kaloglu.dominium.origins.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.kaloglu.dominium.origins.game.BuildingType
import com.kaloglu.dominium.origins.game.GameViewModel
import com.kaloglu.dominium.origins.map.MapView
import com.kaloglu.dominium.origins.ui.components.*
import com.kaloglu.dominium.origins.ui.theme.DominiumTheOriginsTheme

enum class GamePanelType {
    BUILDINGS, WORKERS, MILITARY, UPGRADES, AGE_AND_OBJECTIVES
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainGameScreen(
    viewModel: GameViewModel,
    modifier: Modifier = Modifier
) {
    val gameState by viewModel.gameState.collectAsState()
    var activePanel by remember { mutableStateOf<GamePanelType?>(null) }
    var pendingBuilding by remember { mutableStateOf<BuildingType?>(null) }
    var builderCoordinates by remember { mutableStateOf<Pair<Int, Int>?>(null) }
    var placementMessage by remember { mutableStateOf<String?>(null) }
    val selectedTile = gameState.mapGrid.tiles.firstOrNull { it.isSelected }
    val selectedBuilding = selectedTile?.takeIf { it.building != null }
    val selectedWorker = selectedTile?.takeIf { it.workersCount > 0 }
    val selectedWorkerIsIdle = selectedWorker != null &&
        gameState.idleWorkers > 0 &&
        gameState.mapGrid.workerTaskAt(selectedWorker.x, selectedWorker.y) == null

    fun chooseBuilding(type: BuildingType) {
        val builder = selectedWorker
        if (builder == null || !selectedWorkerIsIdle) {
            placementMessage = "İnşaat için seçili hücrede boş bir köylü olmalı."
            return
        }
        builderCoordinates = builder.x to builder.y
        pendingBuilding = type
        placementMessage = "Yer seç: ${type.name} için boş ${type.footprint.first}x${type.footprint.second} alanına dokun."
        activePanel = null
    }

    Box(
        modifier = modifier.fillMaxSize()
    ) {
        // 1. Full-Screen Tactical Map Viewport
        MapView(
            mapGrid = gameState.mapGrid,
            gameState = gameState,
            onTileClick = { tile ->
                val buildingType = pendingBuilding
                if (buildingType != null) {
                    val builder = builderCoordinates
                    val started = builder?.let {
                        viewModel.startConstruction(
                            buildingType,
                            tile.x,
                            tile.y,
                            it.first,
                            it.second
                        )
                    } ?: false
                    if (started) {
                        pendingBuilding = null
                        builderCoordinates = null
                        placementMessage = null
                    } else {
                        placementMessage = "Bu alan uygun değil veya işçi/kaynak yetersiz."
                    }
                } else {
                    placementMessage = null
                    viewModel.selectTile(tile)
                }
            },
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 120.dp)
        )

        // 2. Top Floating HUD (Resource Bar & Attack Banner)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 8.dp, vertical = 4.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            ResourceBar(
                state = gameState,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
            )

            if (gameState.isUnderAttack) {
                BattleNotificationBanner(
                    state = gameState,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        placementMessage?.let { message ->
            Surface(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .statusBarsPadding()
                    .padding(top = 132.dp)
                    .padding(horizontal = 16.dp),
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f)
            ) {
                Text(
                    text = message,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        // 3. Bottom Floating Action Bar (Clash / AoS Style Dock)
        Surface(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(bottom = 16.dp),
            shape = RoundedCornerShape(28.dp),
            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f),
            tonalElevation = 8.dp,
            shadowElevation = 8.dp
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                if (selectedBuilding != null) {
                    val building = selectedBuilding.building!!
                    val project = gameState.constructionProjects.firstOrNull {
                        it.x == selectedBuilding.x && it.y == selectedBuilding.y
                    }
                    val remainingSeconds = project?.let {
                        ((it.totalHealth - it.healthBuilt).coerceAtLeast(0.0) /
                            (gameState.constructionHealthPerSecond * it.builderCount))
                    }
                    Text(
                        text = if (project == null) {
                            "${building.name} · Can ${selectedBuilding.buildingHealth}/${building.maxHealth}"
                        } else {
                            "${building.name} · İnşaat ${(project.progress * 100).toInt()}% · " +
                                "${"%.1f".format(remainingSeconds)} sn"
                        },
                        modifier = Modifier.padding(top = 8.dp),
                        style = MaterialTheme.typography.labelMedium
                    )
                }
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (selectedWorker != null) {
                        RtsActionButton(
                            icon = Icons.Rounded.Group,
                            label = "Görev",
                            badge = "${gameState.idleWorkers}",
                            badgeColor = MaterialTheme.colorScheme.error,
                            onClick = { activePanel = GamePanelType.WORKERS }
                        )
                        if (selectedWorkerIsIdle) {
                            RtsActionButton(
                                icon = Icons.Rounded.Build,
                                label = "Bina",
                                onClick = { activePanel = GamePanelType.BUILDINGS }
                            )
                        }
                    }
                    when (selectedBuilding?.takeUnless { it.isUnderConstruction }?.building) {
                        BuildingType.TOWN_CENTER -> RtsActionButton(
                            icon = Icons.Rounded.Group,
                            label = "Köylü",
                            onClick = { activePanel = GamePanelType.WORKERS }
                        )
                        BuildingType.BARRACKS -> RtsActionButton(
                            icon = Icons.Rounded.Shield,
                            label = "Asker",
                            onClick = { activePanel = GamePanelType.MILITARY }
                        )
                        BuildingType.BLACKSMITH -> RtsActionButton(
                            icon = Icons.Rounded.Build,
                            label = "Geliştir",
                            onClick = { activePanel = GamePanelType.UPGRADES }
                        )
                        BuildingType.UNIVERSITY -> RtsActionButton(
                            icon = Icons.Rounded.Build,
                            label = "Araştır",
                            onClick = { activePanel = GamePanelType.UPGRADES }
                        )
                        else -> Unit
                    }
                    RtsActionButton(
                        icon = Icons.Rounded.Flag,
                        label = "Çağ / Hedef",
                        badge = gameState.currentAge.take(3),
                        onClick = { activePanel = GamePanelType.AGE_AND_OBJECTIVES }
                    )
                }
            }
        }

        // 4. Collapsible Bottom Sheets for Panels
        if (activePanel != null) {
            ModalBottomSheet(
                onDismissRequest = { activePanel = null },
                containerColor = MaterialTheme.colorScheme.surface,
                sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .heightIn(max = 550.dp)
                ) {
                    when (activePanel) {
                        GamePanelType.BUILDINGS -> {
                            BuildingPanel(
                                state = gameState,
                                onBuildTownCenter = { chooseBuilding(BuildingType.TOWN_CENTER) },
                                onBuildWoodcutterCamp = { chooseBuilding(BuildingType.WOODCUTTER_CAMP) },
                                onBuildMine = { chooseBuilding(BuildingType.MINE) },
                                onBuildBarracks = { chooseBuilding(BuildingType.BARRACKS) },
                                onBuildFarm = { chooseBuilding(BuildingType.FARM) },
                                onBuildHouse = { chooseBuilding(BuildingType.HOUSE) },
                                onBuildBlacksmith = { chooseBuilding(BuildingType.BLACKSMITH) },
                                onBuildUniversity = { chooseBuilding(BuildingType.UNIVERSITY) },
                                onAddBuilder = { x, y -> viewModel.addConstructionWorker(x, y) }
                            )
                        }
                        GamePanelType.WORKERS -> {
                            WorkerPanel(
                                state = gameState,
                                onAssign = { viewModel.assignWorker(it) },
                                onUnassign = { viewModel.unassignWorker(it) },
                                onGatherFood = { viewModel.gatherFood() },
                                onGatherWood = { viewModel.gatherWood() },
                                onGatherStone = { viewModel.gatherStone() },
                                onGatherGold = { viewModel.gatherGold() },
                                onTrainPeasant = { viewModel.trainPeasant() },
                                allowPeasantTraining = selectedBuilding?.building == BuildingType.TOWN_CENTER
                            )
                        }
                        GamePanelType.MILITARY -> {
                            MilitaryPanel(
                                state = gameState,
                                onTrainClubman = { viewModel.trainClubman() },
                                onTrainSpearman = { viewModel.trainSpearman() }
                            )
                        }
                        GamePanelType.UPGRADES -> {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                when (selectedBuilding?.building) {
                                    BuildingType.BLACKSMITH -> {
                                        Text("Demirci Geliştirmeleri", style = MaterialTheme.typography.titleMedium)
                                        Text("Sopalı: ${gameState.clubmanDamage} hasar · " +
                                            "${gameState.clubmanAttackIntervalMillis / 1_000.0} sn")
                                        Button(
                                            onClick = { viewModel.researchMeleeTraining() },
                                            enabled = !gameState.meleeUpgradeResearched &&
                                                gameState.food >= 100.0 && gameState.gold >= 100.0
                                        ) {
                                            Text("Yakın Dövüş · +1 hasar (100 yemek, 100 altın)")
                                        }
                                        Button(
                                            onClick = { viewModel.researchAgilityTraining() },
                                            enabled = !gameState.agilityUpgradeResearched &&
                                                gameState.food >= 100.0 && gameState.wood >= 100.0
                                        ) {
                                            Text("Çeviklik · 1,9 sn saldırı aralığı (100 yemek, 100 odun)")
                                        }
                                        Text(
                                            "Çekiç hızı: ${5.0 * (1.0 + 0.1 * gameState.hammerUpgradeLevel)} darbe/sn"
                                        )
                                        Button(
                                            onClick = { viewModel.researchHammerUpgrade() },
                                            enabled = gameState.hammerUpgradeLevel < 3 &&
                                                gameState.food >= 100.0 && gameState.gold >= 100.0
                                        ) {
                                            Text(
                                                "Çekiç Geliştirmesi ${gameState.hammerUpgradeLevel}/3 · " +
                                                    "+%10 (100 yemek, 100 altın)"
                                            )
                                        }
                                    }
                                    BuildingType.UNIVERSITY -> {
                                        Text("Üniversite Araştırmaları", style = MaterialTheme.typography.titleMedium)
                                        Text(
                                            "Darbe başına can: " +
                                                "${2.0 * (1.0 + 0.1 * gameState.architectureUpgradeLevel)}"
                                        )
                                        Button(
                                            onClick = { viewModel.researchArchitectureUpgrade() },
                                            enabled = gameState.architectureUpgradeLevel < 3 &&
                                                gameState.food >= 100.0 && gameState.wood >= 100.0
                                        ) {
                                            Text(
                                                "Mimarlık ${gameState.architectureUpgradeLevel}/3 · " +
                                                    "+%10 (100 yemek, 100 odun)"
                                            )
                                        }
                                    }
                                    else -> Unit
                                }
                            }
                        }
                        GamePanelType.AGE_AND_OBJECTIVES -> {
                            Column(
                                verticalArrangement = Arrangement.spacedBy(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                PlayerObjectivesCard(state = gameState)
                                AgeUpSection(
                                    state = gameState,
                                    onAgeUp = { viewModel.advanceAge() }
                                )
                            }
                        }
                        else -> {}
                    }
                }
            }
        }
    }
}

@Composable
private fun RtsActionButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    badge: String? = null,
    badgeColor: Color = MaterialTheme.colorScheme.primary,
    onClick: () -> Unit
) {
    Box {
        FilledTonalButton(
            onClick = onClick,
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall
                )
            }
        }

        if (badge != null) {
            Badge(
                containerColor = badgeColor,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 4.dp, y = (-4.dp))
            ) {
                Text(
                    text = badge,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onError
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true, device = Devices.PHONE)
@Composable
fun MainGameScreenPreview() {
    DominiumTheOriginsTheme {
        MainGameScreen(viewModel = GameViewModel())
    }
}
