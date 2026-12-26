package com.kaloglu.dominium.origins.game

import com.kaloglu.dominium.origins.map.MapGrid
import kotlin.math.roundToLong

data class GameState(
    val food: Double = 150.0,
    val wood: Double = 150.0,
    val stone: Double = 100.0,
    val gold: Double = 100.0,
    val population: Int = 5,
    val maxPopulation: Int = 10,
    val idleWorkers: Int = 5,

    // Buildings
    val townCenters: Int = 1,
    val woodcutterCamps: Int = 0,
    val mines: Int = 0,
    val barracks: Int = 0,
    val farms: Int = 0,
    val houses: Int = 0,
    val blacksmiths: Int = 0,
    val universities: Int = 0,

    // Assigned Workers & Units
    val woodcutters: Int = 0,
    val stoneMiners: Int = 0,
    val goldMiners: Int = 0,
    val farmers: Int = 0,
    val clubmen: Int = 0,
    val spearmen: Int = 0,

    // AI Opponent State (1v1 North Base)
    val aiFood: Double = 150.0,
    val aiWood: Double = 150.0,
    val aiStone: Double = 100.0,
    val aiTownCenters: Int = 1,
    val aiBarracks: Int = 0,
    val aiClubmen: Int = 0,
    val aiSpearmen: Int = 0,
    val aiActionLog: String = "Yapay Zeka (Kuzey Üssü) gelişiyor...",
    val isUnderAttack: Boolean = false,
    val attackWaveTimer: Int = 0,

    // Age / Era
    val currentAgeIndex: Int = 0, // 0: Taş Devri, 1: Tunç Devri, 2: Demir Devri, 3: Orta Çağ
    val isAgingUp: Boolean = false,
    val ageUpProgress: Float = 0f,
    val constructionProjects: List<ConstructionProject> = emptyList(),
    val hammerUpgradeLevel: Int = 0,
    val architectureUpgradeLevel: Int = 0,
    val meleeUpgradeResearched: Boolean = false,
    val agilityUpgradeResearched: Boolean = false,
    val attackOrder: AttackOrder? = null,

    // Map Grid State
    val mapGrid: MapGrid = MapGrid()
) {
    val ages: List<String> = listOf("Taş Devri", "Tunç Devri", "Demir Devri", "Orta Çağ")
    val currentAge: String
        get() = ages.getOrElse(currentAgeIndex) { "Taş Devri" }

    val nextAge: String?
        get() = ages.getOrNull(currentAgeIndex + 1)

    val foodPerSecond: Double
        get() = farmers * 1.0 + farms * 0.5 + townCenters * 0.2 + blacksmiths * 0.1

    val woodPerSecond: Double
        get() = woodcutters * 1.0 + woodcutterCamps * 0.5

    val stonePerSecond: Double
        get() = stoneMiners * 1.0 + mines * 0.5 + blacksmiths * 0.2

    val goldPerSecond: Double
        get() = goldMiners * 1.0 + blacksmiths * 0.1

    val aiArmyCount: Int
        get() = aiClubmen + aiSpearmen

    val constructionHealthPerSecond: Double
        get() = 5.0 * (1.0 + 0.1 * hammerUpgradeLevel.coerceIn(0, 3)) *
            2.0 * (1.0 + 0.1 * architectureUpgradeLevel.coerceIn(0, 3))

    val clubmanDamage: Int
        get() = if (meleeUpgradeResearched || agilityUpgradeResearched) 6 else 5

    val clubmanAttackIntervalMillis: Long
        get() = if (agilityUpgradeResearched) 1_900L else 2_000L

    val spearmanDamage: Int
        get() = 8

    val spearmanAttackIntervalMillis: Long
        get() = 2_500L
}

data class ConstructionProject(
    val x: Int,
    val y: Int,
    val building: BuildingType,
    val totalHealth: Double,
    val healthBuilt: Double = 0.0,
    val builderCount: Int = 1
) {
    val progress: Float
        get() = (healthBuilt / totalHealth).toFloat().coerceIn(0f, 1f)
}

data class AttackOrder(
    val targetX: Int,
    val targetY: Int,
    val unitType: UnitType,
    val unitCount: Int,
    val elapsedMillis: Long = 0L
)

enum class ResourceType {
    FOOD, WOOD, STONE, GOLD
}

enum class BuildingType {
    TOWN_CENTER, WOODCUTTER_CAMP, MINE, BARRACKS, FARM, HOUSE, BLACKSMITH, UNIVERSITY;

    val footprint: Pair<Int, Int>
        get() = when (this) {
            TOWN_CENTER -> 4 to 4
            WOODCUTTER_CAMP, MINE, FARM, HOUSE -> 2 to 2
            BARRACKS -> 3 to 3
            BLACKSMITH, UNIVERSITY -> 3 to 4
        }

    val maxHealth: Int
        get() = when (this) {
            TOWN_CENTER -> 500
            HOUSE -> 180
            else -> 200
        }

    val constructionDurationMillis: Long
        get() = constructionDurationMillis(10.0)

    fun constructionDurationMillis(healthPerSecond: Double): Long =
        ((maxHealth / healthPerSecond * 10.0).roundToLong() * 100L)
}

enum class UnitType {
    CLUBMAN, SPEARMAN
}
