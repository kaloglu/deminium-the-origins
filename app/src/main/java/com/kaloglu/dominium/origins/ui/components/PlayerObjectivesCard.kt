package com.kaloglu.dominium.origins.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.kaloglu.dominium.origins.game.GameState
import com.kaloglu.dominium.origins.ui.theme.DominiumTheOriginsTheme

@Composable
fun PlayerObjectivesCard(
    state: GameState,
    modifier: Modifier = Modifier
) {
    val (costFood, costWood, costStone) = when (state.currentAgeIndex) {
        0 -> Triple(400.0, 400.0, 250.0)
        1 -> Triple(1000.0, 1000.0, 600.0)
        2 -> Triple(2500.0, 2500.0, 1500.0)
        else -> Triple(0.0, 0.0, 0.0)
    }
    val canAfford = state.food >= costFood && state.wood >= costWood && state.stone >= costStone

    val objectiveText = when {
        state.idleWorkers > 0 -> "1. Adım: Yukarıdaki ${state.idleWorkers} boş işçini aşağıdan Çiftçi, Oduncu veya Madenci olarak görevlendir!"
        state.nextAge != null && !canAfford -> "2. Adım: Kaynak toplayıp 'Köylü Eğit' ile nüfusunu artır ve Bina Panelinden Oduncu Kampı/Maden kur."
        state.nextAge != null && canAfford -> "3. Adım: Gerekli kaynakları (400 Yemek, 400 Odun, 250 Taş) topla ve 'Çağ Atla' butonuna bas!"
        else -> "🎉 Zirve Çağdasınız! Ordu kurup yapay zekayı alt edin!"
    }

    val isCompleted = state.nextAge == null

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.tertiaryContainer
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = if (isCompleted) Icons.Rounded.CheckCircle else Icons.Rounded.Flag,
                contentDescription = "Oyuncu Hedefleri",
                tint = MaterialTheme.colorScheme.onTertiaryContainer,
                modifier = Modifier.size(28.dp)
            )

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = "🎯 Oyuncu Rehberi ve Hedefler",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onTertiaryContainer
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = objectiveText,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onTertiaryContainer
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PlayerObjectivesCardPreview() {
    DominiumTheOriginsTheme {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            PlayerObjectivesCard(state = GameState(idleWorkers = 5))
            PlayerObjectivesCard(state = GameState(idleWorkers = 0, food = 100.0))
            PlayerObjectivesCard(state = GameState(idleWorkers = 0, food = 500.0, wood = 500.0, stone = 300.0))
        }
    }
}
