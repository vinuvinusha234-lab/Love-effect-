package com.example

import com.example.model.Gender
import com.example.model.LoveEffectEngine
import com.example.model.LoveOutcome
import com.example.model.LoveStep
import com.example.ui.LoveEffectViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

  @Test
  fun engineContainsExactSevenOutcomesAndVariesConsecutiveCalls() {
    val expectedLabels =
      setOf(
        "Love marriage",
        "Breakup",
        "Time pass",
        "Best love",
        "Fake love",
        "Friend",
        "Love",
      )
    assertEquals(expectedLabels, LoveOutcome.entries.map { it.displayText }.toSet())

    var previous: LoveOutcome? = null
    repeat(12) { attempt ->
      val result =
        LoveEffectEngine.evaluate(
          gender = Gender.BOY,
          yourName = "Arjun",
          crushName = "Priya",
          attemptCount = attempt + 1,
          lastOutcome = previous,
        )
      assertTrue(result.outcome.displayText in expectedLabels)
      if (previous != null) {
        assertNotEquals(previous, result.outcome)
      }
      previous = result.outcome
    }
  }

  @OptIn(ExperimentalCoroutinesApi::class)
  @Test
  fun viewModelCompletesFullFlowAndVariesOnTryAgain() = runTest {
    val dispatcher = StandardTestDispatcher(testScheduler)
    Dispatchers.setMain(dispatcher)
    try {
      val viewModel = LoveEffectViewModel(loadingDurationMs = 100L)
      assertEquals(LoveStep.GENDER, viewModel.uiState.value.step)

      viewModel.selectGender(Gender.GIRL)
      viewModel.continueFromGender()
      assertEquals(LoveStep.YOUR_NAME, viewModel.uiState.value.step)

      viewModel.updateYourName("Ananya")
      viewModel.continueFromYourName()
      assertEquals(LoveStep.CRUSH_NAME, viewModel.uiState.value.step)

      viewModel.updateCrushName("Karthik")
      viewModel.submitCrushName()
      runCurrent()
      assertEquals(LoveStep.LOADING, viewModel.uiState.value.step)

      advanceUntilIdle()
      assertEquals(LoveStep.RESULT, viewModel.uiState.value.step)
      val firstResult = viewModel.uiState.value.currentResult
      assertNotNull(firstResult)

      viewModel.tryAgainSameNames()
      advanceUntilIdle()
      val secondResult = viewModel.uiState.value.currentResult
      assertNotNull(secondResult)
      assertNotEquals(firstResult!!.outcome, secondResult!!.outcome)
    } finally {
      Dispatchers.resetMain()
    }
  }
}
