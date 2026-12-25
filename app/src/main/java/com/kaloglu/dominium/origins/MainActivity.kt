package com.kaloglu.dominium.origins

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kaloglu.dominium.origins.game.GameViewModel
import com.kaloglu.dominium.origins.ui.screen.MainGameScreen
import com.kaloglu.dominium.origins.ui.theme.DominiumTheOriginsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DominiumTheOriginsTheme {
                val gameViewModel: GameViewModel = viewModel()
                MainGameScreen(viewModel = gameViewModel)
            }
        }
    }
}
