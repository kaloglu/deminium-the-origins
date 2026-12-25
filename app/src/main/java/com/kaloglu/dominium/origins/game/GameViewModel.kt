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

class GameViewModel : ViewModel() {

    private val _gameState = MutableStateFlow(GameState())
    val gameState: StateFlow<GameState> = _gameState.asStateFlow()

    private var gameLoopJob: Job? = null
    private val aiController = AIController()
    private var selectedTileCoords: Pair<Int, Int>? = null

    init {
        startGameLoop()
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
            val newFood = aiUpdatedState.food + aiUpdatedState.foodPerSecond
            val newWood = aiUpdatedState.wood + aiUpdatedState.woodPerSecond
            val newStone = aiUpdatedState.stone + aiUpdatedState.stonePerSecond
            val newGold = aiUpdatedState.gold + aiUpdatedState.goldPerSecond

            val updatedGrid = aiUpdatedState.mapGrid.updateAIUnitsMarch(
                aiTotalUnits = aiUpdatedState.aiArmyCount,
                isAttacking = aiUpdatedState.isUnderAttack
            )

            aiUpdatedState.copy(
                food = newFood,
                wood = newWood,
                stone = newStone,
                gold = newGold,
                mapGrid = updatedGrid
            )
        }
    }

    // Touch RTS Control: Select Tile & Move Units
    fun selectTile(tile: com.kaloglu.dominium.origins.map.MapTile) {
        val currentSelected = selectedTileCoords
        if (currentSelected == null) {
            if (tile.workersCount > 0 || tile.soldiersCount > 0) {
                selectedTileCoords = Pair(tile.x, tile.y)
                _gameState.update { state ->
                    state.copy(
                        mapGrid = state.mapGrid.copyWithTileSelected(tile.x, tile.y)
                    )
                }
            } else {
                _gameState.update { state ->
                    state.copy(
                        mapGrid = state.mapGrid.copyWithTileSelected(tile.x, tile.y)
                    )
                }
            }
        } else {
            if (currentSelected.first == tile.x && currentSelected.second == tile.y) {
                // Deselect
                selectedTileCoords = null
                _gameState.update { state ->
                    state.copy(
                        mapGrid = state.mapGrid.copyWithTileSelected(tile.x, tile.y)
                    )
                }
            } else {
                // Move unit from currentSelected to clicked tile
                moveUnit(currentSelected.first, currentSelected.second, tile.x, tile.y)
                selectedTileCoords = null
            }
        }
    }

    fun moveUnit(fromX: Int, fromY: Int, toX: Int, toY: Int) {
        _gameState.update { state ->
            val updatedGrid = state.mapGrid.copyWithUnitMoved(fromX, fromY, toX, toY)
            state.copy(mapGrid = updatedGrid)
        }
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
            if (state.food >= costFood && state.population < state.maxPopulation) {
                success = true
                val updatedGrid = state.mapGrid.copyWithWorkerAdded(14, 14, 1) // Town Center at (14, 14)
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
                when (type) {
                    ResourceType.FOOD -> state.copy(
                        idleWorkers = state.idleWorkers - 1,
                        farmers = state.farmers + 1
                    )
                    ResourceType.WOOD -> state.copy(
                        idleWorkers = state.idleWorkers - 1,
                        woodcutters = state.woodcutters + 1
                    )
                    ResourceType.STONE -> state.copy(
                        idleWorkers = state.idleWorkers - 1,
                        stoneMiners = state.stoneMiners + 1
                    )
                    ResourceType.GOLD -> state.copy(
                        idleWorkers = state.idleWorkers - 1,
                        goldMiners = state.goldMiners + 1
                    )
                }
            } else state
        }
    }

    fun unassignWorker(type: ResourceType) {
        _gameState.update { state ->
            when (type) {
                ResourceType.FOOD -> if (state.farmers > 0) {
                    state.copy(
                        idleWorkers = state.idleWorkers + 1,
                        farmers = state.farmers - 1
                    )
                } else state
                ResourceType.WOOD -> if (state.woodcutters > 0) {
                    state.copy(
                        idleWorkers = state.idleWorkers + 1,
                        woodcutters = state.woodcutters - 1
                    )
                } else state
                ResourceType.STONE -> if (state.stoneMiners > 0) {
                    state.copy(
                        idleWorkers = state.idleWorkers + 1,
                        stoneMiners = state.stoneMiners - 1
                    )
                } else state
                ResourceType.GOLD -> if (state.goldMiners > 0) {
                    state.copy(
                        idleWorkers = state.idleWorkers + 1,
                        goldMiners = state.goldMiners - 1
                    )
                } else state
            }
        }
    }

    // Unified Building Construction
    fun buildStructure(type: BuildingType): Boolean {
        var success = false
        _gameState.update { state ->
            val (costFood, costWood, costStone) = when (type) {
                BuildingType.TOWN_CENTER -> Triple(0.0, 100.0, 100.0)
                BuildingType.WOODCUTTER_CAMP -> Triple(0.0, 20.0, 10.0)
                BuildingType.MINE -> Triple(0.0, 30.0, 20.0)
                BuildingType.BARRACKS -> Triple(0.0, 50.0, 30.0)
                BuildingType.FARM -> Triple(10.0, 25.0, 10.0)
                BuildingType.HOUSE -> Triple(0.0, 40.0, 20.0)
                BuildingType.BLACKSMITH -> {
                    if (state.currentAgeIndex < 1) return@update state // Requires Bronze Age
                    Triple(20.0, 60.0, 40.0)
                }
            }

            if (state.food >= costFood && state.wood >= costWood && state.stone >= costStone) {
                success = true
                val selectedTile = state.mapGrid.tiles.find { it.isSelected }
                val targetTile = selectedTile ?: state.mapGrid.tiles.find { it.building == null && it.terrain == com.kaloglu.dominium.origins.map.TerrainType.GRASS }

                val updatedGrid = if (targetTile != null) {
                    state.mapGrid.copyWithBuilding(targetTile.x, targetTile.y, type)
                } else {
                    state.mapGrid
                }

                when (type) {
                    BuildingType.TOWN_CENTER -> state.copy(
                        food = state.food - costFood,
                        wood = state.wood - costWood,
                        stone = state.stone - costStone,
                        townCenters = state.townCenters + 1,
                        maxPopulation = state.maxPopulation + 10,
                        mapGrid = updatedGrid
                    )
                    BuildingType.WOODCUTTER_CAMP -> state.copy(
                        food = state.food - costFood,
                        wood = state.wood - costWood,
                        stone = state.stone - costStone,
                        woodcutterCamps = state.woodcutterCamps + 1,
                        mapGrid = updatedGrid
                    )
                    BuildingType.MINE -> state.copy(
                        food = state.food - costFood,
                        wood = state.wood - costWood,
                        stone = state.stone - costStone,
                        mines = state.mines + 1,
                        mapGrid = updatedGrid
                    )
                    BuildingType.BARRACKS -> state.copy(
                        food = state.food - costFood,
                        wood = state.wood - costWood,
                        stone = state.stone - costStone,
                        barracks = state.barracks + 1,
                        mapGrid = updatedGrid
                    )
                    BuildingType.FARM -> state.copy(
                        food = state.food - costFood,
                        wood = state.wood - costWood,
                        stone = state.stone - costStone,
                        farms = state.farms + 1,
                        mapGrid = updatedGrid
                    )
                    BuildingType.HOUSE -> state.copy(
                        food = state.food - costFood,
                        wood = state.wood - costWood,
                        stone = state.stone - costStone,
                        houses = state.houses + 1,
                        maxPopulation = state.maxPopulation + 5,
                        mapGrid = updatedGrid
                    )
                    BuildingType.BLACKSMITH -> state.copy(
                        food = state.food - costFood,
                        wood = state.wood - costWood,
                        stone = state.stone - costStone,
                        blacksmiths = state.blacksmiths + 1,
                        mapGrid = updatedGrid
                    )
                }
            } else state
        }
        return success
    }

    // Individual build wrappers
    fun buildTownCenter() = buildStructure(BuildingType.TOWN_CENTER)
    fun buildWoodcutterCamp() = buildStructure(BuildingType.WOODCUTTER_CAMP)
    fun buildMine() = buildStructure(BuildingType.MINE)
    fun buildBarracks() = buildStructure(BuildingType.BARRACKS)
    fun buildFarm() = buildStructure(BuildingType.FARM)
    fun buildHouse() = buildStructure(BuildingType.HOUSE)
    fun buildBlacksmith() = buildStructure(BuildingType.BLACKSMITH)

    // Unit training
    fun trainUnit(type: UnitType): Boolean {
        var success = false
        _gameState.update { state ->
            val (costFood, costWood, costStone, requiredBuilding) = when (type) {
                UnitType.CLUBMAN -> Quad(30.0, 10.0, 0.0, state.barracks > 0)
                UnitType.SPEARMAN -> {
                    if (state.currentAgeIndex < 1) return@update state // Requires Bronze Age
                    Quad(40.0, 20.0, 10.0, state.barracks > 0 && state.blacksmiths > 0)
                }
            }

            if (requiredBuilding && state.food >= costFood && state.wood >= costWood && state.stone >= costStone) {
                val barracksTile = state.mapGrid.tiles.find { it.building == BuildingType.BARRACKS && !it.isAI } ?: state.mapGrid.tiles.find { it.building == BuildingType.TOWN_CENTER && !it.isAI }
                val targetX = barracksTile?.x ?: 14
                val targetY = barracksTile?.y ?: 14

                if (state.idleWorkers > 0) {
                    success = true
                    val updatedGrid = state.mapGrid.copyWithSoldierAdded(targetX, targetY, 1)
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
                    val updatedGrid = state.mapGrid.copyWithSoldierAdded(targetX, targetY, 1)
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

private data class Quad<A, B, C, D>(
    val first: A,
    val second: B,
    val third: C,
    val fourth: D
)
