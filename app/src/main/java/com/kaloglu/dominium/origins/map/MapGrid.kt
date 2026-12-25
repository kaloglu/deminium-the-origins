package com.kaloglu.dominium.origins.map

import com.kaloglu.dominium.origins.game.BuildingType

data class MapGrid(
    val width: Int = 30,
    val height: Int = 30,
    val tiles: List<MapTile> = generateDefaultMap(width, height)
) {
    fun getTile(x: Int, y: Int): MapTile? {
        if (x !in 0 until width || y !in 0 until height) return null
        return tiles.getOrNull(y * width + x)
    }

    fun copyWithTileSelected(x: Int, y: Int): MapGrid {
        val newTiles = tiles.map { tile ->
            if (tile.x == x && tile.y == y) {
                tile.copy(isSelected = !tile.isSelected)
            } else {
                tile.copy(isSelected = false)
            }
        }
        return copy(tiles = newTiles)
    }

    fun copyWithBuilding(x: Int, y: Int, buildingType: BuildingType?): MapGrid {
        val newTiles = tiles.map { tile ->
            if (tile.x == x && tile.y == y) {
                tile.copy(building = buildingType, isAI = false)
            } else {
                tile.copy()
            }
        }
        return copy(tiles = newTiles).updateVisibility()
    }

    fun copyWithUnitMoved(fromX: Int, fromY: Int, toX: Int, toY: Int): MapGrid {
        val sourceTile = getTile(fromX, fromY) ?: return this
        val targetTile = getTile(toX, toY) ?: return this

        val movingWorkers = sourceTile.workersCount
        val movingSoldiers = sourceTile.soldiersCount

        val newTiles = tiles.map { tile ->
            when {
                tile.x == fromX && tile.y == fromY -> tile.copy(
                    workersCount = 0,
                    soldiersCount = 0,
                    isSelected = false
                )
                tile.x == toX && tile.y == toY -> {
                    val newWorkers = tile.workersCount + movingWorkers
                    val newSoldiers = tile.soldiersCount + movingSoldiers
                    val hasConflict = (newSoldiers > 0 || newWorkers > 0) && tile.aiUnitsCount > 0
                    tile.copy(
                        workersCount = newWorkers,
                        soldiersCount = newSoldiers,
                        hasBattle = hasConflict || tile.hasBattle,
                        isSelected = false
                    )
                }
                else -> tile.copy(isSelected = false)
            }
        }
        return copy(tiles = newTiles)
    }

    fun copyWithWorkerAdded(x: Int, y: Int, count: Int = 1): MapGrid {
        val newTiles = tiles.map { tile ->
            if (tile.x == x && tile.y == y) {
                tile.copy(workersCount = tile.workersCount + count)
            } else {
                tile.copy()
            }
        }
        return copy(tiles = newTiles)
    }

    fun copyWithSoldierAdded(x: Int, y: Int, count: Int = 1): MapGrid {
        val newTiles = tiles.map { tile ->
            if (tile.x == x && tile.y == y) {
                tile.copy(soldiersCount = tile.soldiersCount + count)
            } else {
                tile.copy()
            }
        }
        return copy(tiles = newTiles)
    }

    fun updateAIUnitsMarch(aiTotalUnits: Int, isAttacking: Boolean): MapGrid {
        // AI units march southward from North base (y = 2) towards player base (y = 14)
        val marchProgress = if (isAttacking) 12 else 3
        val aiY = (2 + (marchProgress)).coerceAtMost(14)
        val aiX = 14

        val newTiles = tiles.map { tile ->
            val isAiPos = (tile.x == aiX && tile.y == aiY)
            val aiCount = if (isAiPos) aiTotalUnits.coerceAtLeast(1) else 0
            val hasConflict = aiCount > 0 && (tile.soldiersCount > 0 || tile.workersCount > 0 || (tile.building != null && !tile.isAI))
            tile.copy(
                aiUnitsCount = aiCount,
                hasBattle = hasConflict
            )
        }
        return copy(tiles = newTiles)
    }

    fun updateVisibility(): MapGrid {
        val visibleCoords = mutableSetOf<Pair<Int, Int>>()
        val sightRadius = 5

        // Collect all vision sources (player buildings)
        for (tile in tiles) {
            if (tile.building != null && !tile.isAI) {
                for (dx in -sightRadius..sightRadius) {
                    for (dy in -sightRadius..sightRadius) {
                        if (dx * dx + dy * dy <= sightRadius * sightRadius) {
                            val nx = tile.x + dx
                            val ny = tile.y + dy
                            if (nx in 0 until width && ny in 0 until height) {
                                visibleCoords.add(Pair(nx, ny))
                            }
                        }
                    }
                }
            }
        }

        // Default starting vision around center (14, 14) if no buildings yet
        if (visibleCoords.isEmpty()) {
            for (dx in -sightRadius..sightRadius) {
                for (dy in -sightRadius..sightRadius) {
                    val nx = 14 + dx
                    val ny = 14 + dy
                    if (nx in 0 until width && ny in 0 until height) {
                        visibleCoords.add(Pair(nx, ny))
                    }
                }
            }
        }

        val newTiles = tiles.map { tile ->
            val p = Pair(tile.x, tile.y)
            val isVis = visibleCoords.contains(p)
            val isExp = tile.isExplored || isVis
            tile.copy(isVisible = isVis, isExplored = isExp)
        }
        return copy(tiles = newTiles)
    }

    companion object {
        fun generateDefaultMap(width: Int, height: Int): List<MapTile> {
            val list = mutableListOf<MapTile>()
            for (y in 0 until height) {
                for (x in 0 until width) {
                    val terrain = when {
                        // Central clearing for starting town center
                        x in 13..16 && y in 13..16 -> TerrainType.GRASS
                        // AI North base clearing
                        x in 13..16 && y in 1..4 -> TerrainType.GRASS
                        // Gold mines in top-left and bottom-right corners
                        (x in 2..4 && y in 2..4) || (x in 25..27 && y in 25..27) -> TerrainType.GOLD_MINE
                        // Stone mines along upper-right and lower-left
                        (x in 24..27 && y in 3..6) || (x in 3..6 && y in 24..27) -> TerrainType.STONE_MINE
                        // Forest clusters surrounding the center and perimeter
                        (x in 8..11 && y in 8..12) || (x in 18..21 && y in 18..22) ||
                        (x in 0..1 || x in 28..29) || (y in 0..1 || y in 28..29) ||
                        ((x + y) % 7 == 0 && x in 5..24 && y in 5..24) -> TerrainType.FOREST
                        else -> TerrainType.GRASS
                    }
                    val building = when {
                        x == 14 && y == 14 -> BuildingType.TOWN_CENTER
                        x == 13 && y == 14 -> BuildingType.HOUSE
                        x == 14 && y == 2 -> BuildingType.TOWN_CENTER // AI Town Center (North)
                        x == 14 && y == 4 -> BuildingType.BARRACKS // AI Barracks (North)
                        else -> null
                    }
                    val isAI = (x == 14 && y == 2) || (x == 14 && y == 4)
                    val workersCount = if (x == 14 && y == 14) 5 else 0 // Initial 5 workers at Town Center
                    val aiUnitsCount = if (x == 14 && y == 3) 1 else 0 // Initial AI scout unit at north base

                    list.add(
                        MapTile(
                            x = x,
                            y = y,
                            terrain = terrain,
                            building = building,
                            workersCount = workersCount,
                            aiUnitsCount = aiUnitsCount,
                            isAI = isAI
                        )
                    )
                }
            }
            // Initial visibility computation
            val sightRadius = 5
            val visibleCoords = mutableSetOf<Pair<Int, Int>>()
            for (tile in list) {
                if (tile.building != null && !tile.isAI) {
                    for (dx in -sightRadius..sightRadius) {
                        for (dy in -sightRadius..sightRadius) {
                            if (dx * dx + dy * dy <= sightRadius * sightRadius) {
                                val nx = tile.x + dx
                                val ny = tile.y + dy
                                if (nx in 0 until width && ny in 0 until height) {
                                    visibleCoords.add(Pair(nx, ny))
                                }
                            }
                        }
                    }
                }
            }
            return list.map { tile ->
                val p = Pair(tile.x, tile.y)
                val isVis = visibleCoords.contains(p)
                tile.copy(isVisible = isVis, isExplored = isVis)
            }
        }
    }
}
