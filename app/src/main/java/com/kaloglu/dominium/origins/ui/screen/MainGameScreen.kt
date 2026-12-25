package com.kaloglu.dominium.origins.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.kaloglu.dominium.origins.game.GameViewModel
import com.kaloglu.dominium.origins.map.MapView
import com.kaloglu.dominium.origins.ui.components.*
import com.kaloglu.dominium.origins.ui.theme.DominiumTheOriginsTheme

@Composable
fun MainGameScreen(
    viewModel: GameViewModel,
    modifier: Modifier = Modifier
) {
    val gameState by viewModel.gameState.collectAsState()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            ResourceBar(state = gameState)
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Clash-style Battle Status & AI Intelligence Notification Banner
            BattleNotificationBanner(state = gameState)

            // Oyuncu Rehberi ve Hedefler Kartı
            PlayerObjectivesCard(state = gameState)

            // 30x30 Tactical Map View (Clash of Clans / Clash Royale style RTS aesthetic with Pan & Zoom & North AI Base)
            MapView(
                mapGrid = gameState.mapGrid,
                onTileClick = { tile ->
                    viewModel.selectTile(tile)
                }
            )

            // Age-Up Section
            AgeUpSection(
                state = gameState,
                onAgeUp = { viewModel.advanceAge() }
            )

            // Worker & Resource Gathering Panel
            WorkerPanel(
                state = gameState,
                onAssign = { viewModel.assignWorker(it) },
                onUnassign = { viewModel.unassignWorker(it) },
                onGatherFood = { viewModel.gatherFood() },
                onGatherWood = { viewModel.gatherWood() },
                onGatherStone = { viewModel.gatherStone() },
                onGatherGold = { viewModel.gatherGold() },
                onTrainPeasant = { viewModel.trainPeasant() }
            )

            // Building Panel
            BuildingPanel(
                state = gameState,
                onBuildTownCenter = { viewModel.buildTownCenter() },
                onBuildWoodcutterCamp = { viewModel.buildWoodcutterCamp() },
                onBuildMine = { viewModel.buildMine() },
                onBuildBarracks = { viewModel.buildBarracks() },
                onBuildFarm = { viewModel.buildFarm() },
                onBuildHouse = { viewModel.buildHouse() },
                onBuildBlacksmith = { viewModel.buildBlacksmith() }
            )

            // Military Training Panel
            MilitaryPanel(
                state = gameState,
                onTrainClubman = { viewModel.trainClubman() },
                onTrainSpearman = { viewModel.trainSpearman() }
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true, device = Devices.PHONE)
@Composable
fun MainGameScreenPreview() {
    DominiumTheOriginsTheme {
        MainGameScreen(viewModel = GameViewModel())
    }
}
