package com.kaloglu.dominium.origins.map

import com.kaloglu.dominium.origins.game.BuildingType
import com.kaloglu.dominium.origins.game.ResourceType
import kotlin.math.abs

data class GridPoint(val x: Int, val y: Int)

enum class UnitMovementKind {
    VILLAGER,
    SOLDIER,
    CAVALRY,
    SIEGE
}

private fun TerrainType.matches(resourceType: ResourceType): Boolean =
    when (resourceType) {
        ResourceType.FOOD -> this == TerrainType.FOOD_SOURCE
        ResourceType.WOOD -> this == TerrainType.FOREST
        ResourceType.STONE -> this == TerrainType.STONE_MINE
        ResourceType.GOLD -> this == TerrainType.GOLD_MINE
    }

enum class UnitMovementPhase {
    MOVING,
    MOVING_TO_RESOURCE,
    GATHERING,
    MOVING_TO_DROP_OFF
}

data class UnitMovement(
    val id: Long,
    val kind: UnitMovementKind,
    val workersCount: Int,
    val soldiersCount: Int,
    val path: List<GridPoint>,
    val stepIndex: Int = 0,
    val progress: Float = 0f,
    val millisecondsPerStep: Long,
    val phase: UnitMovementPhase = UnitMovementPhase.MOVING_TO_RESOURCE,
    val resourceType: ResourceType? = null,
    val dropOffPoint: GridPoint? = null,
    val gatheringElapsedMilliseconds: Long = 0L,
    val carriedResourceCount: Int = 0
)

data class MapGrid(
    val width: Int = 30,
    val height: Int = 50,
    val tiles: List<MapTile> = generateDefaultMap(width, height),
    val activeMovements: List<UnitMovement> = emptyList(),
    val deliveredFood: Int = 0,
    val deliveredWood: Int = 0,
    val deliveredStone: Int = 0,
    val deliveredGold: Int = 0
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
                tile.copy(
                    building = buildingType,
                    buildingHealth = buildingType?.maxHealth ?: 0,
                    isUnderConstruction = false,
                    isAI = false
                )
            } else {
                tile.copy()
            }
        }
        return copy(tiles = newTiles).updateVisibility()
    }

    fun canPlaceBuilding(x: Int, y: Int, building: BuildingType): Boolean {
        val (buildingWidth, buildingHeight) = building.footprint
        if (x < 0 || y < 0 || x + buildingWidth > width || y + buildingHeight > height) {
            return false
        }
        val occupiedAnchors = tiles.filter { it.building != null }
        for (tileY in y until y + buildingHeight) {
            for (tileX in x until x + buildingWidth) {
                val tile = getTile(tileX, tileY) ?: return false
                if (tile.terrain != TerrainType.GRASS) return false
                if (occupiedAnchors.any { existing ->
                        val (existingWidth, existingHeight) = existing.building!!.footprint
                        tileX in existing.x until existing.x + existingWidth &&
                            tileY in existing.y until existing.y + existingHeight
                    }
                ) return false
            }
        }
        return true
    }

    fun getBuildingAnchor(x: Int, y: Int): MapTile? =
        tiles.firstOrNull { tile ->
            val building = tile.building ?: return@firstOrNull false
            val (buildingWidth, buildingHeight) = building.footprint
            x in tile.x until tile.x + buildingWidth &&
                y in tile.y until tile.y + buildingHeight
        }

    fun copyWithConstructionStarted(x: Int, y: Int, building: BuildingType): MapGrid {
        if (!canPlaceBuilding(x, y, building)) return this
        val constructionGrid = copyWithBuilding(x, y, building)
        return constructionGrid.copy(
            tiles = constructionGrid.tiles.map { tile ->
                if (tile.x == x && tile.y == y) tile.copy(isUnderConstruction = true) else tile
            }
        )
    }

    fun copyWithConstructionCompleted(x: Int, y: Int, builderCount: Int): MapGrid {
        val completedGrid = copy(tiles = tiles.map { tile ->
            if (tile.x == x && tile.y == y) {
                tile.copy(isUnderConstruction = false)
            } else tile
        })
        return completedGrid.copyWithWorkerAdded(
            STARTING_WORKERS_X,
            STARTING_WORKERS_Y,
            builderCount
        )
    }

    fun copyWithBuildingDamaged(x: Int, y: Int, damage: Int): MapGrid {
        if (damage <= 0) return this
        val anchor = getBuildingAnchor(x, y) ?: return this
        val remainingHealth = (anchor.buildingHealth - damage).coerceAtLeast(0)
        return copy(tiles = tiles.map { tile ->
            if (tile.x == anchor.x && tile.y == anchor.y) {
                if (remainingHealth == 0) {
                    tile.copy(
                        building = null,
                        buildingHealth = 0,
                        isUnderConstruction = false,
                        isAI = false,
                        hasBattle = false
                    )
                } else {
                    tile.copy(buildingHealth = remainingHealth)
                }
            } else tile
        })
    }

    fun copyWithUnitMoved(fromX: Int, fromY: Int, toX: Int, toY: Int): MapGrid {
        val sourceTile = getTile(fromX, fromY) ?: return this
        return copyWithUnitCountMoved(
            fromX = fromX,
            fromY = fromY,
            toX = toX,
            toY = toY,
            workerCount = sourceTile.workersCount,
            soldierCount = sourceTile.soldiersCount
        )
    }

    fun copyWithOneWorkerMoved(fromX: Int, fromY: Int, toX: Int, toY: Int): MapGrid =
        copyWithUnitCountMoved(
            fromX = fromX,
            fromY = fromY,
            toX = toX,
            toY = toY,
            workerCount = 1,
            soldierCount = 0
        )

    fun copyWithOneSoldierMoved(fromX: Int, fromY: Int, toX: Int, toY: Int): MapGrid =
        copyWithUnitCountMoved(
            fromX = fromX,
            fromY = fromY,
            toX = toX,
            toY = toY,
            workerCount = 0,
            soldierCount = 1
        )

    fun copyWithNearestWorkerAssigned(originX: Int, originY: Int, terrain: TerrainType): MapGrid {
        val source = getTile(originX, originY)
            ?.takeIf { it.workersCount > 0 }
            ?: tiles
                .filter { it.workersCount > 0 }
                .minByOrNull {
                    abs(it.x - originX) + abs(it.y - originY)
                }
            ?: return this
        val nearest = tiles
            .filter { it.terrain == terrain }
            .minByOrNull { abs(it.x - source.x) + abs(it.y - source.y) }
            ?: return this
        val resourceType = when (terrain) {
            TerrainType.FOREST -> ResourceType.WOOD
            TerrainType.STONE_MINE -> ResourceType.STONE
            TerrainType.GOLD_MINE -> ResourceType.GOLD
            TerrainType.FOOD_SOURCE -> ResourceType.FOOD
            TerrainType.GRASS -> ResourceType.FOOD
        }
        return copyWithWorkerAssigned(
            source.x,
            source.y,
            nearest.x,
            nearest.y,
            resourceType
        )
    }

    fun copyWithWorkerAssigned(
        fromX: Int,
        fromY: Int,
        resourceX: Int,
        resourceY: Int,
        resourceType: ResourceType
    ): MapGrid {
        val source = getTile(fromX, fromY) ?: return this
        if (source.workersCount <= 0) return this
        val resource = getTile(resourceX, resourceY)
            ?.takeIf { it.resourceAmount > 0.0 && it.terrain.matches(resourceType) }
            ?: return this
        val dropOffBuilding = when (resourceType) {
            ResourceType.WOOD -> BuildingType.WOODCUTTER_CAMP
            ResourceType.STONE, ResourceType.GOLD -> BuildingType.MINE
            ResourceType.FOOD -> BuildingType.FARM
        }
        val dropOff = tiles.firstOrNull { it.building == dropOffBuilding }
            ?: tiles.firstOrNull { it.building == BuildingType.TOWN_CENTER }
            ?: source
        val path = buildMovementPath(source.x, source.y, resource.x, resource.y)

        val newTiles = tiles.map { tile ->
            if (tile.x == source.x && tile.y == source.y) {
                tile.copy(workersCount = (tile.workersCount - 1).coerceAtLeast(0), isSelected = false)
            } else tile.copy(isSelected = false)
        }
        val movement = UnitMovement(
            id = System.nanoTime(),
            kind = UnitMovementKind.VILLAGER,
            workersCount = 1,
            soldiersCount = 0,
            path = path,
            millisecondsPerStep = 3_000L,
            phase = UnitMovementPhase.MOVING_TO_RESOURCE,
            resourceType = resourceType,
            dropOffPoint = GridPoint(dropOff.x, dropOff.y)
        )
        return copy(tiles = newTiles, activeMovements = activeMovements + movement)
    }

    fun copyWithOneWorkerRemoved(x: Int, y: Int): MapGrid {
        val tile = getTile(x, y) ?: return this
        if (tile.workersCount <= 0) return this
        return copy(tiles = tiles.map { current ->
            if (current.x == x && current.y == y) {
                current.copy(workersCount = current.workersCount - 1)
            } else current
        })
    }

    fun workerTaskAt(x: Int, y: Int): ResourceType? {
        val tile = getTile(x, y) ?: return null
        val terrainRole = tile.terrain.resourceTypeOrNull()
        if (terrainRole != null && tile.workersCount > 0) return terrainRole
        return activeMovements.firstOrNull { movement ->
            movement.resourceType != null &&
                movement.workersCount > 0 &&
                movement.stepIndex in movement.path.indices &&
                movement.path[movement.stepIndex] == GridPoint(x, y)
        }?.resourceType
    }

    fun copyWithOneWorkerUnassigned(resourceType: ResourceType): MapGrid {
        val terrain = resourceType.terrain()
        val resourceTile = tiles.firstOrNull {
            it.terrain == terrain && it.workersCount > 0
        }
        if (resourceTile != null) {
            return copyWithOneWorkerRemoved(resourceTile.x, resourceTile.y)
                .copyWithWorkerAdded(STARTING_WORKERS_X, STARTING_WORKERS_Y)
        }
        val movement = activeMovements.firstOrNull { it.resourceType == resourceType } ?: return this
        val updatedMovements = if (movement.workersCount <= 1) {
            activeMovements - movement
        } else {
            activeMovements.map {
                if (it.id == movement.id) it.copy(workersCount = it.workersCount - 1) else it
            }
        }
        return copy(activeMovements = updatedMovements)
            .copyWithWorkerAdded(STARTING_WORKERS_X, STARTING_WORKERS_Y)
    }

    private fun copyWithUnitCountMoved(
        fromX: Int,
        fromY: Int,
        toX: Int,
        toY: Int,
        workerCount: Int,
        soldierCount: Int
    ): MapGrid {
        val sourceTile = getTile(fromX, fromY) ?: return this
        if (getTile(toX, toY) == null) return this
        if (sourceTile.workersCount < workerCount && workerCount > 0) return this
        if (sourceTile.soldiersCount < soldierCount && soldierCount > 0) return this
        if (workerCount == 0 && soldierCount == 0) return this

        val movingWorkers = workerCount
        val movingSoldiers = soldierCount
        val kind = if (movingWorkers > 0) UnitMovementKind.VILLAGER else UnitMovementKind.SOLDIER
        val millisecondsPerStep = when (kind) {
            UnitMovementKind.VILLAGER -> 3_000L
            UnitMovementKind.SOLDIER -> 2_500L
            UnitMovementKind.CAVALRY -> 1_100L
            UnitMovementKind.SIEGE -> 3_400L
        }
        val path = buildMovementPath(fromX, fromY, toX, toY)
        if (path.size <= 1) return this

        val newTiles = tiles.map { tile ->
            if (tile.x == fromX && tile.y == fromY) {
                tile.copy(
                    workersCount = (tile.workersCount - movingWorkers).coerceAtLeast(0),
                    soldiersCount = (tile.soldiersCount - movingSoldiers).coerceAtLeast(0),
                    isSelected = false
                )
            } else {
                tile.copy(isSelected = false)
            }
        }
        val movement = UnitMovement(
            id = System.nanoTime(),
            kind = kind,
            workersCount = movingWorkers,
            soldiersCount = movingSoldiers,
            path = path,
            millisecondsPerStep = millisecondsPerStep,
            phase = if (movingWorkers > 0) UnitMovementPhase.MOVING else UnitMovementPhase.MOVING
        )
        return copy(tiles = newTiles, activeMovements = activeMovements + movement)
    }

    fun advanceMovements(elapsedMilliseconds: Long): MapGrid {
        if (activeMovements.isEmpty()) return this

        val arrivedWorkers = mutableMapOf<GridPoint, Int>()
        val arrivedSoldiers = mutableMapOf<GridPoint, Int>()
        val remaining = mutableListOf<UnitMovement>()
        var deliveredFoodCount = deliveredFood
        var deliveredWoodCount = deliveredWood
        var deliveredStoneCount = deliveredStone
        var deliveredGoldCount = deliveredGold
        var updatedTiles = tiles.toMutableList()

        activeMovements.forEach { movement ->
            if (movement.phase == UnitMovementPhase.GATHERING) {
                val gatheredElapsed = movement.gatheringElapsedMilliseconds + elapsedMilliseconds
                if (gatheredElapsed >= 10_000L) {
                    val resourcePoint = GridPoint(
                        movement.path.last().x,
                        movement.path.last().y
                    )
                    val resourceIndex = resourcePoint.y * width + resourcePoint.x
                    if (resourceIndex in updatedTiles.indices) {
                        val resourceTile = updatedTiles[resourceIndex]
                        resourceTile.resourceAmount = (resourceTile.resourceAmount - 5.0).coerceAtLeast(0.0)
                        if (resourceTile.resourceAmount <= 0.0) {
                            updatedTiles[resourceIndex] = resourceTile.copy(terrain = TerrainType.GRASS, resourceAmount = 0.0)
                        } else {
                            updatedTiles[resourceIndex] = resourceTile
                        }
                        updatedTiles[resourceIndex] = updatedTiles[resourceIndex].copy(
                            workersCount = (updatedTiles[resourceIndex].workersCount - 1).coerceAtLeast(0)
                        )
                    }
                    val dropOff = movement.dropOffPoint ?: resourcePoint
                    val dropOffPath = buildMovementPath(resourcePoint.x, resourcePoint.y, dropOff.x, dropOff.y)
                    remaining += movement.copy(
                        phase = UnitMovementPhase.MOVING_TO_DROP_OFF,
                        path = dropOffPath,
                        stepIndex = 0,
                        progress = 0f,
                        gatheringElapsedMilliseconds = 0L,
                        carriedResourceCount = 5
                    )
                } else {
                    remaining += movement.copy(gatheringElapsedMilliseconds = gatheredElapsed)
                }
                return@forEach
            }

            var progress = movement.progress + elapsedMilliseconds.toFloat() / movement.millisecondsPerStep.toFloat()
            var stepIndex = movement.stepIndex

            while (progress >= 1f && stepIndex < movement.path.lastIndex) {
                progress -= 1f
                stepIndex++
            }

            if (stepIndex >= movement.path.lastIndex) {
                val destination = movement.path.last()
                if (movement.phase == UnitMovementPhase.MOVING_TO_RESOURCE) {
                    arrivedWorkers[destination] = (arrivedWorkers[destination] ?: 0) + movement.workersCount
                    remaining += movement.copy(
                        phase = UnitMovementPhase.GATHERING,
                        stepIndex = movement.path.lastIndex,
                        progress = 0f,
                        gatheringElapsedMilliseconds = 0L
                    )
                } else if (movement.phase == UnitMovementPhase.MOVING_TO_DROP_OFF) {
                    arrivedWorkers[destination] = (arrivedWorkers[destination] ?: 0) + movement.workersCount
                    when (movement.resourceType) {
                        ResourceType.FOOD -> deliveredFoodCount += movement.carriedResourceCount
                        ResourceType.WOOD -> deliveredWoodCount += movement.carriedResourceCount
                        ResourceType.STONE -> deliveredStoneCount += movement.carriedResourceCount
                        ResourceType.GOLD -> deliveredGoldCount += movement.carriedResourceCount
                        null -> Unit
                    }

                    val newResourcePoint = findNearestResource(destination, movement.resourceType)
                    if (newResourcePoint != null) {
                        val returnPath = buildMovementPath(destination.x, destination.y, newResourcePoint.x, newResourcePoint.y)
                        remaining += movement.copy(
                            phase = UnitMovementPhase.MOVING_TO_RESOURCE,
                            path = returnPath,
                            stepIndex = 0,
                            progress = 0f,
                            carriedResourceCount = 0
                        )
                    }
                } else {
                    arrivedWorkers[destination] = (arrivedWorkers[destination] ?: 0) + movement.workersCount
                    arrivedSoldiers[destination] = (arrivedSoldiers[destination] ?: 0) + movement.soldiersCount
                }
            } else {
                remaining += movement.copy(stepIndex = stepIndex, progress = progress.coerceIn(0f, 1f))
            }
        }

        val newTiles = updatedTiles.map { tile ->
            val point = GridPoint(tile.x, tile.y)
            val workers = arrivedWorkers[point] ?: 0
            val soldiers = arrivedSoldiers[point] ?: 0
            val revealedTile = revealAroundTile(tile)
            if (workers == 0 && soldiers == 0) {
                revealedTile
            } else {
                val hasConflict = (tile.soldiersCount + soldiers > 0 || tile.workersCount + workers > 0) && tile.aiUnitsCount > 0
                revealedTile.copy(
                    workersCount = revealedTile.workersCount + workers,
                    soldiersCount = revealedTile.soldiersCount + soldiers,
                    hasBattle = hasConflict || revealedTile.hasBattle
                )
            }
        }
        return copy(
            tiles = newTiles,
            activeMovements = remaining,
            deliveredFood = deliveredFoodCount,
            deliveredWood = deliveredWoodCount,
            deliveredStone = deliveredStoneCount,
            deliveredGold = deliveredGoldCount
        )
    }

    private fun findNearestResource(origin: GridPoint, resourceType: ResourceType?): GridPoint? {
        val terrain = when (resourceType) {
            ResourceType.FOOD -> TerrainType.FOOD_SOURCE
            ResourceType.WOOD -> TerrainType.FOREST
            ResourceType.STONE -> TerrainType.STONE_MINE
            ResourceType.GOLD -> TerrainType.GOLD_MINE
            null -> TerrainType.GRASS
        }
        return tiles
            .filter { it.terrain == terrain && it.resourceAmount > 0.0 }
            .minByOrNull { kotlin.math.abs(it.x - origin.x) + kotlin.math.abs(it.y - origin.y) }
            ?.let { GridPoint(it.x, it.y) }
    }

    private fun revealAroundTile(tile: MapTile): MapTile {
        val revealingPoints = activeMovements
            .mapNotNull { movement ->
                if (movement.phase == UnitMovementPhase.MOVING ||
                    movement.phase == UnitMovementPhase.MOVING_TO_RESOURCE ||
                    movement.phase == UnitMovementPhase.GATHERING
                ) {
                    movement.path.lastOrNull()
                } else null
            }
        val shouldReveal = revealingPoints.any { point ->
            kotlin.math.abs(point.x - tile.x) <= 4 &&
                kotlin.math.abs(point.y - tile.y) <= 4
        }
        return if (shouldReveal) {
            tile.copy(isVisible = true, isExplored = true)
        } else {
            tile
        }
    }

    private fun buildMovementPath(fromX: Int, fromY: Int, toX: Int, toY: Int): List<GridPoint> {
        val path = mutableListOf(GridPoint(fromX, fromY))
        var x = fromX
        var y = fromY
        while (x != toX) {
            x += if (toX > x) 1 else -1
            path += GridPoint(x, y)
        }
        while (y != toY) {
            y += if (toY > y) 1 else -1
            path += GridPoint(x, y)
        }
        return path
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
                        // Randomized-looking food patches around the map
                        (x in 6..8 && y in 7..9) || (x in 21..23 && y in 20..22) ||
                        (x in 20..22 && y in 7..9) -> TerrainType.FOOD_SOURCE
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
                        else -> null
                    }
                    val isAI = false
                    val workersCount = if (x == STARTING_WORKERS_X && y == STARTING_WORKERS_Y) {
                        INITIAL_WORKER_COUNT
                    } else 0
                    val aiUnitsCount = 0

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

        const val STARTING_TOWN_CENTER_X = 14
        const val STARTING_TOWN_CENTER_Y = 14
        const val STARTING_WORKERS_X = 18
        const val STARTING_WORKERS_Y = 14
        const val INITIAL_WORKER_COUNT = 5
    }

    private fun TerrainType.resourceTypeOrNull(): ResourceType? =
        when (this) {
            TerrainType.FOOD_SOURCE -> ResourceType.FOOD
            TerrainType.FOREST -> ResourceType.WOOD
            TerrainType.STONE_MINE -> ResourceType.STONE
            TerrainType.GOLD_MINE -> ResourceType.GOLD
            TerrainType.GRASS -> null
        }

    private fun ResourceType.terrain(): TerrainType =
        when (this) {
            ResourceType.FOOD -> TerrainType.FOOD_SOURCE
            ResourceType.WOOD -> TerrainType.FOREST
            ResourceType.STONE -> TerrainType.STONE_MINE
            ResourceType.GOLD -> TerrainType.GOLD_MINE
        }

    private fun TerrainType.matches(resourceType: ResourceType): Boolean =
        resourceType == resourceType()

    private fun TerrainType.resourceType(): ResourceType? =
        when (this) {
            TerrainType.FOOD_SOURCE -> ResourceType.FOOD
            TerrainType.FOREST -> ResourceType.WOOD
            TerrainType.STONE_MINE -> ResourceType.STONE
            TerrainType.GOLD_MINE -> ResourceType.GOLD
            TerrainType.GRASS -> null
        }
}
