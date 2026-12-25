package com.kaloglu.dominium.origins.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kaloglu.dominium.origins.game.GameState
import com.kaloglu.dominium.origins.ui.theme.DominiumTheOriginsTheme

@Composable
fun ResourceBar(
    state: GameState,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
        tonalElevation = 6.dp,
        shadowElevation = 4.dp,
        shape = RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp)
        ) {
            // Age & Title Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Dominium: ${state.currentAge}",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "İşçi: ${state.idleWorkers} Boş",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Resources Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                ResourceItem(
                    symbol = "🥩",
                    label = "Yemek",
                    value = state.food.toInt().toString(),
                    rate = "+${String.format("%.1f", state.foodPerSecond)}/s"
                )
                ResourceItem(
                    symbol = "🪵",
                    label = "Odun",
                    value = state.wood.toInt().toString(),
                    rate = "+${String.format("%.1f", state.woodPerSecond)}/s"
                )
                ResourceItem(
                    symbol = "🪨",
                    label = "Taş",
                    value = state.stone.toInt().toString(),
                    rate = "+${String.format("%.1f", state.stonePerSecond)}/s"
                )
                ResourceItem(
                    symbol = "🪙",
                    label = "Altın",
                    value = state.gold.toInt().toString(),
                    rate = "+${String.format("%.1f", state.goldPerSecond)}/s"
                )
                ResourceItem(
                    symbol = "👥",
                    label = "Nüfus",
                    value = "${state.population}/${state.maxPopulation}",
                    rate = "⚔️ ${state.clubmen + state.spearmen}"
                )
            }
        }
    }
}

@Composable
private fun ResourceItem(
    symbol: String,
    label: String,
    value: String,
    rate: String
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(4.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary,
            fontSize = 11.sp
        )
        Spacer(modifier = Modifier.height(1.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = symbol,
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.width(3.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
        Text(
            text = rate,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.secondary,
            fontSize = 9.sp
        )
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
fun ResourceBarPreview() {
    DominiumTheOriginsTheme {
        ResourceBar(state = GameState())
    }
}
