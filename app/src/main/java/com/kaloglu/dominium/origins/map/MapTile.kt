package com.kaloglu.dominium.origins.map

import com.kaloglu.dominium.origins.game.BuildingType

data class MapTile(
    val x: Int,
    val y: Int,
    val terrain: TerrainType,
    var resourceAmount: Double = when (terrain) {
        TerrainType.FOREST -> 500.0
        TerrainType.STONE_MINE -> 1000.0
        TerrainType.GOLD_MINE -> 800.0
        TerrainType.FOOD_SOURCE -> 500.0
        TerrainType.GRASS -> 0.0
    },
    var building: BuildingType? = null,
    var workersCount: Int = 0,
    var soldiersCount: Int = 0,
    var aiUnitsCount: Int = 0,
    var hasBattle: Boolean = false,
    var isSelected: Boolean = false,
    val isExplored: Boolean = false,
    val isVisible: Boolean = false,
    val isAI: Boolean = false,
    val buildingHealth: Int = building?.maxHealth ?: 0,
    val isUnderConstruction: Boolean = false
)
