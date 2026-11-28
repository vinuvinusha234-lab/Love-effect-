package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.LoveStep
import com.example.ui.LoveEffectViewModel
import com.example.ui.components.AmbientLoveBackground
import com.example.ui.screens.CrushNameScreen
import com.example.ui.screens.GenderScreen
import com.example.ui.screens.LoadingScreen
import com.example.ui.screens.ResultScreen
import com.example.ui.screens.YourNameScreen
import com.example.ui.theme.LoveEffectTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      LoveEffectTheme {
        LoveEffectApp()
      }
    }
  }
}

@Composable
fun LoveEffectApp(
  viewModel: LoveEffectViewModel = viewModel(),
) {
  val uiState by viewModel.uiState.collectAsStateWithLifecycle()

  AmbientLoveBackground {
    Scaffold(
      containerColor = Color.Transparent,
      contentWindowInsets = WindowInsets.safeDrawing,
    ) { innerPadding ->
      Box(
        modifier = Modifier.fillMaxSize().padding(innerPadding),
        contentAlignment = Alignment.TopCenter,
      ) {
        Box(
          modifier = Modifier.fillMaxSize().widthIn(max = 560.dp),
        ) {
          AnimatedContent(
            targetState = uiState.step,
            transitionSpec = {
              if (targetState.ordinal >= initialState.ordinal) {
                (slideInHorizontally { it / 4 } + fadeIn()) togetherWith
                  (slideOutHorizontally { -it / 4 } + fadeOut())
              } else {
                (slideInHorizontally { -it / 4 } + fadeIn()) togetherWith
                  (slideOutHorizontally { it / 4 } + fadeOut())
              }
            },
            label = "love_effect_step_transition",
          ) { step ->
            when (step) {
              LoveStep.GENDER -> {
                GenderScreen(
                  selectedGender = uiState.selectedGender,
                  onSelectGender = viewModel::selectGender,
                  onContinue = viewModel::continueFromGender,
                )
              }
              LoveStep.YOUR_NAME -> {
                YourNameScreen(
                  selectedGender = uiState.selectedGender,
                  yourName = uiState.yourName,
                  onYourNameChange = viewModel::updateYourName,
                  onContinue = viewModel::continueFromYourName,
                  onBack = viewModel::navigateBack,
                )
              }
              LoveStep.CRUSH_NAME -> {
                CrushNameScreen(
                  selectedGender = uiState.selectedGender,
                  yourName = uiState.yourName,
                  crushName = uiState.crushName,
                  onCrushNameChange = viewModel::updateCrushName,
                  onSubmit = viewModel::submitCrushName,
                  onBack = viewModel::navigateBack,
                )
              }
              LoveStep.LOADING -> {
                LoadingScreen(
                  yourName = uiState.yourName,
                  crushName = uiState.crushName,
                  progress = uiState.loadingProgress,
                  phraseIndex = uiState.loadingPhraseIndex,
                  onCancelBack = viewModel::navigateBack,
                )
              }
              LoveStep.RESULT -> {
                val result = uiState.currentResult
                if (result != null) {
                  ResultScreen(
                    result = result,
                    recentResults = uiState.recentResults,
                    onTryAgain = viewModel::tryAgainSameNames,
                    onNewNames = viewModel::checkNewCrush,
                    onStartOver = viewModel::startOverFromGender,
                    onBack = viewModel::navigateBack,
                  )
                }
              }
            }
          }
        }
      }
    }
  }
}
