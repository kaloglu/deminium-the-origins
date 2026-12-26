package com.kaloglu.dominium.origins.game

class AIController {
    fun updateAI(state: GameState): GameState {
        return state.copy(
            aiActionLog = "",
            isUnderAttack = false
        )
    }
}
