package com.kaloglu.dominium.origins.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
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
        ) {
            Text(
                text = "🏗️ Bina Paneli (Bina İnşa Et)",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))

            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                BuildingRow(
                    name = "Şehir Merkezi",
                    count = state.townCenters,
                    cost = "🪵100, 🪨100",
                    canAfford = state.wood >= 100.0 && state.stone >= 100.0,
                    icon = Icons.Rounded.Castle,
                    onBuild = onBuildTownCenter
                )
                BuildingRow(
                    name = "Oduncu Kampı",
                    count = state.woodcutterCamps,
                    cost = "🪵20, 🪨10",
                    canAfford = state.wood >= 20.0 && state.stone >= 10.0,
                    icon = Icons.Rounded.Build,
                    onBuild = onBuildWoodcutterCamp
                )
                BuildingRow(
                    name = "Maden",
                    count = state.mines,
                    cost = "🪵30, 🪨20",
                    canAfford = state.wood >= 30.0 && state.stone >= 20.0,
                    icon = Icons.Rounded.Terrain,
                    onBuild = onBuildMine
                )
                BuildingRow(
                    name = "Baraka (Asker)",
                    count = state.barracks,
                    cost = "🪵50, 🪨30",
                    canAfford = state.wood >= 50.0 && state.stone >= 30.0,
                    icon = Icons.Rounded.Castle,
                    onBuild = onBuildBarracks
                )
                BuildingRow(
                    name = "Tarla",
                    count = state.farms,
                    cost = "🍖10, 🪵25, 🪨10",
                    canAfford = state.food >= 10.0 && state.wood >= 25.0 && state.stone >= 10.0,
                    icon = Icons.Rounded.Build,
                    onBuild = onBuildFarm
                )
                BuildingRow(
                    name = "Ev (Nüfus +5)",
                    count = state.houses,
                    cost = "🪵40, 🪨20",
                    canAfford = state.wood >= 40.0 && state.stone >= 20.0,
                    icon = Icons.Rounded.Home,
                    onBuild = onBuildHouse
                )
                if (state.currentAgeIndex >= 1) {
                    BuildingRow(
                        name = "Demirci",
                        count = state.blacksmiths,
                        cost = "🍖20, 🪵60, 🪨40",
                        canAfford = state.food >= 20.0 && state.wood >= 60.0 && state.stone >= 40.0,
                        icon = Icons.Rounded.Build,
                        onBuild = onBuildBlacksmith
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
            onBuildBlacksmith = {}
        )
    }
}
