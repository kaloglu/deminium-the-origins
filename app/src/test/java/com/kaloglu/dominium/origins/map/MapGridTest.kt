package com.kaloglu.dominium.origins.map

import com.kaloglu.dominium.origins.game.BuildingType
import com.kaloglu.dominium.origins.game.ResourceType
import org.junit.Assert.*
import org.junit.Test

class MapGridTest {
    @Test
    fun testInitialMapHasOnlyTownCenterAndNoAiUnits() {
        val mapGrid = MapGrid()

        assertEquals(BuildingType.TOWN_CENTER, mapGrid.getTile(14, 14)?.building)
        assertNull(mapGrid.getTile(13, 14)?.building)
        assertEquals(0, mapGrid.tiles.count { it.isAI })
        assertEquals(0, mapGrid.tiles.sumOf { it.aiUnitsCount })
        assertEquals(0, mapGrid.getTile(14, 14)?.workersCount)
        assertEquals(5, mapGrid.getTile(18, 14)?.workersCount)
    }

    @Test
    fun testWorkerResourceCycleDeliveryAndCapacity() {
        var mapGrid = MapGrid(width = 30, height = 50)
            .copyWithWorkerAdded(14, 14, 1)
        mapGrid = mapGrid.copyWithNearestWorkerAssigned(14, 14, TerrainType.FOREST)

        assertTrue(mapGrid.activeMovements.isNotEmpty())
        assertEquals(ResourceType.WOOD, mapGrid.activeMovements.first().resourceType)
        assertEquals(UnitMovementPhase.MOVING_TO_RESOURCE, mapGrid.activeMovements.first().phase)

        mapGrid = mapGrid.advanceMovements(30_000L)
        val gathering = mapGrid.activeMovements.filter {
            it.phase == UnitMovementPhase.GATHERING
        }
        assertEquals(1, gathering.size)
        assertTrue(gathering.first().gatheringElapsedMilliseconds <= 10_000L)

        mapGrid = mapGrid.advanceMovements(10_000L)
        mapGrid = mapGrid.advanceMovements(30_000L)

        assertEquals(5, mapGrid.deliveredWood)
    }

    @Test
    fun testFoodSourceGenerationAndWorkerAssignment() {
        val mapGrid = MapGrid(width = 30, height = 50)
            .copyWithWorkerAdded(14, 14, 1)
        val foodSource = mapGrid.tiles.firstOrNull { it.terrain == TerrainType.FOOD_SOURCE }
        assertNotNull(foodSource)

        val assigned = mapGrid.copyWithNearestWorkerAssigned(14, 14, TerrainType.FOOD_SOURCE)
        assertTrue(assigned.activeMovements.isNotEmpty())
        assertEquals(ResourceType.FOOD, assigned.activeMovements.first().resourceType)
    }

    @Test
    fun testUnitMovementIsAnimatedAndArrivesAtDestination() {
        var mapGrid = MapGrid(width = 30, height = 50)
        mapGrid = mapGrid.copyWithUnitMoved(
            MapGrid.STARTING_WORKERS_X,
            MapGrid.STARTING_WORKERS_Y,
            16,
            14
        )

        assertEquals(0, mapGrid.getTile(18, 14)!!.workersCount)
        assertEquals(1, mapGrid.activeMovements.size)
        assertEquals(UnitMovementKind.VILLAGER, mapGrid.activeMovements.first().kind)

        mapGrid = mapGrid.advanceMovements(30_000L)

        assertEquals(5, mapGrid.getTile(16, 14)!!.workersCount)
        assertTrue(mapGrid.activeMovements.isEmpty())
    }

    @Test
    fun testDefaultPortraitMapDimensions() {
        val mapGrid = MapGrid()
        assertEquals(30, mapGrid.width)
        assertEquals(50, mapGrid.height)
        assertEquals(1500, mapGrid.tiles.size)
    }

    @Test
    fun testMapDimensionsAndTotalTiles() {
        val mapGrid = MapGrid(width = 30, height = 30)
        assertEquals(30, mapGrid.width)
        assertEquals(30, mapGrid.height)
        assertEquals(900, mapGrid.tiles.size)
    }

    @Test
    fun testTileLookup() {
        val mapGrid = MapGrid()
        val tile00 = mapGrid.getTile(0, 0)
        assertNotNull(tile00)
        assertEquals(0, tile00?.x)
        assertEquals(0, tile00?.y)

        val tileCenter = mapGrid.getTile(14, 14)
        assertNotNull(tileCenter)
        assertEquals(TerrainType.GRASS, tileCenter?.terrain)

        // Out of bounds
        assertNull(mapGrid.getTile(-1, 0))
        assertNull(mapGrid.getTile(30, 30))
    }

    @Test
    fun testStrategicResourcePlacement() {
        val mapGrid = MapGrid()

        // Check gold mines in corners
        val goldTile = mapGrid.getTile(2, 2)
        assertEquals(TerrainType.GOLD_MINE, goldTile?.terrain)
        assertTrue(goldTile!!.resourceAmount > 0.0)

        // Check stone mines
        val stoneTile = mapGrid.getTile(3, 24)
        assertEquals(TerrainType.STONE_MINE, stoneTile?.terrain)
        assertTrue(stoneTile!!.resourceAmount > 0.0)

        // Check central clearing is grass
        val grassTile = mapGrid.getTile(15, 15)
        assertEquals(TerrainType.GRASS, grassTile?.terrain)
    }

    @Test
    fun testTileSelectionAndBuildingPlacement() {
        var mapGrid = MapGrid()
        val tileX = 15
        val tileY = 15

        // Select tile
        mapGrid = mapGrid.copyWithTileSelected(tileX, tileY)
        val selectedTile = mapGrid.getTile(tileX, tileY)
        assertTrue(selectedTile!!.isSelected)

        // Place building on tile
        mapGrid = mapGrid.copyWithBuilding(tileX, tileY, BuildingType.TOWN_CENTER)
        val updatedTile = mapGrid.getTile(tileX, tileY)
        assertEquals(BuildingType.TOWN_CENTER, updatedTile?.building)
    }

    @Test
    fun testFogOfWarAndVisibility() {
        val mapGrid = MapGrid()
        // Center town center at (14, 14) should be visible and explored
        val centerTile = mapGrid.getTile(14, 14)
        assertNotNull(centerTile)
        assertTrue(centerTile!!.isExplored)
        assertTrue(centerTile.isVisible)
        assertEquals(BuildingType.TOWN_CENTER, centerTile.building)

        // Distant corner tile (0, 0) should be unexplored and not visible
        val cornerTile = mapGrid.getTile(0, 0)
        assertNotNull(cornerTile)
        assertFalse(cornerTile!!.isExplored)
        assertFalse(cornerTile.isVisible)
    }
}
