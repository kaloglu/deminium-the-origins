package com.kaloglu.dominium.origins.game

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import com.kaloglu.dominium.origins.map.TerrainType
import com.kaloglu.dominium.origins.map.MapGrid
import com.kaloglu.dominium.origins.map.MapTile

class GameViewModel : ViewModel() {

    private val _gameState = MutableStateFlow(GameState())
    val gameState: StateFlow<GameState> = _gameState.asStateFlow()

    private var gameLoopJob: Job? = null
    private var movementLoopJob: Job? = null
    private val aiController = AIController()
    private var selectedTileCoords: Pair<Int, Int>? = null
    private var selectedBuildingCoords: Pair<Int, Int>? = null

    init {
        startGameLoop()
        startMovementLoop()
    }

    private fun startMovementLoop() {
        movementLoopJob?.cancel()
        movementLoopJob = viewModelScope.launch(Dispatchers.Default) {
            while (isActive) {
                delay(100L)
                advanceMovementAndConstruction(100L)
            }
        }
    }

    internal fun advanceMovementAndConstruction(elapsedMillis: Long) {
        require(elapsedMillis > 0L)
        _gameState.update { state ->
            advanceConstruction(
                state.copy(mapGrid = state.mapGrid.advanceMovements(elapsedMillis)),
                elapsedMillis
            )
        }
    }

    private fun startGameLoop() {
        gameLoopJob?.cancel()
        gameLoopJob = viewModelScope.launch(Dispatchers.Default) {
            while (isActive) {
                delay(1000L) // 1 second tick
                tick()
            }
        }
    }

    fun tick() {
        _gameState.update { state ->
            val aiUpdatedState = aiController.updateAI(state)
            val combatState = advanceAttackOrder(aiUpdatedState, 1_000L)
            val newFood = combatState.food + combatState.foodPerSecond
            val newWood = combatState.wood + combatState.woodPerSecond
            val newStone = combatState.stone + combatState.stonePerSecond
            val newGold = combatState.gold + combatState.goldPerSecond

            val updatedGrid = combatState.mapGrid.updateAIUnitsMarch(
                aiTotalUnits = combatState.aiArmyCount,
                isAttacking = combatState.isUnderAttack
            )
            val deliveredGrid = updatedGrid
                .copy(deliveredFood = 0, deliveredWood = 0, deliveredStone = 0, deliveredGold = 0)

            combatState.copy(
                food = newFood + updatedGrid.deliveredFood,
                wood = newWood + updatedGrid.deliveredWood,
                stone = newStone + updatedGrid.deliveredStone,
                gold = newGold + updatedGrid.deliveredGold,
                mapGrid = deliveredGrid
            )
        }
    }

    // Touch RTS Control: Select Tile & Move Units
    fun selectTile(tile: com.kaloglu.dominium.origins.map.MapTile) {
        val selected = selectedTileCoords
        _gameState.update { state ->
            val targetBuilding = state.mapGrid.getBuildingAnchor(tile.x, tile.y)
            if (selected == null) {
                if (targetBuilding != null) {
                    selectedBuildingCoords = targetBuilding.x to targetBuilding.y
                    selectedTileCoords = null
                } else if (tile.workersCount > 0 || tile.soldiersCount > 0) {
                    selectedTileCoords = tile.x to tile.y
                    selectedBuildingCoords = null
                } else {
                    selectedBuildingCoords = null
                    selectedTileCoords = null
                }
                state.copy(mapGrid = state.mapGrid.copyWithTileSelected(
                    targetBuilding?.x ?: tile.x,
                    targetBuilding?.y ?: tile.y
                ))
            } else if (selected == (tile.x to tile.y)) {
                selectedTileCoords = null
                selectedBuildingCoords = null
                state.copy(mapGrid = state.mapGrid.copyWithTileSelected(tile.x, tile.y))
            } else if (targetBuilding != null && !targetBuilding.isAI) {
                selectedTileCoords = null
                selectedBuildingCoords = targetBuilding.x to targetBuilding.y
                state.copy(
                    mapGrid = state.mapGrid.copyWithTileSelected(targetBuilding.x, targetBuilding.y)
                )
            } else {
                val source = state.mapGrid.getTile(selected.first, selected.second)
                selectedTileCoords = null
                when {
                    source?.workersCount?.let { it > 0 } == true &&
                        tile.resourceTypeOrNull() != null -> {
                        val resourceType = tile.resourceTypeOrNull()!!
                        val oldRole = state.mapGrid.workerTaskAt(selected.first, selected.second)
                        val updatedGrid = state.mapGrid.copyWithWorkerAssigned(
                            selected.first,
                            selected.second,
                            tile.x,
                            tile.y,
                            resourceType
                        )
                        if (updatedGrid == state.mapGrid) {
                            state.copy(mapGrid = state.mapGrid.copyWithTileSelected(tile.x, tile.y))
                        } else {
                            state.copy(
                                mapGrid = updatedGrid,
                                idleWorkers = state.idleWorkers - if (oldRole == null) 1 else 0
                            ).changeWorkerRole(oldRole, resourceType)
                        }
                    }
                    source?.soldiersCount?.let { it > 0 } == true &&
                        targetBuilding?.isAI == true &&
                        targetBuilding.building != null -> {
                        selectedBuildingCoords = targetBuilding.x to targetBuilding.y
                        val unitType = if (state.spearmen > 0) UnitType.SPEARMAN else UnitType.CLUBMAN
                        state.copy(
                            mapGrid = state.mapGrid.copyWithTileSelected(targetBuilding.x, targetBuilding.y),
                            attackOrder = AttackOrder(
                                targetBuilding.x,
                                targetBuilding.y,
                                unitType,
                                source.soldiersCount
                            )
                        )
                    }
                    else -> {
                        selectedBuildingCoords = targetBuilding?.let { it.x to it.y }
                        val movedState = moveSelectedUnit(state, selected, tile.x, tile.y)
                        movedState.copy(
                            mapGrid = movedState.mapGrid.copyWithTileSelected(
                                targetBuilding?.x ?: tile.x,
                                targetBuilding?.y ?: tile.y
                            )
                        )
                    }
                }
            }
        }
    }

    fun moveUnit(fromX: Int, fromY: Int, toX: Int, toY: Int) {
        _gameState.update { state ->
            moveSelectedUnit(state, fromX to fromY, toX, toY)
        }
    }

    private fun moveSelectedUnit(
        state: GameState,
        sourcePoint: Pair<Int, Int>,
        targetX: Int,
        targetY: Int
    ): GameState {
        val source = state.mapGrid.getTile(sourcePoint.first, sourcePoint.second) ?: return state
        if (source.workersCount > 0) {
            val oldRole = state.mapGrid.workerTaskAt(source.x, source.y)
            val updatedGrid = state.mapGrid.copyWithOneWorkerMoved(source.x, source.y, targetX, targetY)
            if (updatedGrid == state.mapGrid) return state
            return state.copy(mapGrid = updatedGrid).changeWorkerRole(oldRole, null)
        }
        return state.copy(
            mapGrid = state.mapGrid.copyWithOneSoldierMoved(
                sourcePoint.first,
                sourcePoint.second,
                targetX,
                targetY
            )
        )
    }

    private fun GameState.changeWorkerRole(
        oldRole: ResourceType?,
        newRole: ResourceType?
    ): GameState {
        if (oldRole == newRole) return this
        val withOldRoleRemoved = when (oldRole) {
            ResourceType.FOOD -> copy(farmers = (farmers - 1).coerceAtLeast(0))
            ResourceType.WOOD -> copy(woodcutters = (woodcutters - 1).coerceAtLeast(0))
            ResourceType.STONE -> copy(stoneMiners = (stoneMiners - 1).coerceAtLeast(0))
            ResourceType.GOLD -> copy(goldMiners = (goldMiners - 1).coerceAtLeast(0))
            null -> this
        }
        val withNewRoleAdded = when (newRole) {
            ResourceType.FOOD -> withOldRoleRemoved.copy(farmers = withOldRoleRemoved.farmers + 1)
            ResourceType.WOOD -> withOldRoleRemoved.copy(woodcutters = withOldRoleRemoved.woodcutters + 1)
            ResourceType.STONE -> withOldRoleRemoved.copy(stoneMiners = withOldRoleRemoved.stoneMiners + 1)
            ResourceType.GOLD -> withOldRoleRemoved.copy(goldMiners = withOldRoleRemoved.goldMiners + 1)
            null -> withOldRoleRemoved
        }
        return withNewRoleAdded.copy(
            idleWorkers = (withNewRoleAdded.idleWorkers +
                if (oldRole != null && newRole == null) 1 else 0).coerceAtLeast(0)
        )
    }

    // Manual gathering
    fun gatherFood(amount: Double = 1.0) {
        _gameState.update { it.copy(food = it.food + amount) }
    }

    fun gatherWood(amount: Double = 1.0) {
        _gameState.update { it.copy(wood = it.wood + amount) }
    }

    fun gatherStone(amount: Double = 1.0) {
        _gameState.update { it.copy(stone = it.stone + amount) }
    }

    fun gatherGold(amount: Double = 1.0) {
        _gameState.update { it.copy(gold = it.gold + amount) }
    }

    // Train Peasant (Köylü Eğit - Maliyet: 50 Yemek)
    fun trainPeasant(): Boolean {
        var success = false
        _gameState.update { state ->
            val costFood = 50.0
            val selectedBuilding = selectedBuildingCoords?.let { (x, y) ->
                state.mapGrid.getTile(x, y)?.building
            }
            val selectedBuildingUnderConstruction = selectedBuildingCoords?.let { (x, y) ->
                state.mapGrid.getTile(x, y)?.isUnderConstruction
            } ?: true
            if (selectedBuilding == BuildingType.TOWN_CENTER &&
                !selectedBuildingUnderConstruction &&
                state.food >= costFood &&
                state.population < state.maxPopulation
            ) {
                success = true
                val updatedGrid = state.mapGrid.copyWithWorkerAdded(
                    MapGrid.STARTING_WORKERS_X,
                    MapGrid.STARTING_WORKERS_Y
                )
                state.copy(
                    food = state.food - costFood,
                    population = state.population + 1,
                    idleWorkers = state.idleWorkers + 1,
                    mapGrid = updatedGrid
                )
            } else state
        }
        return success
    }

    // Worker management
    fun assignWorker(type: ResourceType) {
        _gameState.update { state ->
            if (state.idleWorkers > 0) {
                val updatedGrid = state.mapGrid.copyWithNearestWorkerAssigned(
                    MapGrid.STARTING_WORKERS_X,
                    MapGrid.STARTING_WORKERS_Y,
                    type.terrain()
                )
                if (updatedGrid == state.mapGrid) {
                    state
                } else {
                    state.changeWorkerRole(null, type).copy(
                        idleWorkers = state.idleWorkers - 1,
                        mapGrid = updatedGrid
                    )
                }
            } else state
        }
    }

    fun unassignWorker(type: ResourceType) {
        _gameState.update { state ->
            if (state.workerCount(type) > 0) {
                val updatedGrid = state.mapGrid.copyWithOneWorkerUnassigned(type)
                if (updatedGrid == state.mapGrid) {
                    state
                } else {
                    state.changeWorkerRole(type, null).copy(mapGrid = updatedGrid)
                }
            } else {
                state
            }
        }
    }

    // Unified Building Construction
    fun buildStructure(type: BuildingType): Boolean {
        val state = _gameState.value
        val builderX = MapGrid.STARTING_WORKERS_X
        val builderY = MapGrid.STARTING_WORKERS_Y
        val target = state.mapGrid.tiles
            .asSequence()
            .filter { state.mapGrid.canPlaceBuilding(it.x, it.y, type) }
            .minByOrNull {
                kotlin.math.abs(it.x - builderX) + kotlin.math.abs(it.y - builderY)
            } ?: return false
        return startConstruction(type, target.x, target.y, builderX, builderY)
    }

    fun startConstruction(
        type: BuildingType,
        x: Int,
        y: Int,
        builderX: Int,
        builderY: Int
    ): Boolean {
        var started = false
        _gameState.update { state ->
            val cost = type.constructionCost(state.currentAgeIndex) ?: return@update state
            val builderTile = state.mapGrid.getTile(builderX, builderY)
            if (state.idleWorkers < 1 ||
                builderTile?.workersCount?.let { it > 0 } != true ||
                state.mapGrid.workerTaskAt(builderX, builderY) != null ||
                !state.mapGrid.canPlaceBuilding(x, y, type) ||
                state.food < cost.first ||
                state.wood < cost.second ||
                state.stone < cost.third
            ) {
                return@update state
            }
            val constructionGrid = state.mapGrid
                .copyWithOneWorkerRemoved(builderX, builderY)
                .copyWithConstructionStarted(x, y, type)
            if (constructionGrid == state.mapGrid) return@update state
            started = true
            state.copy(
                food = state.food - cost.first,
                wood = state.wood - cost.second,
                stone = state.stone - cost.third,
                idleWorkers = state.idleWorkers - 1,
                mapGrid = constructionGrid,
                constructionProjects = state.constructionProjects + ConstructionProject(
                    x = x,
                    y = y,
                    building = type,
                    totalHealth = type.maxHealth.toDouble()
                )
            )
        }
        return started
    }

    fun addConstructionWorker(x: Int, y: Int): Boolean {
        var added = false
        _gameState.update { state ->
            val projectIndex = state.constructionProjects.indexOfFirst {
                it.x == x && it.y == y
            }
            val source = state.mapGrid.getTile(
                MapGrid.STARTING_WORKERS_X,
                MapGrid.STARTING_WORKERS_Y
            )
            if (projectIndex < 0 || state.idleWorkers <= 0 || source?.workersCount?.let { it > 0 } != true) {
                return@update state
            }
            val updatedGrid = state.mapGrid.copyWithOneWorkerRemoved(
                MapGrid.STARTING_WORKERS_X,
                MapGrid.STARTING_WORKERS_Y
            )
            val projects = state.constructionProjects.toMutableList()
            projects[projectIndex] = projects[projectIndex].copy(
                builderCount = projects[projectIndex].builderCount + 1
            )
            added = true
            state.copy(
                idleWorkers = state.idleWorkers - 1,
                mapGrid = updatedGrid,
                constructionProjects = projects
            )
        }
        return added
    }

    // Individual build wrappers
    fun buildTownCenter() = buildStructure(BuildingType.TOWN_CENTER)
    fun buildWoodcutterCamp() = buildStructure(BuildingType.WOODCUTTER_CAMP)
    fun buildMine() = buildStructure(BuildingType.MINE)
    fun buildBarracks() = buildStructure(BuildingType.BARRACKS)
    fun buildFarm() = buildStructure(BuildingType.FARM)
    fun buildHouse() = buildStructure(BuildingType.HOUSE)
    fun buildBlacksmith() = buildStructure(BuildingType.BLACKSMITH)
    fun buildUniversity() = buildStructure(BuildingType.UNIVERSITY)

    // Unit training
    fun trainUnit(type: UnitType): Boolean {
        var success = false
        _gameState.update { state ->
            val selectedBuilding = selectedBuildingCoords?.let { (x, y) ->
                state.mapGrid.getTile(x, y)?.building
            }
            val underConstruction = selectedBuildingCoords?.let { (x, y) ->
                state.mapGrid.getTile(x, y)?.isUnderConstruction
            } ?: true
            if (selectedBuilding != BuildingType.BARRACKS || underConstruction) return@update state
            val (costFood, costWood, costStone, requiredBuilding) = when (type) {
                UnitType.CLUBMAN -> Quad(30.0, 10.0, 0.0, state.barracks > 0)
                UnitType.SPEARMAN -> {
                    if (state.currentAgeIndex < 1) return@update state // Requires Bronze Age
                    Quad(40.0, 20.0, 10.0, state.barracks > 0 && state.blacksmiths > 0)
                }
            }

            if (requiredBuilding && state.food >= costFood && state.wood >= costWood && state.stone >= costStone) {
                val targetX = selectedBuildingCoords!!.first
                val targetY = selectedBuildingCoords!!.second

                if (state.idleWorkers > 0) {
                    success = true
                    val updatedGrid = state.mapGrid.copyWithSoldierAdded(
                        targetX,
                        targetY,
                        1
                    ).copyWithOneWorkerRemoved(
                        MapGrid.STARTING_WORKERS_X,
                        MapGrid.STARTING_WORKERS_Y
                    )
                    when (type) {
                        UnitType.CLUBMAN -> state.copy(
                            food = state.food - costFood,
                            wood = state.wood - costWood,
                            stone = state.stone - costStone,
                            idleWorkers = state.idleWorkers - 1,
                            clubmen = state.clubmen + 1,
                            mapGrid = updatedGrid
                        )
                        UnitType.SPEARMAN -> state.copy(
                            food = state.food - costFood,
                            wood = state.wood - costWood,
                            stone = state.stone - costStone,
                            idleWorkers = state.idleWorkers - 1,
                            spearmen = state.spearmen + 1,
                            mapGrid = updatedGrid
                        )
                    }
                } else if (state.population < state.maxPopulation) {
                    success = true
                    val updatedGrid = state.mapGrid.copyWithSoldierAdded(
                        MapGrid.STARTING_WORKERS_X,
                        MapGrid.STARTING_WORKERS_Y,
                        1
                    )
                    when (type) {
                        UnitType.CLUBMAN -> state.copy(
                            food = state.food - costFood,
                            wood = state.wood - costWood,
                            stone = state.stone - costStone,
                            population = state.population + 1,
                            clubmen = state.clubmen + 1,
                            mapGrid = updatedGrid
                        )
                        UnitType.SPEARMAN -> state.copy(
                            food = state.food - costFood,
                            wood = state.wood - costWood,
                            stone = state.stone - costStone,
                            population = state.population + 1,
                            spearmen = state.spearmen + 1,
                            mapGrid = updatedGrid
                        )
                    }
                } else state
            } else state
        }
        return success
    }

    fun trainClubman() = trainUnit(UnitType.CLUBMAN)
    fun trainSpearman() = trainUnit(UnitType.SPEARMAN)

    fun researchMeleeTraining(): Boolean = researchUpgrade(
        costFood = 100.0,
        costWood = 0.0,
        costStone = 0.0,
        costGold = 100.0,
        alreadyResearched = { it.meleeUpgradeResearched },
        applyUpgrade = { it.copy(meleeUpgradeResearched = true) }
    )

    fun researchAgilityTraining(): Boolean = researchUpgrade(
        costFood = 100.0,
        costWood = 100.0,
        costStone = 0.0,
        costGold = 0.0,
        alreadyResearched = { it.agilityUpgradeResearched },
        applyUpgrade = { it.copy(agilityUpgradeResearched = true) }
    )

    fun researchHammerUpgrade(): Boolean = researchConstructionUpgrade(
        buildingType = BuildingType.BLACKSMITH,
        level = { it.hammerUpgradeLevel },
        applyLevel = { state, nextLevel -> state.copy(hammerUpgradeLevel = nextLevel) },
        costWood = 0.0,
        costGold = 100.0
    )

    fun researchArchitectureUpgrade(): Boolean = researchConstructionUpgrade(
        buildingType = BuildingType.UNIVERSITY,
        level = { it.architectureUpgradeLevel },
        applyLevel = { state, nextLevel -> state.copy(architectureUpgradeLevel = nextLevel) },
        costWood = 100.0,
        costGold = 0.0
    )

    private fun researchConstructionUpgrade(
        buildingType: BuildingType,
        level: (GameState) -> Int,
        applyLevel: (GameState, Int) -> GameState,
        costWood: Double,
        costGold: Double
    ): Boolean {
        var researched = false
        _gameState.update { state ->
            val selected = selectedBuildingCoords?.let { (x, y) ->
                state.mapGrid.getTile(x, y)
            }
            if (selected?.building != buildingType ||
                selected.isUnderConstruction ||
                level(state) >= 3 ||
                state.food < 100.0 ||
                state.wood < costWood ||
                state.gold < costGold
            ) {
                return@update state
            }
            researched = true
            applyLevel(state, level(state) + 1).copy(
                food = state.food - 100.0,
                wood = state.wood - costWood,
                gold = state.gold - costGold
            )
        }
        return researched
    }

    private fun researchUpgrade(
        costFood: Double,
        costWood: Double,
        costStone: Double,
        costGold: Double,
        alreadyResearched: (GameState) -> Boolean,
        applyUpgrade: (GameState) -> GameState
    ): Boolean {
        var researched = false
        _gameState.update { state ->
            val selectedBuilding = selectedBuildingCoords?.let { (x, y) ->
                state.mapGrid.getTile(x, y)?.building
            }
            val underConstruction = selectedBuildingCoords?.let { (x, y) ->
                state.mapGrid.getTile(x, y)?.isUnderConstruction
            } ?: true
            if (selectedBuilding != BuildingType.BLACKSMITH ||
                underConstruction ||
                alreadyResearched(state) ||
                state.food < costFood ||
                state.wood < costWood ||
                state.stone < costStone ||
                state.gold < costGold
            ) {
                return@update state
            }
            researched = true
            applyUpgrade(state).copy(
                food = state.food - costFood,
                wood = state.wood - costWood,
                stone = state.stone - costStone,
                gold = state.gold - costGold
            )
        }
        return researched
    }

    private fun advanceConstruction(state: GameState, elapsedMillis: Long): GameState {
        if (state.constructionProjects.isEmpty()) return state
        var updated = state
        val activeProjects = mutableListOf<ConstructionProject>()
        state.constructionProjects.forEach { project ->
            val site = updated.mapGrid.getTile(project.x, project.y)
            if (site?.building != project.building || !site.isUnderConstruction) return@forEach
            val healthBuilt = project.healthBuilt +
                updated.constructionHealthPerSecond * project.builderCount * elapsedMillis / 1_000.0
            if (healthBuilt < project.totalHealth) {
                activeProjects += project.copy(healthBuilt = healthBuilt)
            } else {
                updated = completeBuilding(updated, project)
            }
        }
        return updated.copy(constructionProjects = activeProjects)
    }

    private fun completeBuilding(state: GameState, project: ConstructionProject): GameState {
        val completed = state.mapGrid.copyWithConstructionCompleted(
            project.x,
            project.y,
            project.builderCount
        )
        val withBuildingCount = when (project.building) {
            BuildingType.TOWN_CENTER -> state.copy(
                townCenters = state.townCenters + 1,
                maxPopulation = state.maxPopulation + 10
            )
            BuildingType.WOODCUTTER_CAMP -> state.copy(woodcutterCamps = state.woodcutterCamps + 1)
            BuildingType.MINE -> state.copy(mines = state.mines + 1)
            BuildingType.BARRACKS -> state.copy(barracks = state.barracks + 1)
            BuildingType.FARM -> state.copy(farms = state.farms + 1)
            BuildingType.HOUSE -> state.copy(
                houses = state.houses + 1,
                maxPopulation = state.maxPopulation + 5
            )
            BuildingType.BLACKSMITH -> state.copy(blacksmiths = state.blacksmiths + 1)
            BuildingType.UNIVERSITY -> state.copy(universities = state.universities + 1)
        }
        return withBuildingCount.copy(
            idleWorkers = withBuildingCount.idleWorkers + project.builderCount,
            mapGrid = completed
        )
    }

    fun issueAttackOrder(targetX: Int, targetY: Int, unitType: UnitType): Boolean {
        var issued = false
        _gameState.update { state ->
            val target = state.mapGrid.getBuildingAnchor(targetX, targetY)
            val unitCount = when (unitType) {
                UnitType.CLUBMAN -> state.clubmen
                UnitType.SPEARMAN -> state.spearmen
            }
            if (target?.isAI != true || target.building == null || unitCount <= 0) {
                return@update state
            }
            issued = true
            state.copy(
                attackOrder = AttackOrder(target.x, target.y, unitType, unitCount)
            )
        }
        return issued
    }

    private fun advanceAttackOrder(state: GameState, elapsedMillis: Long): GameState {
        val order = state.attackOrder ?: return state
        val target = state.mapGrid.getTile(order.targetX, order.targetY)
        if (target?.building == null || !target.isAI) {
            return state.copy(attackOrder = null)
        }
        val interval = when (order.unitType) {
            UnitType.CLUBMAN -> state.clubmanAttackIntervalMillis
            UnitType.SPEARMAN -> state.spearmanAttackIntervalMillis
        }
        val elapsed = order.elapsedMillis + elapsedMillis
        if (elapsed < interval) {
            return state.copy(attackOrder = order.copy(elapsedMillis = elapsed))
        }
        val damagePerUnit = when (order.unitType) {
            UnitType.CLUBMAN -> state.clubmanDamage
            UnitType.SPEARMAN -> state.spearmanDamage
        }
        val damagedGrid = state.mapGrid.copyWithBuildingDamaged(
            order.targetX,
            order.targetY,
            damagePerUnit * order.unitCount
        )
        val buildingRemains = damagedGrid.getTile(order.targetX, order.targetY)?.building != null
        val damagedState = state.copy(
            mapGrid = damagedGrid,
            attackOrder = if (buildingRemains) {
                order.copy(elapsedMillis = elapsed % interval)
            } else {
                null
            }
        )
        return if (buildingRemains) damagedState else {
            damagedState.decrementAiBuilding(target.building)
        }
    }

    // Age up / Advance Age
    fun advanceAge(): Boolean {
        var success = false
        _gameState.update { state ->
            val (costFood, costWood, costStone) = when (state.currentAgeIndex) {
                0 -> Triple(400.0, 400.0, 250.0) // Taş -> Tunç
                1 -> Triple(1000.0, 1000.0, 600.0) // Tunç -> Demir
                2 -> Triple(2500.0, 2500.0, 1500.0) // Demir -> Orta Çağ
                else -> Triple(0.0, 0.0, 0.0)
            }

            if (state.currentAgeIndex < state.ages.size - 1 &&
                state.food >= costFood &&
                state.wood >= costWood &&
                state.stone >= costStone
            ) {
                success = true
                state.postAgeAdvance(costFood, costWood, costStone)
            } else state
        }
        return success
    }

    fun ageUp() = advanceAge()

    override fun onCleared() {
        super.onCleared()
        gameLoopJob?.cancel()
        movementLoopJob?.cancel()
    }
}

private fun GameState.postAgeAdvance(foodCost: Double, woodCost: Double, stoneCost: Double): GameState {
    return copy(
        food = food - foodCost,
        wood = wood - woodCost,
        stone = stone - stoneCost,
        currentAgeIndex = currentAgeIndex + 1
    )
}

private fun GameState.workerCount(type: ResourceType): Int =
    when (type) {
        ResourceType.FOOD -> farmers
        ResourceType.WOOD -> woodcutters
        ResourceType.STONE -> stoneMiners
        ResourceType.GOLD -> goldMiners
    }

private fun GameState.decrementAiBuilding(building: BuildingType?): GameState =
    when (building) {
        BuildingType.TOWN_CENTER -> copy(aiTownCenters = (aiTownCenters - 1).coerceAtLeast(0))
        BuildingType.BARRACKS -> copy(aiBarracks = (aiBarracks - 1).coerceAtLeast(0))
        else -> this
    }

private fun BuildingType.constructionCost(ageIndex: Int): Triple<Double, Double, Double>? =
    when (this) {
        BuildingType.TOWN_CENTER -> Triple(0.0, 100.0, 100.0)
        BuildingType.WOODCUTTER_CAMP -> Triple(0.0, 20.0, 10.0)
        BuildingType.MINE -> Triple(0.0, 30.0, 20.0)
        BuildingType.BARRACKS -> Triple(0.0, 50.0, 30.0)
        BuildingType.FARM -> Triple(10.0, 25.0, 10.0)
        BuildingType.HOUSE -> Triple(0.0, 40.0, 20.0)
        BuildingType.BLACKSMITH -> if (ageIndex >= 1) Triple(20.0, 60.0, 40.0) else null
        BuildingType.UNIVERSITY -> if (ageIndex >= 3) Triple(200.0, 200.0, 100.0) else null
    }

private fun ResourceType.terrain(): TerrainType =
    when (this) {
        ResourceType.FOOD -> TerrainType.FOOD_SOURCE
        ResourceType.WOOD -> TerrainType.FOREST
        ResourceType.STONE -> TerrainType.STONE_MINE
        ResourceType.GOLD -> TerrainType.GOLD_MINE
    }

private fun MapTile.resourceTypeOrNull(): ResourceType? =
    when (terrain) {
        TerrainType.FOOD_SOURCE -> ResourceType.FOOD
        TerrainType.FOREST -> ResourceType.WOOD
        TerrainType.STONE_MINE -> ResourceType.STONE
        TerrainType.GOLD_MINE -> ResourceType.GOLD
        TerrainType.GRASS -> null
    }

private data class Quad<A, B, C, D>(
    val first: A,
    val second: B,
    val third: C,
    val fourth: D
)
