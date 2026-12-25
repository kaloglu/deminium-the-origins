package com.kaloglu.dominium.origins.map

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
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.kaloglu.dominium.origins.game.BuildingType
import com.kaloglu.dominium.origins.ui.theme.DominiumTheOriginsTheme

@Composable
fun MapView(
    mapGrid: MapGrid,
    onTileClick: (MapTile) -> Unit,
    modifier: Modifier = Modifier
) {
    var scale by remember { mutableStateOf(1f) }
    var offsetX by remember { mutableStateOf(0f) }
    var offsetY by remember { mutableStateOf(0f) }

    val tileSize = 36f // Base tile size in dp/pixels for canvas drawing

    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(380.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(24.dp))
                .background(Color(0xFF1E293B)) // Rich dark RTS tactical map background
                .pointerInput(Unit) {
                    detectTransformGestures { _, pan, zoom, _ ->
                        scale = (scale * zoom).coerceIn(0.6f, 3.5f)
                        offsetX += pan.x
                        offsetY += pan.y
                    }
                }
                .pointerInput(mapGrid) {
                    detectTapGestures { tapOffset ->
                        val totalMapWidth = mapGrid.width * tileSize * scale
                        val totalMapHeight = mapGrid.height * tileSize * scale
                        val minOffsetX = size.width - totalMapWidth
                        val minOffsetY = size.height - totalMapHeight

                        val clampedOffsetX = if (minOffsetX < 0) offsetX.coerceIn(minOffsetX, 0f) else (size.width - totalMapWidth) / 2f
                        val clampedOffsetY = if (minOffsetY < 0) offsetY.coerceIn(minOffsetY, 0f) else (size.height - totalMapHeight) / 2f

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
                val canvasWidth = size.width
                val canvasHeight = size.height

                val totalMapWidth = mapGrid.width * tileSize * scale
                val totalMapHeight = mapGrid.height * tileSize * scale

                val minOffsetX = canvasWidth - totalMapWidth
                val minOffsetY = canvasHeight - totalMapHeight

                val clampedOffsetX = if (minOffsetX < 0) offsetX.coerceIn(minOffsetX, 0f) else (canvasWidth - totalMapWidth) / 2f
                val clampedOffsetY = if (minOffsetY < 0) offsetY.coerceIn(minOffsetY, 0f) else (canvasHeight - totalMapHeight) / 2f

                drawRect(
                    color = Color(0xFF0F172A),
                    size = size
                )

                for (tile in mapGrid.tiles) {
                    val xPos = clampedOffsetX + tile.x * tileSize * scale
                    val yPos = clampedOffsetY + tile.y * tileSize * scale

                    if (xPos + tileSize * scale < 0 || xPos > canvasWidth ||
                        yPos + tileSize * scale < 0 || yPos > canvasHeight
                    ) {
                        continue
                    }

                    if (!tile.isExplored) {
                        // Unexplored: Pitch black
                        drawRect(
                            color = Color(0xFF020617),
                            topLeft = Offset(xPos, yPos),
                            size = Size(tileSize * scale, tileSize * scale)
                        )
                        continue
                    }

                    val tileColor = when (tile.terrain) {
                        TerrainType.GRASS -> Color(0xFF4ADE80)
                        TerrainType.FOREST -> Color(0xFF15803D)
                        TerrainType.STONE_MINE -> Color(0xFF64748B)
                        TerrainType.GOLD_MINE -> Color(0xFFFBBF24)
                    }

                    drawRect(
                        color = tileColor,
                        topLeft = Offset(xPos, yPos),
                        size = Size(tileSize * scale, tileSize * scale)
                    )

                    // Fog of War overlay for explored but out-of-sight tiles
                    if (!tile.isVisible) {
                        drawRect(
                            color = Color(0x990F172A), // Dark fog overlay
                            topLeft = Offset(xPos, yPos),
                            size = Size(tileSize * scale, tileSize * scale)
                        )
                    }

                    drawRect(
                        color = Color(0x22000000),
                        topLeft = Offset(xPos, yPos),
                        size = Size(tileSize * scale, tileSize * scale),
                        style = Stroke(width = 1f)
                    )

                    // Draw features only if visible
                    if (scale > 0.8f && tile.isVisible) {
                        when (tile.terrain) {
                            TerrainType.FOREST -> {
                                drawCircle(
                                    color = Color(0xFF166534),
                                    radius = (tileSize * scale) * 0.3f,
                                    center = Offset(xPos + (tileSize * scale) / 2f, yPos + (tileSize * scale) / 2f)
                                )
                            }
                            TerrainType.STONE_MINE -> {
                                drawRect(
                                    color = Color(0xFF475569),
                                    topLeft = Offset(xPos + (tileSize * scale) * 0.2f, yPos + (tileSize * scale) * 0.2f),
                                    size = Size((tileSize * scale) * 0.6f, (tileSize * scale) * 0.6f)
                                )
                            }
                            TerrainType.GOLD_MINE -> {
                                drawCircle(
                                    color = Color(0xFFD97706),
                                    radius = (tileSize * scale) * 0.28f,
                                    center = Offset(xPos + (tileSize * scale) / 2f, yPos + (tileSize * scale) / 2f)
                                )
                            }
                            TerrainType.GRASS -> {}
                        }
                    }

                    tile.building?.let { building ->
                        val bColor = if (tile.isAI) {
                            Color(0xFFEF4444) // Red for enemy AI base
                        } else {
                            when (building) {
                                BuildingType.TOWN_CENTER -> Color(0xFF3B82F6)
                                BuildingType.WOODCUTTER_CAMP -> Color(0xFF9A3412)
                                BuildingType.MINE -> Color(0xFF475569)
                                BuildingType.BARRACKS -> Color(0xFFDC2626)
                                BuildingType.FARM -> Color(0xFF84CC16)
                                BuildingType.HOUSE -> Color(0xFF9333EA)
                                BuildingType.BLACKSMITH -> Color(0xFFEA580C)
                            }
                        }
                        drawCircle(
                            color = bColor,
                            radius = (tileSize * scale) * 0.35f,
                            center = Offset(xPos + (tileSize * scale) / 2f, yPos + (tileSize * scale) / 2f)
                        )
                    }

                    if (tile.isSelected) {
                        drawRect(
                            color = Color(0xFFFACC15),
                            topLeft = Offset(xPos, yPos),
                            size = Size(tileSize * scale, tileSize * scale),
                            style = Stroke(width = 3f)
                        )
                    }
                }
            }

            // Minimap (Top-Right Floating Overlay)
            MinimapView(
                mapGrid = mapGrid,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(12.dp)
            )

            // Floating Controls for Zoom / Reset (Clash Royale Style Overlay)
            Row(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SmallFloatingActionButton(
                    onClick = {
                        scale = (scale * 1.25f).coerceAtMost(3.5f)
                    },
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                ) {
                    Icon(imageVector = Icons.Rounded.ZoomIn, contentDescription = "Zoom In")
                }
                SmallFloatingActionButton(
                    onClick = {
                        scale = (scale / 1.25f).coerceIn(0.6f, 3.5f)
                    },
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                ) {
                    Icon(imageVector = Icons.Rounded.ZoomOut, contentDescription = "Zoom Out")
                }
                SmallFloatingActionButton(
                    onClick = {
                        scale = 1f
                        offsetX = 0f
                        offsetY = 0f
                    },
                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                ) {
                    Icon(imageVector = Icons.Rounded.Refresh, contentDescription = "Reset View")
                }
            }

            // Legend / Title Overlay
            Surface(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(12.dp),
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                tonalElevation = 4.dp
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Map,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "30x30 Tactical Grid (1v1 AI)",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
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
            onTileClick = {}
        )
    }
}
