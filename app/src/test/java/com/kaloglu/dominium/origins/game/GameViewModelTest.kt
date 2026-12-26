package com.kaloglu.dominium.origins.game

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assert.assertFalse
import org.junit.Test

class GameViewModelTest {

    @Test
    fun testManualGathering() {
        val viewModel = GameViewModel()
        val initialFood = viewModel.gameState.value.food
        viewModel.gatherFood(5.0)
        assertEquals(initialFood + 5.0, viewModel.gameState.value.food, 0.001)

        val initialWood = viewModel.gameState.value.wood
        viewModel.gatherWood(10.0)
        assertEquals(initialWood + 10.0, viewModel.gameState.value.wood, 0.001)

        val initialStone = viewModel.gameState.value.stone
        viewModel.gatherStone(3.0)
        assertEquals(initialStone + 3.0, viewModel.gameState.value.stone, 0.001)

        val initialGold = viewModel.gameState.value.gold
        viewModel.gatherGold(7.0)
        assertEquals(initialGold + 7.0, viewModel.gameState.value.gold, 0.001)
    }

    @Test
    fun testTrainPeasant() {
        val viewModel = GameViewModel()
        viewModel.selectTile(
            viewModel.gameState.value.mapGrid.getTile(14, 14)!!
        )
        // Default state: food = 150.0, population = 5, maxPopulation = 10, idleWorkers = 5
        val initialFood = viewModel.gameState.value.food
        val initialPop = viewModel.gameState.value.population
        val initialIdle = viewModel.gameState.value.idleWorkers

        val trained = viewModel.trainPeasant()
        assertTrue(trained)
        assertEquals(initialFood - 50.0, viewModel.gameState.value.food, 0.001)
        assertEquals(initialPop + 1, viewModel.gameState.value.population)
        assertEquals(initialIdle + 1, viewModel.gameState.value.idleWorkers)

        // Test failure when food is insufficient
        viewModel.gatherFood(-150.0) // set food to 0
        assertFalse(viewModel.trainPeasant())
    }

    @Test
    fun testWorkerAssignmentAndSeparatedMiners() {
        val viewModel = GameViewModel()
        assertEquals(5, viewModel.gameState.value.idleWorkers)
        assertEquals(0, viewModel.gameState.value.farmers)
        assertEquals(0, viewModel.gameState.value.stoneMiners)
        assertEquals(0, viewModel.gameState.value.goldMiners)

        viewModel.assignWorker(ResourceType.FOOD)
        assertEquals(4, viewModel.gameState.value.idleWorkers)
        assertEquals(1, viewModel.gameState.value.farmers)

        viewModel.assignWorker(ResourceType.STONE)
        assertEquals(3, viewModel.gameState.value.idleWorkers)
        assertEquals(1, viewModel.gameState.value.stoneMiners)

        viewModel.assignWorker(ResourceType.GOLD)
        assertEquals(2, viewModel.gameState.value.idleWorkers)
        assertEquals(1, viewModel.gameState.value.goldMiners)

        viewModel.unassignWorker(ResourceType.STONE)
        assertEquals(3, viewModel.gameState.value.idleWorkers)
        assertEquals(0, viewModel.gameState.value.stoneMiners)

        viewModel.unassignWorker(ResourceType.GOLD)
        assertEquals(4, viewModel.gameState.value.idleWorkers)
        assertEquals(0, viewModel.gameState.value.goldMiners)
    }

    @Test
    fun testTickProduction() {
        val viewModel = GameViewModel()
        viewModel.assignWorker(ResourceType.WOOD)
        viewModel.gatherWood(100.0)
        viewModel.gatherStone(100.0)
        viewModel.buildWoodcutterCamp()
        finishConstruction(viewModel, BuildingType.WOODCUTTER_CAMP)

        val initialWood = viewModel.gameState.value.wood
        // woodPerSecond = woodcutters (1) * 1.0 + woodcutterCamps (1) * 0.5 = 1.5
        viewModel.tick()

        assertEquals(initialWood + 1.5, viewModel.gameState.value.wood, 0.001)
    }

    @Test
    fun testBuildingConstructionAndMultipliers() {
        val viewModel = GameViewModel()
        viewModel.gatherWood(200.0)
        viewModel.gatherStone(200.0)
        viewModel.gatherFood(100.0)

        val initialWood = viewModel.gameState.value.wood
        val initialStone = viewModel.gameState.value.stone

        // Build Woodcutter Camp (Wood: 20, Stone: 10)
        val success = viewModel.buildStructure(BuildingType.WOODCUTTER_CAMP)
        assertTrue(success)
        assertEquals(0, viewModel.gameState.value.woodcutterCamps)
        assertEquals(1, viewModel.gameState.value.constructionProjects.size)

        // A second builder doubles output and completes this 200-health building in 10 seconds.
        val project = viewModel.gameState.value.constructionProjects.single()
        assertTrue(viewModel.addConstructionWorker(project.x, project.y))
        viewModel.advanceMovementAndConstruction(10_000L)
        assertEquals(1, viewModel.gameState.value.woodcutterCamps)
        assertEquals(initialWood - 20.0, viewModel.gameState.value.wood, 0.001)
        assertEquals(initialStone - 10.0, viewModel.gameState.value.stone, 0.001)

        // Check woodPerSecond multiplier updated
        // woodPerSecond = woodcutters (0) * 1.0 + woodcutterCamps (1) * 0.5 = 0.5
        assertEquals(0.5, viewModel.gameState.value.woodPerSecond, 0.001)
    }

    @Test
    fun testUnitTraining() {
        val viewModel = GameViewModel()
        viewModel.gatherWood(100.0)
        viewModel.gatherStone(100.0)
        viewModel.gatherFood(100.0)

        // Cannot train clubman without barracks
        assertFalse(viewModel.trainClubman())

        // Build Barracks (Wood: 50, Stone: 30)
        assertTrue(viewModel.buildBarracks())
        val barracks = finishConstruction(viewModel, BuildingType.BARRACKS)
        viewModel.selectTile(barracks)
        assertEquals(1, viewModel.gameState.value.barracks)

        val initialFood = viewModel.gameState.value.food
        val initialWood = viewModel.gameState.value.wood

        // Train Clubman (Food: 30, Wood: 10)
        val trained = viewModel.trainClubman()
        assertTrue(trained)
        assertEquals(1, viewModel.gameState.value.clubmen)
        assertEquals(initialFood - 30.0, viewModel.gameState.value.food, 0.001)
        assertEquals(initialWood - 10.0, viewModel.gameState.value.wood, 0.001)
    }

    @Test
    fun testAgeProgressionAndAdvancedUnlocks() {
        val viewModel = GameViewModel()
        assertEquals(0, viewModel.gameState.value.currentAgeIndex)
        assertEquals("Taş Devri", viewModel.gameState.value.currentAge)

        // Gather resources for Age Up (Food: 400, Wood: 400, Stone: 250)
        viewModel.gatherFood(400.0)
        viewModel.gatherWood(400.0)
        viewModel.gatherStone(250.0)

        // Advance Age to Bronze Age
        val advanced = viewModel.advanceAge()
        assertTrue(advanced)
        assertEquals(1, viewModel.gameState.value.currentAgeIndex)
        assertEquals("Tunç Devri", viewModel.gameState.value.currentAge)

        // Now Blacksmith and Spearman should be buildable/trainable
        assertTrue(viewModel.buildBlacksmith())
        finishConstruction(viewModel, BuildingType.BLACKSMITH)
        assertEquals(1, viewModel.gameState.value.blacksmiths)

        assertTrue(viewModel.buildBarracks())
        val barracks = finishConstruction(viewModel, BuildingType.BARRACKS)
        viewModel.selectTile(barracks)
        assertTrue(viewModel.trainSpearman())
        assertEquals(1, viewModel.gameState.value.spearmen)

        // Gather resources for Iron Age (Food: 1000, Wood: 1000, Stone: 600)
        viewModel.gatherFood(1000.0)
        viewModel.gatherWood(1000.0)
        viewModel.gatherStone(600.0)

        val advancedToIron = viewModel.advanceAge()
        assertTrue(advancedToIron)
        assertEquals(2, viewModel.gameState.value.currentAgeIndex)
        assertEquals("Demir Devri", viewModel.gameState.value.currentAge)

        // Gather resources for Middle Ages (Orta Çağ) (Food: 2500, Wood: 2500, Stone: 1500)
        viewModel.gatherFood(2500.0)
        viewModel.gatherWood(2500.0)
        viewModel.gatherStone(1500.0)

        val advancedToMiddleAges = viewModel.advanceAge()
        assertTrue(advancedToMiddleAges)
        assertEquals(3, viewModel.gameState.value.currentAgeIndex)
        assertEquals("Orta Çağ", viewModel.gameState.value.currentAge)
    }

    @Test
    fun testInitialPopulationAndHouseCapacity() {
        val viewModel = GameViewModel()
        // 1. Initial population capacity = 10, active villagers/population = 5, idle workers = 5
        assertEquals(5, viewModel.gameState.value.population)
        assertEquals(10, viewModel.gameState.value.maxPopulation)
        assertEquals(5, viewModel.gameState.value.idleWorkers)

        viewModel.gatherWood(100.0)
        viewModel.gatherStone(100.0)

        val initialMaxPop = viewModel.gameState.value.maxPopulation
        val initialPop = viewModel.gameState.value.population
        val initialIdle = viewModel.gameState.value.idleWorkers

        // Build House (Wood: 40, Stone: 20)
        assertTrue(viewModel.buildHouse())
        finishConstruction(viewModel, BuildingType.HOUSE)

        // 2. House should increase total population capacity by +5, but not alter current population or idle workers
        assertEquals(initialMaxPop + 5, viewModel.gameState.value.maxPopulation)
        assertEquals(initialPop, viewModel.gameState.value.population)
        assertEquals(initialIdle, viewModel.gameState.value.idleWorkers)
    }

    @Test
    fun testFlexibleWorkerAssignment() {
        val viewModel = GameViewModel()
        // 3. Flexible worker assignment: assign all 5 workers without getting stuck at 3
        assertEquals(5, viewModel.gameState.value.idleWorkers)

        viewModel.assignWorker(ResourceType.FOOD)
        viewModel.assignWorker(ResourceType.FOOD)
        viewModel.assignWorker(ResourceType.WOOD)
        viewModel.assignWorker(ResourceType.WOOD)
        viewModel.assignWorker(ResourceType.STONE)

        assertEquals(0, viewModel.gameState.value.idleWorkers)
        assertEquals(2, viewModel.gameState.value.farmers)
        assertEquals(2, viewModel.gameState.value.woodcutters)
        assertEquals(1, viewModel.gameState.value.stoneMiners)

        // Unassign one worker
        viewModel.unassignWorker(ResourceType.FOOD)
        assertEquals(1, viewModel.gameState.value.idleWorkers)
        assertEquals(1, viewModel.gameState.value.farmers)
    }

    @Test
    fun testUnitSelectionAndMovement() {
        val viewModel = GameViewModel()
        val grid = viewModel.gameState.value.mapGrid
        val workerTile = grid.getTile(18, 14)!!
        assertEquals(5, workerTile.workersCount)

        // Select tile
        viewModel.selectTile(workerTile)
        assertTrue(viewModel.gameState.value.mapGrid.getTile(18, 14)!!.isSelected)

        // Move one unit to (18, 15)
        viewModel.selectTile(grid.getTile(18, 15)!!)
        val targetTile = viewModel.gameState.value.mapGrid.getTile(18, 15)!!
        assertEquals(0, targetTile.workersCount)
        assertEquals(4, viewModel.gameState.value.mapGrid.getTile(18, 14)!!.workersCount)
    }

    @Test
    fun constructionOutputUsesIndependentThreeLevelUpgrades() {
        assertEquals(10.0, GameState().constructionHealthPerSecond, 0.001)
        assertEquals(
            11.0,
            GameState(hammerUpgradeLevel = 1).constructionHealthPerSecond,
            0.001
        )
        assertEquals(
            11.0,
            GameState(architectureUpgradeLevel = 1).constructionHealthPerSecond,
            0.001
        )
        assertEquals(
            12.1,
            GameState(hammerUpgradeLevel = 1, architectureUpgradeLevel = 1)
                .constructionHealthPerSecond,
            0.001
        )
        assertEquals(
            16.9,
            GameState(hammerUpgradeLevel = 3, architectureUpgradeLevel = 3)
                .constructionHealthPerSecond,
            0.001
        )
    }

    private fun finishConstruction(
        viewModel: GameViewModel,
        building: BuildingType
    ): com.kaloglu.dominium.origins.map.MapTile {
        val project = viewModel.gameState.value.constructionProjects
            .first { it.building == building }
        viewModel.advanceMovementAndConstruction(building.maxHealth * 100L)
        return viewModel.gameState.value.mapGrid.getTile(project.x, project.y)!!
    }
}
