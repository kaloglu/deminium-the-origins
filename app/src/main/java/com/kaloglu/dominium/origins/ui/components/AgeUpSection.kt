package com.kaloglu.dominium.origins.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.FastForward
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kaloglu.dominium.origins.game.GameState
import com.kaloglu.dominium.origins.ui.theme.DominiumTheOriginsTheme
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun AgeUpSection(
    state: GameState,
    onAgeUp: () -> Unit,
    modifier: Modifier = Modifier
) {
    val nextAge = state.nextAge
    val (costFood, costWood, costStone) = when (state.currentAgeIndex) {
        0 -> Triple(400.0, 400.0, 250.0) // Taş -> Tunç
        1 -> Triple(1000.0, 1000.0, 600.0) // Tunç -> Demir
        2 -> Triple(2500.0, 2500.0, 1500.0) // Demir -> Orta Çağ
        else -> Triple(0.0, 0.0, 0.0)
    }
    val canAfford = state.food >= costFood && state.wood >= costWood && state.stone >= costStone

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Çağ Durumu: ${state.currentAge}",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Spacer(modifier = Modifier.height(2.dp))
                if (nextAge != null) {
                    Text(
                        text = "Sonraki Çağ: $nextAge (Maliyet: 🍖${costFood.toInt()}, 🪵${costWood.toInt()}, 🪨${costStone.toInt()})",
                        style = MaterialTheme.typography.bodySmall,
                        color = if (canAfford) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.error
                    )
                } else {
                    Text(
                        text = "Zirve Çağdasınız!",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            if (nextAge != null) {
                Button(
                    onClick = onAgeUp,
                    enabled = canAfford,
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                    modifier = Modifier.heightIn(min = 48.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.FastForward,
                        contentDescription = "Çağ Atla",
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "Çağ Atla")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AgeUpSectionPreview() {
    DominiumTheOriginsTheme {
        AgeUpSection(
            state = GameState(),
            onAgeUp = {}
        )
    }
}
