package com.kaloglu.dominium.origins.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.Castle
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Terrain
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.kaloglu.dominium.origins.game.GameState
import com.kaloglu.dominium.origins.game.BuildingType
import com.kaloglu.dominium.origins.game.ConstructionProject
import com.kaloglu.dominium.origins.ui.theme.DominiumTheOriginsTheme
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun BuildingPanel(
    state: GameState,
    onBuildTownCenter: () -> Unit,
    onBuildWoodcutterCamp: () -> Unit,
    onBuildMine: () -> Unit,
    onBuildBarracks: () -> Unit,
    onBuildFarm: () -> Unit,
    onBuildHouse: () -> Unit,
    onBuildBlacksmith: () -> Unit,
    onBuildUniversity: () -> Unit,
    onAddBuilder: (Int, Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = "🏗️ Bina Paneli (Bina İnşa Et)",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "1 işçi: 5 çekiç/sn × 2 can/çekiç. Geliştirmeler ve ek işçiler hızı artırır.",
                style = MaterialTheme.typography.bodySmall
            )
            if (state.constructionProjects.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text("Devam Eden İnşaatlar", style = MaterialTheme.typography.titleSmall)
                state.constructionProjects.forEach { project ->
                    ConstructionProgressRow(
                        project = project,
                        idleWorkers = state.idleWorkers,
                        healthPerSecond = state.constructionHealthPerSecond,
                        onAddBuilder = { onAddBuilder(project.x, project.y) }
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))

            val hasBuilder = state.idleWorkers > 0
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                BuildingRow(
                    name = "Şehir Merkezi",
                    count = state.townCenters,
                    cost = "🪵100, 🪨100",
                    durationMillis = BuildingType.TOWN_CENTER
                        .constructionDurationMillis(state.constructionHealthPerSecond),
                    canAfford = hasBuilder && state.wood >= 100.0 && state.stone >= 100.0,
                    icon = Icons.Rounded.Castle,
                    onBuild = onBuildTownCenter
                )
                BuildingRow(
                    name = "Oduncu Kampı",
                    count = state.woodcutterCamps,
                    cost = "🪵20, 🪨10",
                    durationMillis = BuildingType.WOODCUTTER_CAMP
                        .constructionDurationMillis(state.constructionHealthPerSecond),
                    canAfford = hasBuilder && state.wood >= 20.0 && state.stone >= 10.0,
                    icon = Icons.Rounded.Build,
                    onBuild = onBuildWoodcutterCamp
                )
                BuildingRow(
                    name = "Maden",
                    count = state.mines,
                    cost = "🪵30, 🪨20",
                    durationMillis = BuildingType.MINE
                        .constructionDurationMillis(state.constructionHealthPerSecond),
                    canAfford = hasBuilder && state.wood >= 30.0 && state.stone >= 20.0,
                    icon = Icons.Rounded.Terrain,
                    onBuild = onBuildMine
                )
                BuildingRow(
                    name = "Baraka (Asker)",
                    count = state.barracks,
                    cost = "🪵50, 🪨30",
                    durationMillis = BuildingType.BARRACKS
                        .constructionDurationMillis(state.constructionHealthPerSecond),
                    canAfford = hasBuilder && state.wood >= 50.0 && state.stone >= 30.0,
                    icon = Icons.Rounded.Castle,
                    onBuild = onBuildBarracks
                )
                BuildingRow(
                    name = "Tarla",
                    count = state.farms,
                    cost = "🍖10, 🪵25, 🪨10",
                    durationMillis = BuildingType.FARM
                        .constructionDurationMillis(state.constructionHealthPerSecond),
                    canAfford = hasBuilder && state.food >= 10.0 && state.wood >= 25.0 && state.stone >= 10.0,
                    icon = Icons.Rounded.Build,
                    onBuild = onBuildFarm
                )
                BuildingRow(
                    name = "Ev (Nüfus +5)",
                    count = state.houses,
                    cost = "🪵40, 🪨20",
                    durationMillis = BuildingType.HOUSE
                        .constructionDurationMillis(state.constructionHealthPerSecond),
                    canAfford = hasBuilder && state.wood >= 40.0 && state.stone >= 20.0,
                    icon = Icons.Rounded.Home,
                    onBuild = onBuildHouse
                )
                if (state.currentAgeIndex >= 1) {
                    BuildingRow(
                        name = "Demirci",
                        count = state.blacksmiths,
                        cost = "🍖20, 🪵60, 🪨40",
                        durationMillis = BuildingType.BLACKSMITH
                            .constructionDurationMillis(state.constructionHealthPerSecond),
                        canAfford = hasBuilder && state.food >= 20.0 && state.wood >= 60.0 && state.stone >= 40.0,
                        icon = Icons.Rounded.Build,
                        onBuild = onBuildBlacksmith
                    )
                }
                if (state.currentAgeIndex >= 3) {
                    BuildingRow(
                        name = "Üniversite",
                        count = state.universities,
                        cost = "🍖200, 🪵200, 🪨100",
                        durationMillis = BuildingType.UNIVERSITY
                            .constructionDurationMillis(state.constructionHealthPerSecond),
                        canAfford = hasBuilder && state.food >= 200.0 &&
                            state.wood >= 200.0 && state.stone >= 100.0,
                        icon = Icons.Rounded.Build,
                        onBuild = onBuildUniversity
                    )
                }
            }
        }
    }
}

@Composable
private fun BuildingRow(
    name: String,
    count: Int,
    cost: String,
    durationMillis: Long,
    canAfford: Boolean,
    icon: ImageVector,
    onBuild: () -> Unit
) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
        shape = RoundedCornerShape(8.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = name,
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(
                        text = "$name ($count)",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Maliyet: $cost",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (canAfford) MaterialTheme.colorScheme.outline else MaterialTheme.colorScheme.error
                    )
                    Text(
                        text = "İnşaat: ${"%.1f".format(durationMillis / 1_000.0)} sn/işçi",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.outline
                    )
                }
            }

            Button(
                onClick = onBuild,
                enabled = canAfford,
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                modifier = Modifier.heightIn(min = 48.dp)
            ) {
                Text(text = "İnşa Et", style = MaterialTheme.typography.labelMedium)
            }
        }
    }
}

@Composable
private fun ConstructionProgressRow(
    project: ConstructionProject,
    idleWorkers: Int,
    healthPerSecond: Double,
    onAddBuilder: () -> Unit
) {
    val remainingSeconds = (project.totalHealth - project.healthBuilt).coerceAtLeast(0.0) /
        (healthPerSecond * project.builderCount)
    val roundedTenths = kotlin.math.round(remainingSeconds * 10.0) / 10.0
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "${project.building.name} · ${project.builderCount} işçi · ${"%.1f".format(roundedTenths)} sn",
                style = MaterialTheme.typography.bodySmall
            )
            TextButton(onClick = onAddBuilder, enabled = idleWorkers > 0) {
                Text("+ İşçi")
            }
        }
        LinearProgressIndicator(
            progress = { project.progress },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview(showBackground = true)
@Composable
fun BuildingPanelPreview() {
    DominiumTheOriginsTheme {
        BuildingPanel(
            state = GameState(currentAgeIndex = 1),
            onBuildTownCenter = {},
            onBuildWoodcutterCamp = {},
            onBuildMine = {},
            onBuildBarracks = {},
            onBuildFarm = {},
            onBuildHouse = {},
            onBuildBlacksmith = {},
            onBuildUniversity = {},
            onAddBuilder = { _, _ -> }
        )
    }
}
