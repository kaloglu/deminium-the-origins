package com.kaloglu.dominium.origins.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kaloglu.dominium.origins.game.GameState
import com.kaloglu.dominium.origins.game.ResourceType
import com.kaloglu.dominium.origins.ui.theme.DominiumTheOriginsTheme
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun WorkerPanel(
    state: GameState,
    onAssign: (ResourceType) -> Unit,
    onUnassign: (ResourceType) -> Unit,
    onGatherFood: () -> Unit,
    onGatherWood: () -> Unit,
    onGatherStone: () -> Unit,
    onGatherGold: () -> Unit,
    onTrainPeasant: () -> Unit,
    allowPeasantTraining: Boolean = false,
    modifier: Modifier = Modifier
) {
    val canAffordPeasant = state.food >= 50.0 && state.population < state.maxPopulation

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
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "👥 İşçi ve Köylü Eğitimi",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                if (allowPeasantTraining) {
                    Button(
                        onClick = onTrainPeasant,
                        enabled = canAffordPeasant,
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                        modifier = Modifier.heightIn(min = 36.dp)
                    ) {
                        Text(text = "Köylü Eğit (🍖50)", style = MaterialTheme.typography.labelMedium)
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))

            // Manual gather row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                OutlinedButton(
                    onClick = onGatherFood,
                    modifier = Modifier.weight(1f).heightIn(min = 48.dp),
                    contentPadding = PaddingValues(2.dp)
                ) {
                    Text("🍖 Topla", style = MaterialTheme.typography.labelSmall)
                }
                Spacer(modifier = Modifier.width(2.dp))
                OutlinedButton(
                    onClick = onGatherWood,
                    modifier = Modifier.weight(1f).heightIn(min = 48.dp),
                    contentPadding = PaddingValues(2.dp)
                ) {
                    Text("🪵 Kes", style = MaterialTheme.typography.labelSmall)
                }
                Spacer(modifier = Modifier.width(2.dp))
                OutlinedButton(
                    onClick = onGatherStone,
                    modifier = Modifier.weight(1f).heightIn(min = 48.dp),
                    contentPadding = PaddingValues(2.dp)
                ) {
                    Text("🪨 Taş", style = MaterialTheme.typography.labelSmall)
                }
                Spacer(modifier = Modifier.width(2.dp))
                OutlinedButton(
                    onClick = onGatherGold,
                    modifier = Modifier.weight(1f).heightIn(min = 48.dp),
                    contentPadding = PaddingValues(2.dp)
                ) {
                    Text("🪙 Altın", style = MaterialTheme.typography.labelSmall)
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Workers assignment row
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                WorkerAssignmentRow(
                    label = "Çiftçi",
                    count = state.farmers,
                    idle = state.idleWorkers,
                    onAssign = { onAssign(ResourceType.FOOD) },
                    onUnassign = { onUnassign(ResourceType.FOOD) }
                )
                WorkerAssignmentRow(
                    label = "Oduncu",
                    count = state.woodcutters,
                    idle = state.idleWorkers,
                    onAssign = { onAssign(ResourceType.WOOD) },
                    onUnassign = { onUnassign(ResourceType.WOOD) }
                )
                WorkerAssignmentRow(
                    label = "Taş Madencisi (🪨)",
                    count = state.stoneMiners,
                    idle = state.idleWorkers,
                    onAssign = { onAssign(ResourceType.STONE) },
                    onUnassign = { onUnassign(ResourceType.STONE) }
                )
                WorkerAssignmentRow(
                    label = "Altın Madencisi (🪙)",
                    count = state.goldMiners,
                    idle = state.idleWorkers,
                    onAssign = { onAssign(ResourceType.GOLD) },
                    onUnassign = { onUnassign(ResourceType.GOLD) }
                )
            }
        }
    }
}

@Composable
private fun WorkerAssignmentRow(
    label: String,
    count: Int,
    idle: Int,
    onAssign: () -> Unit,
    onUnassign: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "$label: $count",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            Button(
                onClick = onUnassign,
                enabled = count > 0,
                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                modifier = Modifier.heightIn(min = 36.dp)
            ) {
                Text("-")
            }
            Button(
                onClick = onAssign,
                enabled = idle > 0,
                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                modifier = Modifier.heightIn(min = 36.dp)
            ) {
                Text("+")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WorkerPanelPreview() {
    DominiumTheOriginsTheme {
        WorkerPanel(
            state = GameState(),
            onAssign = {},
            onUnassign = {},
            onGatherFood = {},
            onGatherWood = {},
            onGatherStone = {},
            onGatherGold = {},
            onTrainPeasant = {}
        )
    }
}
