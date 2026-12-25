package com.kaloglu.dominium.origins.game

class AIController {
    fun updateAI(state: GameState): GameState {
        // AI resource generation per tick
        val newAiFood = state.aiFood + 4.0
        val newAiWood = state.aiWood + 3.0
        val newAiStone = state.aiStone + 2.0

        var aiBarracks = state.aiBarracks
        var aiClubmen = state.aiClubmen
        var aiSpearmen = state.aiSpearmen
        var actionLog = state.aiActionLog
        var isUnderAttack = state.isUnderAttack
        val attackWaveTimer = state.attackWaveTimer + 1

        // AI Building Construction
        if (aiBarracks == 0 && newAiWood >= 50.0 && newAiStone >= 30.0) {
            aiBarracks = 1
            actionLog = "⚔️ Yapay Zeka Kuzey Üssü'nde Baraka inşa etti!"
        }

        // AI Unit Training
        if (aiBarracks > 0) {
            if (newAiFood >= 30.0 && (aiClubmen * 2 + aiSpearmen * 3) < 20) {
                if (attackWaveTimer % 4 == 0) {
                    aiClubmen += 1
                    actionLog = "🛡️ Yapay Zeka yeni bir Sopalı Asker eğitti!"
                } else if (attackWaveTimer % 10 == 0 && state.currentAgeIndex >= 1) {
                    aiSpearmen += 1
                    actionLog = "🗡️ Yapay Zeka Kuzey Üssü'nde Mızrakçı eğitti!"
                }
            }
        }

        // AI Attack Wave Trigger (after 60 seconds and when army >= 6)
        val totalAiArmy = aiClubmen + aiSpearmen
        if ((attackWaveTimer >= 60 && totalAiArmy >= 6) && !isUnderAttack) {
            isUnderAttack = true
            actionLog = "🚨 SALDIRI ALARMI! Kuzeydeki Yapay Zeka ordusu ($totalAiArmy asker) üssünüze doğru saldırı başlattı!"
        } else if (isUnderAttack) {
            if (attackWaveTimer % 8 == 0) {
                actionLog = "💥 Yapay Zeka ordusu savunma hattınıza yükleniyor! Askerlerinizle karşı koyun!"
            }
        }

        return state.copy(
            aiFood = newAiFood,
            aiWood = newAiWood,
            aiStone = newAiStone,
            aiBarracks = aiBarracks,
            aiClubmen = aiClubmen,
            aiSpearmen = aiSpearmen,
            aiActionLog = actionLog,
            isUnderAttack = isUnderAttack,
            attackWaveTimer = attackWaveTimer
        )
    }
}
