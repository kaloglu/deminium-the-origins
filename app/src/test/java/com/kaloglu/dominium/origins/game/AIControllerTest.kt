package com.kaloglu.dominium.origins.game

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

class AIControllerTest {

    @Test
    fun testAIRemainsInactiveWhileEconomyAndUnitsArePrepared() {
        val aiController = AIController()
        var state = GameState(aiWood = 45.0, aiStone = 25.0, aiBarracks = 0)
        state = aiController.updateAI(state)
        assertEquals(0, state.aiBarracks)
        assertEquals(45.0, state.aiWood, 0.001)
        assertEquals(25.0, state.aiStone, 0.001)
        assertEquals("", state.aiActionLog)
        assertFalse(state.isUnderAttack)
    }

    @Test
    fun testAIAttackWaveRemainsDisabled() {
        val aiController = AIController()
        var state = GameState(
            aiBarracks = 1,
            aiClubmen = 4,
            aiSpearmen = 2,
            attackWaveTimer = 60,
            isUnderAttack = false
        )
        state = aiController.updateAI(state)
        assertEquals(60, state.attackWaveTimer)
        assertEquals(4, state.aiClubmen)
        assertEquals(2, state.aiSpearmen)
        assertFalse(state.isUnderAttack)
    }
}
