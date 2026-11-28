package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.model.Gender
import com.example.model.LoveEffectEngine
import com.example.model.LoveOutcome
import com.example.model.LoveResult
import com.example.model.LoveStep
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class LoveEffectUiState(
  val step: LoveStep = LoveStep.GENDER,
  val selectedGender: Gender? = null,
  val yourName: String = "",
  val crushName: String = "",
  val loadingProgress: Float = 0f,
  val loadingPhraseIndex: Int = 0,
  val currentResult: LoveResult? = null,
  val recentResults: List<LoveResult> = emptyList(),
  val attemptCount: Int = 0,
) {
  val canContinueGender: Boolean
    get() = selectedGender != null

  val canContinueYourName: Boolean
    get() = yourName.trim().isNotEmpty()

  val canSubmitCrushName: Boolean
    get() = crushName.trim().isNotEmpty()
}

class LoveEffectViewModel(
  private val loadingDurationMs: Long = DEFAULT_LOADING_DURATION_MS,
) : ViewModel() {

  private val _uiState = MutableStateFlow(LoveEffectUiState())
  val uiState: StateFlow<LoveEffectUiState> = _uiState.asStateFlow()

  private var loadingJob: Job? = null
  private var lastOutcome: LoveOutcome? = null

  fun selectGender(gender: Gender) {
    _uiState.update { it.copy(selectedGender = gender) }
  }

  fun continueFromGender() {
    if (_uiState.value.selectedGender == null) return
    _uiState.update { it.copy(step = LoveStep.YOUR_NAME) }
  }

  fun updateYourName(name: String) {
    _uiState.update { it.copy(yourName = name) }
  }

  fun continueFromYourName() {
    val trimmed = _uiState.value.yourName.trim()
    if (trimmed.isEmpty()) return
    _uiState.update { it.copy(yourName = trimmed, step = LoveStep.CRUSH_NAME) }
  }

  fun updateCrushName(name: String) {
    _uiState.update { it.copy(crushName = name) }
  }

  fun submitCrushName() {
    val state = _uiState.value
    val cleanCrush = state.crushName.trim()
    val cleanYou = state.yourName.trim()
    val gender = state.selectedGender ?: return
    if (cleanCrush.isEmpty() || cleanYou.isEmpty()) return

    _uiState.update { it.copy(yourName = cleanYou, crushName = cleanCrush) }
    startLoveCalculation(gender = gender, yourName = cleanYou, crushName = cleanCrush)
  }

  fun tryAgainSameNames() {
    val state = _uiState.value
    val gender = state.selectedGender ?: return
    val cleanYou = state.yourName.trim()
    val cleanCrush = state.crushName.trim()
    if (cleanYou.isEmpty() || cleanCrush.isEmpty()) return

    startLoveCalculation(gender = gender, yourName = cleanYou, crushName = cleanCrush)
  }

  fun checkNewCrush() {
    loadingJob?.cancel()
    _uiState.update {
      it.copy(
        crushName = "",
        step = LoveStep.YOUR_NAME,
      )
    }
  }

  fun startOverFromGender() {
    loadingJob?.cancel()
    _uiState.update {
      it.copy(
        step = LoveStep.GENDER,
        yourName = "",
        crushName = "",
      )
    }
  }

  fun navigateBack() {
    when (_uiState.value.step) {
      LoveStep.GENDER -> Unit
      LoveStep.YOUR_NAME -> _uiState.update { it.copy(step = LoveStep.GENDER) }
      LoveStep.CRUSH_NAME -> _uiState.update { it.copy(step = LoveStep.YOUR_NAME) }
      LoveStep.LOADING -> {
        loadingJob?.cancel()
        _uiState.update { it.copy(step = LoveStep.CRUSH_NAME, loadingProgress = 0f) }
      }
      LoveStep.RESULT -> _uiState.update { it.copy(step = LoveStep.CRUSH_NAME) }
    }
  }

  private fun startLoveCalculation(gender: Gender, yourName: String, crushName: String) {
    loadingJob?.cancel()
    loadingJob =
      viewModelScope.launch {
        _uiState.update {
          it.copy(
            step = LoveStep.LOADING,
            loadingProgress = 0f,
            loadingPhraseIndex = 0,
          )
        }

        val steps = 50
        val stepDelay = (loadingDurationMs / steps).coerceAtLeast(1L)
        for (i in 1..steps) {
          delay(stepDelay)
          val progress = i / steps.toFloat()
          val phraseIndex =
            when {
              progress < 0.34f -> 0
              progress < 0.68f -> 1
              else -> 2
            }
          _uiState.update {
            it.copy(loadingProgress = progress, loadingPhraseIndex = phraseIndex)
          }
        }

        val nextAttempt = _uiState.value.attemptCount + 1
        val result =
          LoveEffectEngine.evaluate(
            gender = gender,
            yourName = yourName,
            crushName = crushName,
            attemptCount = nextAttempt,
            lastOutcome = lastOutcome,
          )
        lastOutcome = result.outcome

        _uiState.update { state ->
          state.copy(
            step = LoveStep.RESULT,
            loadingProgress = 1f,
            currentResult = result,
            attemptCount = nextAttempt,
            recentResults = (listOf(result) + state.recentResults).take(8),
          )
        }
      }
  }

  override fun onCleared() {
    super.onCleared()
    loadingJob?.cancel()
  }

  companion object {
    const val DEFAULT_LOADING_DURATION_MS = 2500L
  }
}
