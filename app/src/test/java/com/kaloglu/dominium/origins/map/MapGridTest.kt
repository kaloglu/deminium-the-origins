package com.kaloglu.dominium.origins.map

import com.kaloglu.dominium.origins.game.BuildingType
import org.junit.Assert.*
import org.junit.Test

class MapGridTest {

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
