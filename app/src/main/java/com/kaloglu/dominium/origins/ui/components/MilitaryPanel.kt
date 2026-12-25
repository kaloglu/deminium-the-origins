package com.kaloglu.dominium.origins.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kaloglu.dominium.origins.game.GameState
import com.kaloglu.dominium.origins.ui.theme.DominiumTheOriginsTheme
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun MilitaryPanel(
    state: GameState,
    onTrainClubman: () -> Unit,
    onTrainSpearman: () -> Unit,
    modifier: Modifier = Modifier
) {
    val canAffordClubman = state.food >= 30.0 && state.wood >= 10.0
    val canTrainClubman = state.barracks > 0 && canAffordClubman && (state.idleWorkers > 0 || state.population < state.maxPopulation)

    val canAffordSpearman = state.food >= 40.0 && state.wood >= 20.0 && state.stone >= 10.0
    val canTrainSpearman = state.barracks > 0 && state.blacksmiths > 0 && canAffordSpearman && (state.idleWorkers > 0 || state.population < state.maxPopulation)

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
                text = "⚔️ Asker Eğitim Paneli",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))

            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                // Clubman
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
                                imageVector = Icons.Rounded.Shield,
                                contentDescription = "Sopalı Mağara Adamı",
                                tint = MaterialTheme.colorScheme.error,
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(
                                    text = "Sopalı Mağara Adamı (${state.clubmen})",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = if (state.barracks > 0) "Maliyet: 🍖30, 🪵10" else "Gereksinim: Baraka Şart!",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (state.barracks > 0) {
                                        if (canAffordClubman) MaterialTheme.colorScheme.outline else MaterialTheme.colorScheme.error
                                    } else {
                                        MaterialTheme.colorScheme.error
                                    }
                                )
                            }
                        }

                        Button(
                            onClick = onTrainClubman,
                            enabled = canTrainClubman,
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                            modifier = Modifier.heightIn(min = 48.dp)
                        ) {
                            Text(text = "Eğit", style = MaterialTheme.typography.labelMedium)
                        }
                    }
                }

                // Spearman (Bronze Age onwards)
                if (state.currentAgeIndex >= 1) {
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
                                    imageVector = Icons.Rounded.Shield,
                                    contentDescription = "Mızrakçı",
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(24.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Column {
                                    Text(
                                        text = "Mızrakçı (${state.spearmen})",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = if (state.barracks > 0 && state.blacksmiths > 0) "Maliyet: 🍖40, 🪵20, 🪨10" else "Gereksinim: Baraka ve Demirci Şart!",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (state.barracks > 0 && state.blacksmiths > 0) {
                                            if (canAffordSpearman) MaterialTheme.colorScheme.outline else MaterialTheme.colorScheme.error
                                        } else {
                                            MaterialTheme.colorScheme.error
                                        }
                                    )
                                }
                            }

                            Button(
                                onClick = onTrainSpearman,
                                enabled = canTrainSpearman,
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                                modifier = Modifier.heightIn(min = 48.dp)
                            ) {
                                Text(text = "Eğit", style = MaterialTheme.typography.labelMedium)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MilitaryPanelPreview() {
    DominiumTheOriginsTheme {
        MilitaryPanel(
            state = GameState(barracks = 1, blacksmiths = 1, currentAgeIndex = 1),
            onTrainClubman = {},
            onTrainSpearman = {}
        )
    }
}
