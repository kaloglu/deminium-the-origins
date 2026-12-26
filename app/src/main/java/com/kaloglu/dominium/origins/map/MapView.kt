package com.kaloglu.dominium.origins.map

import android.graphics.Paint
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.kaloglu.dominium.origins.game.BuildingType
import com.kaloglu.dominium.origins.game.GameState
import com.kaloglu.dominium.origins.ui.theme.DominiumTheOriginsTheme

@Composable
fun MapView(
    mapGrid: MapGrid,
    gameState: GameState? = null,
    onTileClick: (MapTile) -> Unit,
    modifier: Modifier = Modifier
) {
    var scale by remember { mutableStateOf(1.0f) }
    var offsetX by remember { mutableStateOf(0f) }
    var offsetY by remember { mutableStateOf(0f) }
    var canvasWidth by remember { mutableStateOf(0f) }
    var canvasHeight by remember { mutableStateOf(0f) }
    var hasInitializedCenter by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF0F172A)) // True full-screen tactical dark background
            .pointerInput(Unit) {
                detectTransformGestures { _, pan, zoom, _ ->
                    scale = (scale * zoom).coerceIn(0.5f, 4.0f)
                    offsetX += pan.x
                    offsetY += pan.y
                    if (canvasWidth > 0f && canvasHeight > 0f) {
                        val tileSize = minOf(canvasWidth, canvasHeight) / 5f
                        val mapWidth = mapGrid.width * tileSize * scale
                        val mapHeight = mapGrid.height * tileSize * scale
                        offsetX = if (mapWidth <= canvasWidth) {
                            (canvasWidth - mapWidth) / 2f
                        } else {
                            offsetX.coerceIn(canvasWidth - mapWidth, 0f)
                        }
                        offsetY = if (mapHeight <= canvasHeight) {
                            (canvasHeight - mapHeight) / 2f
                        } else {
                            offsetY.coerceIn(canvasHeight - mapHeight, 0f)
                        }
                    }
                }
            }
            .pointerInput(mapGrid) {
                detectTapGestures { tapOffset ->
                    val tileSize = minOf(canvasWidth, canvasHeight) / 5f
                    val totalMapWidth = mapGrid.width * tileSize * scale
                    val totalMapHeight = mapGrid.height * tileSize * scale

                    val clampedOffsetX = if (totalMapWidth <= canvasWidth) {
                        (canvasWidth - totalMapWidth) / 2f
                    } else {
                        offsetX.coerceIn(canvasWidth - totalMapWidth, 0f)
                    }
                    val clampedOffsetY = if (totalMapHeight <= canvasHeight) {
                        (canvasHeight - totalMapHeight) / 2f
                    } else {
                        offsetY.coerceIn(canvasHeight - totalMapHeight, 0f)
                    }

                    val localX = (tapOffset.x - clampedOffsetX) / (tileSize * scale)
                    val localY = (tapOffset.y - clampedOffsetY) / (tileSize * scale)

                    val tileX = localX.toInt()
                    val tileY = localY.toInt()

                    val clickedTile = mapGrid.getTile(tileX, tileY)
                    val buildingAnchor = mapGrid.getBuildingAnchor(tileX, tileY)
                    val selectedTile = buildingAnchor ?: clickedTile
                    if (selectedTile != null && selectedTile.isExplored) {
                        onTileClick(selectedTile)
                    }
                }
            }
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            canvasWidth = size.width
            canvasHeight = size.height

            val tileSize = minOf(canvasWidth, canvasHeight) / 5f
            val totalMapWidth = mapGrid.width * tileSize * scale
            val totalMapHeight = mapGrid.height * tileSize * scale

            if (!hasInitializedCenter && canvasWidth > 0f && canvasHeight > 0f) {
                val townCenter = mapGrid.tiles.firstOrNull {
                    it.building == BuildingType.TOWN_CENTER
                }
                val townCenterX = (townCenter?.x?.plus(2) ?: 16).toFloat()
                val townCenterY = (townCenter?.y?.plus(2) ?: 16).toFloat()
                offsetX = (canvasWidth / 2f) - (townCenterX * tileSize * scale)
                offsetY = (canvasHeight / 2f) - (townCenterY * tileSize * scale)
                hasInitializedCenter = true
            }

            val clampedOffsetX = if (totalMapWidth <= canvasWidth) {
                (canvasWidth - totalMapWidth) / 2f
            } else {
                offsetX.coerceIn(canvasWidth - totalMapWidth, 0f)
            }
            val clampedOffsetY = if (totalMapHeight <= canvasHeight) {
                (canvasHeight - totalMapHeight) / 2f
            } else {
                offsetY.coerceIn(canvasHeight - totalMapHeight, 0f)
            }

            drawRect(
                color = Color(0xFF090D16),
                size = size
            )

            val textPaint = Paint().apply {
                textSize = tileSize * scale * 0.45f
                textAlign = Paint.Align.CENTER
                isAntiAlias = true
            }

            for (tile in mapGrid.tiles) {
                val xPos = clampedOffsetX + tile.x * tileSize * scale
                val yPos = clampedOffsetY + tile.y * tileSize * scale

                if (xPos + tileSize * scale < 0 || xPos > canvasWidth ||
                    yPos + tileSize * scale < 0 || yPos > canvasHeight
                ) {
                    continue
                }

                if (!tile.isExplored) {
                    // Unexplored: Pitch black Fog of War
                    drawRect(
                        color = Color(0xFF020617),
                        topLeft = Offset(xPos, yPos),
                        size = Size(tileSize * scale, tileSize * scale)
                    )
                    continue
                }

                val tileColor = when (tile.terrain) {
                    TerrainType.GRASS -> Color(0xFF22C55E)
                    TerrainType.FOREST -> Color(0xFF166534)
                    TerrainType.STONE_MINE -> Color(0xFF64748B)
                    TerrainType.GOLD_MINE -> Color(0xFFEAB308)
                    TerrainType.FOOD_SOURCE -> Color(0xFF84CC16)
                }

                drawRect(
                    color = tileColor,
                    topLeft = Offset(xPos, yPos),
                    size = Size(tileSize * scale, tileSize * scale)
                )

                // Fog of War overlay for explored but out-of-sight tiles
                if (!tile.isVisible) {
                    drawRect(
                        color = Color(0xB5020617), // Deep fog overlay
                        topLeft = Offset(xPos, yPos),
                        size = Size(tileSize * scale, tileSize * scale)
                    )
                }

                // Grid cell border
                drawRect(
                    color = Color(0x33000000),
                    topLeft = Offset(xPos, yPos),
                    size = Size(tileSize * scale, tileSize * scale),
                    style = Stroke(width = 1f)
                )

                // Draw features / terrain symbols if visible
                if (scale > 0.7f && tile.isVisible) {
                    val symbol = when (tile.terrain) {
                        TerrainType.FOREST -> "🌲"
                        TerrainType.STONE_MINE -> "🪨"
                        TerrainType.GOLD_MINE -> "🪙"
                        TerrainType.GRASS -> ""
                        TerrainType.FOOD_SOURCE -> "🌾"
                    }
                    if (symbol.isNotEmpty()) {
                        drawContext.canvas.nativeCanvas.drawText(
                            symbol,
                            xPos + (tileSize * scale) / 2f,
                            yPos + (tileSize * scale) * 0.65f,
                            textPaint
                        )
                    }
                }

            }

            for (tile in mapGrid.tiles) {
                if (!tile.isExplored) continue
                val xPos = clampedOffsetX + tile.x * tileSize * scale
                val yPos = clampedOffsetY + tile.y * tileSize * scale
                if (xPos + tileSize * scale < 0 || xPos > canvasWidth ||
                    yPos + tileSize * scale < 0 || yPos > canvasHeight
                ) continue

                tile.building?.let { building ->
                    val footprint = building.footprint
                    val footprintWidth = tileSize * scale * footprint.first
                    val footprintHeight = tileSize * scale * footprint.second
                    val baseColor = if (tile.isAI) Color(0xFFEF4444) else Color(0xFF3B82F6)
                    val buildingSymbol = when (building) {
                        BuildingType.TOWN_CENTER -> "🏰"
                        BuildingType.WOODCUTTER_CAMP -> "🪵"
                        BuildingType.MINE -> "⛏️"
                        BuildingType.BARRACKS -> "⚔️"
                        BuildingType.FARM -> "🌾"
                        BuildingType.HOUSE -> "🏠"
                        BuildingType.BLACKSMITH -> "⚒️"
                        BuildingType.UNIVERSITY -> "🎓"
                    }
                    drawRect(
                        color = baseColor.copy(alpha = if (tile.isUnderConstruction) 0.4f else 0.75f),
                        topLeft = Offset(xPos, yPos),
                        size = Size(footprintWidth, footprintHeight)
                    )
                    drawRect(
                        color = Color(0xFFCBD5E1).copy(alpha = 0.9f),
                        topLeft = Offset(xPos, yPos),
                        size = Size(footprintWidth, footprintHeight),
                        style = Stroke(width = 2f)
                    )
                    drawCircle(
                        color = baseColor.copy(alpha = 0.85f),
                        radius = minOf(footprintWidth, footprintHeight) * 0.45f,
                        center = Offset(xPos + footprintWidth / 2f, yPos + footprintHeight / 2f)
                    )
                    textPaint.textSize = tileSize * scale * 0.45f
                    drawContext.canvas.nativeCanvas.drawText(
                        buildingSymbol,
                        xPos + footprintWidth / 2f,
                        yPos + footprintHeight * 0.68f,
                        textPaint
                    )
                    if (tile.isUnderConstruction) {
                        val progress = gameState?.constructionProjects
                            ?.firstOrNull { it.x == tile.x && it.y == tile.y }
                            ?.progress ?: 0f
                        drawRect(
                            color = Color(0xFF111827),
                            topLeft = Offset(xPos, yPos + footprintHeight - 12f),
                            size = Size(footprintWidth, 8f)
                        )
                        drawRect(
                            color = Color(0xFFFACC15),
                            topLeft = Offset(xPos, yPos + footprintHeight - 12f),
                            size = Size(footprintWidth * progress, 8f)
                        )
                    }
                }

                if (tile.isVisible) {
                    textPaint.textSize = tileSize * scale * 0.35f
                    if (tile.workersCount > 0) {
                        drawContext.canvas.nativeCanvas.drawText(
                            "🧑‍🌾${if (tile.workersCount > 1) tile.workersCount else ""}",
                            xPos + tileSize * scale * 0.25f,
                            yPos + tileSize * scale * 0.35f,
                            textPaint
                        )
                    }
                    if (tile.soldiersCount > 0) {
                        drawContext.canvas.nativeCanvas.drawText(
                            "⚔️${if (tile.soldiersCount > 1) tile.soldiersCount else ""}",
                            xPos + tileSize * scale * 0.75f,
                            yPos + tileSize * scale * 0.35f,
                            textPaint
                        )
                    }
                    if (tile.aiUnitsCount > 0) {
                        drawContext.canvas.nativeCanvas.drawText(
                            "🛡️${if (tile.aiUnitsCount > 1) tile.aiUnitsCount else ""}",
                            xPos + tileSize * scale * 0.5f,
                            yPos + tileSize * scale * 0.35f,
                            textPaint
                        )
                    }
                }

                if (tile.hasBattle) {
                    drawRect(
                        color = Color(0xFFFF0000).copy(alpha = 0.6f),
                        topLeft = Offset(xPos, yPos),
                        size = Size(tileSize * scale, tileSize * scale),
                        style = Stroke(width = 3f)
                    )
                    textPaint.textSize = tileSize * scale * 0.45f
                    drawContext.canvas.nativeCanvas.drawText(
                        "💥⚔️",
                        xPos + tileSize * scale / 2f,
                        yPos + tileSize * scale * 0.35f,
                        textPaint
                    )
                }
                if (tile.isSelected) {
                    drawRect(
                        color = Color(0xFFFACC15),
                        topLeft = Offset(xPos, yPos),
                        size = Size(tileSize * scale, tileSize * scale),
                        style = Stroke(width = 3.5f)
                    )
                }
            }

            val renderedTileSize = tileSize * scale
            mapGrid.activeMovements.forEach { movement ->
                if (movement.stepIndex >= movement.path.lastIndex) return@forEach
                val start = movement.path[movement.stepIndex]
                val end = movement.path[movement.stepIndex + 1]
                val fromX = clampedOffsetX + (start.x + 0.5f) * renderedTileSize
                val fromY = clampedOffsetY + (start.y + 0.5f) * renderedTileSize
                val toX = clampedOffsetX + (end.x + 0.5f) * renderedTileSize
                val toY = clampedOffsetY + (end.y + 0.5f) * renderedTileSize
                val unitX = fromX + (toX - fromX) * movement.progress
                val unitY = fromY + (toY - fromY) * movement.progress
                val symbol = when (movement.kind) {
                    UnitMovementKind.VILLAGER -> "🧑‍🌾"
                    UnitMovementKind.SOLDIER -> "⚔️"
                    UnitMovementKind.CAVALRY -> "🐎"
                    UnitMovementKind.SIEGE -> "🛠️"
                }
                drawCircle(
                    color = if (movement.kind == UnitMovementKind.VILLAGER) {
                        Color(0xFF22C55E).copy(alpha = 0.9f)
                    } else {
                        Color(0xFF3B82F6).copy(alpha = 0.9f)
                    },
                    radius = renderedTileSize * 0.28f,
                    center = Offset(unitX, unitY)
                )
                drawContext.canvas.nativeCanvas.drawText(
                    symbol,
                    unitX,
                    unitY + renderedTileSize * 0.12f,
                    textPaint.apply { textSize = renderedTileSize * 0.42f }
                )
            }
        }

        // Minimap (Top-Right Floating Overlay)
        MinimapView(
            mapGrid = mapGrid,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(top = 16.dp, end = 16.dp),
            cameraOffsetX = offsetX,
            cameraOffsetY = offsetY,
            cameraCanvasWidth = canvasWidth,
            cameraCanvasHeight = canvasHeight,
            cameraTileSize = if (canvasWidth > 0f && canvasHeight > 0f) {
                minOf(canvasWidth, canvasHeight) / 5f
            } else 0f,
            cameraScale = scale,
            onMinimapClick = { tileX, tileY ->
                if (canvasWidth > 0f && canvasHeight > 0f) {
                    val tileSize = minOf(canvasWidth, canvasHeight) / 5f
                    val mapWidth = mapGrid.width * tileSize * scale
                    val mapHeight = mapGrid.height * tileSize * scale
                    val targetX = (canvasWidth / 2f) - ((tileX + 0.5f) * tileSize * scale)
                    val targetY = (canvasHeight / 2f) - ((tileY + 0.5f) * tileSize * scale)
                    offsetX = if (mapWidth <= canvasWidth) {
                        (canvasWidth - mapWidth) / 2f
                    } else {
                        targetX.coerceIn(canvasWidth - mapWidth, 0f)
                    }
                    offsetY = if (mapHeight <= canvasHeight) {
                        (canvasHeight - mapHeight) / 2f
                    } else {
                        targetY.coerceIn(canvasHeight - mapHeight, 0f)
                    }
                }
            }
        )

        // Floating Controls for Zoom / Reset / Home
        Row(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(bottom = 110.dp, end = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            SmallFloatingActionButton(
                onClick = {
                    scale = 1.0f
                    if (canvasWidth > 0f && canvasHeight > 0f) {
                        val tileSize = minOf(canvasWidth, canvasHeight) / 5f
                        val townCenter = mapGrid.tiles.firstOrNull {
                            it.building == BuildingType.TOWN_CENTER
                        }
                        val townCenterX = (townCenter?.x?.plus(2) ?: 16).toFloat()
                        val townCenterY = (townCenter?.y?.plus(2) ?: 16).toFloat()
                        offsetX = (canvasWidth / 2f) - (townCenterX * tileSize * scale)
                        offsetY = (canvasHeight / 2f) - (townCenterY * tileSize * scale)
                    } else {
                        offsetX = 0f
                        offsetY = 0f
                    }
                },
                containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.9f),
                contentColor = MaterialTheme.colorScheme.onTertiaryContainer
            ) {
                Icon(imageVector = Icons.Rounded.Home, contentDescription = "Üsse Git")
            }
            SmallFloatingActionButton(
                onClick = { scale = (scale * 1.25f).coerceAtMost(4.0f) },
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.9f),
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
            ) {
                Icon(imageVector = Icons.Rounded.ZoomIn, contentDescription = "Zoom In")
            }
            SmallFloatingActionButton(
                onClick = { scale = (scale / 1.25f).coerceIn(0.5f, 4.0f) },
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.9f),
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
            ) {
                Icon(imageVector = Icons.Rounded.ZoomOut, contentDescription = "Zoom Out")
            }
            SmallFloatingActionButton(
                onClick = {
                    scale = 1.0f
                    if (canvasWidth > 0f && canvasHeight > 0f) {
                        val tileSize = minOf(canvasWidth, canvasHeight) / 5f
                        val townCenter = mapGrid.tiles.firstOrNull {
                            it.building == BuildingType.TOWN_CENTER
                        }
                        val townCenterX = (townCenter?.x?.plus(2) ?: 16).toFloat()
                        val townCenterY = (townCenter?.y?.plus(2) ?: 16).toFloat()
                        offsetX = (canvasWidth / 2f) - (townCenterX * tileSize * scale)
                        offsetY = (canvasHeight / 2f) - (townCenterY * tileSize * scale)
                    } else {
                        offsetX = 0f
                        offsetY = 0f
                    }
                },
                containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.9f),
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer
            ) {
                Icon(imageVector = Icons.Rounded.Refresh, contentDescription = "Reset View")
            }
        }
    }
}

@Preview(showBackground = true, device = Devices.PHONE)
@Composable
fun MapViewPreview() {
    DominiumTheOriginsTheme {
        MapView(
            mapGrid = MapGrid(),
            onTileClick = {},
            modifier = Modifier.size(400.dp, 600.dp)
        )
    }
}
