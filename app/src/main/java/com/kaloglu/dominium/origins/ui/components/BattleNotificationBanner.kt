package com.kaloglu.dominium.origins.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Campaign
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kaloglu.dominium.origins.game.GameState
import com.kaloglu.dominium.origins.ui.theme.DominiumTheOriginsTheme
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun BattleNotificationBanner(
    state: GameState,
    modifier: Modifier = Modifier
) {
    val containerColor = (if (state.isUnderAttack) {
        MaterialTheme.colorScheme.errorContainer
    } else {
        MaterialTheme.colorScheme.surfaceVariant
    }).copy(alpha = 0.9f)
    val contentColor = if (state.isUnderAttack) {
        MaterialTheme.colorScheme.onErrorContainer
    } else {
        MaterialTheme.colorScheme.onSurfaceVariant
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = if (state.isUnderAttack) Icons.Rounded.Warning else Icons.Rounded.Campaign,
                contentDescription = "Savaş Durumu",
                tint = if (state.isUnderAttack) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(32.dp)
            )

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (state.isUnderAttack) "🚨 TEHLİKE: SALDIRI ALTINDASINIZ!" else "⚔️ Savaş Durumu & AI İstihbaratı",
                        style = MaterialTheme.typography.titleSmall,
                        color = contentColor
                    )
                    Badge(
                        containerColor = if (state.isUnderAttack) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
                    ) {
                        Text(
                            text = "AI Ordu: ${state.aiArmyCount}",
                            style = MaterialTheme.typography.labelSmall,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = state.aiActionLog,
                    style = MaterialTheme.typography.bodySmall,
                    color = contentColor
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BattleNotificationBannerPreview() {
    DominiumTheOriginsTheme {
        BattleNotificationBanner(
            state = GameState(isUnderAttack = true, aiClubmen = 6, aiSpearmen = 2, aiActionLog = "🚨 SALDIRI ALARMI! Kuzeydeki Yapay Zeka ordusu (8 asker) üssünüze doğru saldırı başlattı!")
        )
    }
}
