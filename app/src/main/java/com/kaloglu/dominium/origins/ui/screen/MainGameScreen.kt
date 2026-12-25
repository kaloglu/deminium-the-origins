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
import com.kaloglu.dominium.origins.game.GameViewModel
import com.kaloglu.dominium.origins.map.MapView
import com.kaloglu.dominium.origins.ui.components.*
import com.kaloglu.dominium.origins.ui.theme.DominiumTheOriginsTheme

enum class GamePanelType {
    BUILDINGS, WORKERS, MILITARY, AGE_AND_OBJECTIVES
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainGameScreen(
    viewModel: GameViewModel,
    modifier: Modifier = Modifier
) {
    val gameState by viewModel.gameState.collectAsState()
    var activePanel by remember { mutableStateOf<GamePanelType?>(null) }

    Box(
        modifier = modifier.fillMaxSize()
    ) {
        // 1. Full-Screen Tactical Map Viewport
        MapView(
            mapGrid = gameState.mapGrid,
            gameState = gameState,
            onTileClick = { tile ->
                viewModel.selectTile(tile)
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

            if (gameState.isUnderAttack || gameState.aiActionLog.isNotBlank()) {
                BattleNotificationBanner(
                    state = gameState,
                    modifier = Modifier.fillMaxWidth()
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
            Row(
                modifier = Modifier
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Buildings Button
                RtsActionButton(
                    icon = Icons.Rounded.Castle,
                    label = "Bina",
                    badge = if (gameState.townCenters == 0) "1" else null,
                    onClick = { activePanel = GamePanelType.BUILDINGS }
                )

                // Workers Button
                RtsActionButton(
                    icon = Icons.Rounded.Group,
                    label = "İşçi",
                    badge = if (gameState.idleWorkers > 0) "${gameState.idleWorkers}" else null,
                    badgeColor = MaterialTheme.colorScheme.error,
                    onClick = { activePanel = GamePanelType.WORKERS }
                )

                // Military Button
                RtsActionButton(
                    icon = Icons.Rounded.Shield,
                    label = "Asker",
                    badge = "${gameState.clubmen + gameState.spearmen}",
                    onClick = { activePanel = GamePanelType.MILITARY }
                )

                // Age & Objectives Button
                RtsActionButton(
                    icon = Icons.Rounded.Flag,
                    label = "Çağ / Hedef",
                    badge = gameState.currentAge.take(3),
                    onClick = { activePanel = GamePanelType.AGE_AND_OBJECTIVES }
                )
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
                                onBuildTownCenter = { viewModel.buildTownCenter() },
                                onBuildWoodcutterCamp = { viewModel.buildWoodcutterCamp() },
                                onBuildMine = { viewModel.buildMine() },
                                onBuildBarracks = { viewModel.buildBarracks() },
                                onBuildFarm = { viewModel.buildFarm() },
                                onBuildHouse = { viewModel.buildHouse() },
                                onBuildBlacksmith = { viewModel.buildBlacksmith() }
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
                                onTrainPeasant = { viewModel.trainPeasant() }
                            )
                        }
                        GamePanelType.MILITARY -> {
                            MilitaryPanel(
                                state = gameState,
                                onTrainClubman = { viewModel.trainClubman() },
                                onTrainSpearman = { viewModel.trainSpearman() }
                            )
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
