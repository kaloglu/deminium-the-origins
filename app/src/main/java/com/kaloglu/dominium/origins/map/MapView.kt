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
    var scale by remember { mutableStateOf(1.2f) }
    var offsetX by remember { mutableStateOf(0f) }
    var offsetY by remember { mutableStateOf(0f) }
    var canvasWidth by remember { mutableStateOf(0f) }
    var canvasHeight by remember { mutableStateOf(0f) }
    var hasInitializedCenter by remember { mutableStateOf(false) }

    val tileSize = 42f // Enhanced base tile size for crisp RTS tactical feel

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF0F172A)) // True full-screen tactical dark background
            .pointerInput(Unit) {
                detectTransformGestures { _, pan, zoom, _ ->
                    scale = (scale * zoom).coerceIn(0.5f, 4.0f)
                    offsetX += pan.x
                    offsetY += pan.y
                }
            }
            .pointerInput(mapGrid) {
                detectTapGestures { tapOffset ->
                    val totalMapWidth = mapGrid.width * tileSize * scale
                    val totalMapHeight = mapGrid.height * tileSize * scale

                    val minOffsetX = -totalMapWidth + size.width * 0.2f
                    val maxOffsetX = size.width * 0.8f
                    val minOffsetY = -totalMapHeight + size.height * 0.2f
                    val maxOffsetY = size.height * 0.8f

                    val clampedOffsetX = offsetX.coerceIn(minOffsetX, maxOffsetX)
                    val clampedOffsetY = offsetY.coerceIn(minOffsetY, maxOffsetY)

                    val localX = (tapOffset.x - clampedOffsetX) / (tileSize * scale)
                    val localY = (tapOffset.y - clampedOffsetY) / (tileSize * scale)

                    val tileX = localX.toInt()
                    val tileY = localY.toInt()

                    val clickedTile = mapGrid.getTile(tileX, tileY)
                    if (clickedTile != null && clickedTile.isExplored) {
                        onTileClick(clickedTile)
                    }
                }
            }
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            canvasWidth = size.width
            canvasHeight = size.height

            val totalMapWidth = mapGrid.width * tileSize * scale
            val totalMapHeight = mapGrid.height * tileSize * scale

            if (!hasInitializedCenter && canvasWidth > 0f && canvasHeight > 0f) {
                offsetX = (canvasWidth / 2f) - (14.5f * tileSize * scale)
                offsetY = (canvasHeight / 2f) - (14.5f * tileSize * scale)
                hasInitializedCenter = true
            }

            val minOffsetX = -totalMapWidth + canvasWidth * 0.2f
            val maxOffsetX = canvasWidth * 0.8f
            val minOffsetY = -totalMapHeight + canvasHeight * 0.2f
            val maxOffsetY = canvasHeight * 0.8f

            val clampedOffsetX = offsetX.coerceIn(minOffsetX, maxOffsetX)
            val clampedOffsetY = offsetY.coerceIn(minOffsetY, maxOffsetY)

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

                // Draw Buildings with distinct icons and color codes
                tile.building?.let { building ->
                    if (tile.isVisible || tile.isExplored) {
                        val buildingSymbol = when (building) {
                            BuildingType.TOWN_CENTER -> "🏰"
                            BuildingType.WOODCUTTER_CAMP -> "🪵"
                            BuildingType.MINE -> "⛏️"
                            BuildingType.BARRACKS -> "⚔️"
                            BuildingType.FARM -> "🌾"
                            BuildingType.HOUSE -> "🏠"
                            BuildingType.BLACKSMITH -> "⚒️"
                        }
                        val baseColor = if (tile.isAI) Color(0xFFEF4444) else Color(0xFF3B82F6)

                        drawCircle(
                            color = baseColor.copy(alpha = 0.85f),
                            radius = (tileSize * scale) * 0.4f,
                            center = Offset(xPos + (tileSize * scale) / 2f, yPos + (tileSize * scale) / 2f)
                        )

                        drawContext.canvas.nativeCanvas.drawText(
                            buildingSymbol,
                            xPos + (tileSize * scale) / 2f,
                            yPos + (tileSize * scale) * 0.68f,
                            textPaint
                        )
                    }
                }

                // Draw Units (Workers 🧑‍🌾, Player Soldiers ⚔️, AI Attackers 🛡️) at their exact coordinates (x, y)
                if (tile.isVisible) {
                    if (tile.workersCount > 0) {
                        drawContext.canvas.nativeCanvas.drawText(
                            "🧑‍🌾${if (tile.workersCount > 1) tile.workersCount else ""}",
                            xPos + (tileSize * scale) * 0.25f,
                            yPos + (tileSize * scale) * 0.35f,
                            textPaint.apply { textSize = tileSize * scale * 0.35f }
                        )
                    }
                    if (tile.soldiersCount > 0) {
                        drawContext.canvas.nativeCanvas.drawText(
                            "⚔️${if (tile.soldiersCount > 1) tile.soldiersCount else ""}",
                            xPos + (tileSize * scale) * 0.75f,
                            yPos + (tileSize * scale) * 0.35f,
                            textPaint.apply { textSize = tileSize * scale * 0.35f }
                        )
                    }
                    if (tile.aiUnitsCount > 0) {
                        drawContext.canvas.nativeCanvas.drawText(
                            "🛡️${if (tile.aiUnitsCount > 1) tile.aiUnitsCount else ""}",
                            xPos + (tileSize * scale) * 0.5f,
                            yPos + (tileSize * scale) * 0.35f,
                            textPaint.apply { textSize = tileSize * scale * 0.35f }
                        )
                    }
                }

                // Combat / Battle Clash effect on specific conflict tiles only (tile.hasBattle)
                if (tile.hasBattle) {
                    drawRect(
                        color = Color(0xFFFF0000).copy(alpha = 0.6f),
                        topLeft = Offset(xPos, yPos),
                        size = Size(tileSize * scale, tileSize * scale),
                        style = Stroke(width = 3f)
                    )
                    drawContext.canvas.nativeCanvas.drawText(
                        "💥⚔️",
                        xPos + (tileSize * scale) / 2f,
                        yPos + (tileSize * scale) * 0.35f,
                        textPaint.apply { textSize = tileSize * scale * 0.45f }
                    )
                }

                // Tile Selection Highlight
                if (tile.isSelected) {
                    drawRect(
                        color = Color(0xFFFACC15),
                        topLeft = Offset(xPos, yPos),
                        size = Size(tileSize * scale, tileSize * scale),
                        style = Stroke(width = 3.5f)
                    )
                }
            }
        }

        // Minimap (Top-Right Floating Overlay)
        MinimapView(
            mapGrid = mapGrid,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(top = 16.dp, end = 16.dp),
            onMinimapClick = { tileX, tileY ->
                if (canvasWidth > 0f && canvasHeight > 0f) {
                    offsetX = (canvasWidth / 2f) - ((tileX + 0.5f) * tileSize * scale)
                    offsetY = (canvasHeight / 2f) - ((tileY + 0.5f) * tileSize * scale)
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
                    scale = 1.2f
                    if (canvasWidth > 0f && canvasHeight > 0f) {
                        offsetX = (canvasWidth / 2f) - (14.5f * tileSize * scale)
                        offsetY = (canvasHeight / 2f) - (14.5f * tileSize * scale)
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
                    scale = 1.2f
                    if (canvasWidth > 0f && canvasHeight > 0f) {
                        offsetX = (canvasWidth / 2f) - (14.5f * tileSize * scale)
                        offsetY = (canvasHeight / 2f) - (14.5f * tileSize * scale)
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
