package com.kaloglu.dominium.origins.map

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.kaloglu.dominium.origins.game.BuildingType

@Composable
fun MinimapView(
    mapGrid: MapGrid,
    modifier: Modifier = Modifier,
    cameraOffsetX: Float = 0f,
    cameraOffsetY: Float = 0f,
    cameraCanvasWidth: Float = 0f,
    cameraCanvasHeight: Float = 0f,
    cameraTileSize: Float = 0f,
    cameraScale: Float = 1f,
    onMinimapClick: (Int, Int) -> Unit = { _, _ -> }
) {
    val mapWidth = mapGrid.width
    val mapHeight = mapGrid.height

    Card(
        modifier = modifier
            .size(130.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(16.dp))
                .background(Color(0xFF020617))
                .pointerInput(mapGrid) {
                    detectTapGestures { tapOffset ->
                        val tileW = size.width / mapWidth.toFloat()
                        val tileH = size.height / mapHeight.toFloat()
                        if (tileW > 0f && tileH > 0f) {
                            val tileX = (tapOffset.x / tileW).toInt().coerceIn(0, mapWidth - 1)
                            val tileY = (tapOffset.y / tileH).toInt().coerceIn(0, mapHeight - 1)
                            onMinimapClick(tileX, tileY)
                        }
                    }
                }
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val canvasWidth = size.width
                val canvasHeight = size.height
                val tileW = canvasWidth / mapWidth.toFloat()
                val tileH = canvasHeight / mapHeight.toFloat()

                for (tile in mapGrid.tiles) {
                    val xPos = tile.x * tileW
                    val yPos = tile.y * tileH

                    val color = when {
                        !tile.isExplored -> Color(0xFF020617) // Pitch black (unexplored)
                        !tile.isVisible -> Color(0xFF1E293B) // Fog of war (explored, out of sight)
                        else -> when (tile.terrain) {
                            TerrainType.GRASS -> Color(0xFF4ADE80)
                            TerrainType.FOREST -> Color(0xFF15803D)
                            TerrainType.STONE_MINE -> Color(0xFF64748B)
                            TerrainType.GOLD_MINE -> Color(0xFFFBBF24)
                            TerrainType.FOOD_SOURCE -> Color(0xFF84CC16)
                        }
                    }

                    drawRect(
                        color = color,
                        topLeft = Offset(xPos, yPos),
                        size = Size(tileW + 0.5f, tileH + 0.5f)
                    )

                    // Draw buildings on minimap if explored
                    if (tile.isExplored && tile.building != null) {
                        val bColor = if (tile.isAI) {
                            Color(0xFFEF4444) // Red for AI enemy base
                        } else {
                            when (tile.building) {
                                BuildingType.TOWN_CENTER -> Color(0xFF3B82F6)
                                BuildingType.WOODCUTTER_CAMP -> Color(0xFF9A3412)
                                BuildingType.MINE -> Color(0xFF475569)
                                BuildingType.BARRACKS -> Color(0xFFDC2626)
                                BuildingType.FARM -> Color(0xFF84CC16)
                                BuildingType.HOUSE -> Color(0xFF9333EA)
                                BuildingType.BLACKSMITH -> Color(0xFFEA580C)
                                else -> Color.Transparent
                            }
                        }
                        drawCircle(
                            color = bColor,
                            radius = (tileW * 0.7f).coerceAtLeast(2f),
                            center = Offset(xPos + tileW / 2f, yPos + tileH / 2f)
                        )
                    }
                }

                if (cameraCanvasWidth > 0f && cameraCanvasHeight > 0f && cameraTileSize > 0f) {
                    val renderedTileSize = cameraTileSize * cameraScale
                    val viewportLeftTile = (-cameraOffsetX / renderedTileSize).coerceIn(0f, mapWidth.toFloat())
                    val viewportTopTile = (-cameraOffsetY / renderedTileSize).coerceIn(0f, mapHeight.toFloat())
                    val viewportWidthTile =
                        (cameraCanvasWidth / renderedTileSize).coerceAtMost(mapWidth.toFloat())
                    val viewportHeightTile =
                        (cameraCanvasHeight / renderedTileSize).coerceAtMost(mapHeight.toFloat())

                    drawRect(
                        color = Color(0xFFFACC15),
                        topLeft = Offset(viewportLeftTile * tileW, viewportTopTile * tileH),
                        size = Size(viewportWidthTile * tileW, viewportHeightTile * tileH),
                        style = Stroke(width = 2f)
                    )
                }
            }
        }
    }
}
