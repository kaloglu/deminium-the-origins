package com.kaloglu.dominium.origins.game

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AIControllerTest {

    @Test
    fun testAIResourceCollectionAndBuilding() {
        val aiController = AIController()
        var state = GameState(aiWood = 45.0, aiStone = 25.0, aiBarracks = 0)

        // Run AI update
        state = aiController.updateAI(state)

        // With aiWood = 45 + 3 = 48, aiStone = 25 + 2 = 27 (not enough for 50 wood, 30 stone yet)
        assertEquals(0, state.aiBarracks)

        // Give enough resources
        state = state.copy(aiWood = 50.0, aiStone = 30.0)
        state = aiController.updateAI(state)

        assertEquals(1, state.aiBarracks)
    }

    @Test
    fun testAIAttackWaveTrigger() {
        val aiController = AIController()
        var state = GameState(
            aiBarracks = 1,
            aiClubmen = 4,
            aiSpearmen = 2,
            attackWaveTimer = 59,
            isUnderAttack = false
        )

        // Next tick increments attackWaveTimer to 60, total army = 6 -> should trigger attack wave
        state = aiController.updateAI(state)

        assertEquals(60, state.attackWaveTimer)
        assertTrue(state.isUnderAttack)
        assertTrue(state.aiActionLog.contains("SALDIRI ALARMI"))
    }
}
