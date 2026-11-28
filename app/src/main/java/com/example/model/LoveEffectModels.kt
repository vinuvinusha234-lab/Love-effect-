package com.example.model

import kotlin.math.abs
import kotlin.random.Random

enum class Gender(val displayLabel: String) {
  BOY("Boy"),
  GIRL("Girl"),
}

enum class OutcomeMood {
  DEEP_ROMANCE,
  WARM_PLAYFUL,
  DRAMATIC_TWIST,
}

enum class LoveOutcome(
  val displayText: String,
  val subtitle: String,
  val sparkRange: IntRange,
  val mood: OutcomeMood,
) {
  LOVE_MARRIAGE(
    displayText = "Love marriage",
    subtitle = "Forever energy! Your names are written in wedding bells.",
    sparkRange = 92..99,
    mood = OutcomeMood.DEEP_ROMANCE,
  ),
  BEST_LOVE(
    displayText = "Best love",
    subtitle = "Rare, effortless chemistry with unforgettable warmth.",
    sparkRange = 85..95,
    mood = OutcomeMood.DEEP_ROMANCE,
  ),
  LOVE(
    displayText = "Love",
    subtitle = "True affection is blooming — follow that heartbeat.",
    sparkRange = 76..89,
    mood = OutcomeMood.DEEP_ROMANCE,
  ),
  FRIEND(
    displayText = "Friend",
    subtitle = "Sweet comfort and loyal laughs — a bond worth keeping.",
    sparkRange = 60..75,
    mood = OutcomeMood.WARM_PLAYFUL,
  ),
  TIME_PASS(
    displayText = "Time pass",
    subtitle = "Lighthearted sparks and fun moments, no pressure yet.",
    sparkRange = 45..64,
    mood = OutcomeMood.WARM_PLAYFUL,
  ),
  FAKE_LOVE(
    displayText = "Fake love",
    subtitle = "Watch closely — mixed signals are hiding behind sweet words.",
    sparkRange = 22..44,
    mood = OutcomeMood.DRAMATIC_TWIST,
  ),
  BREAKUP(
    displayText = "Breakup",
    subtitle = "Stormy vibes ahead — protect your heart and stay sharp.",
    sparkRange = 12..35,
    mood = OutcomeMood.DRAMATIC_TWIST,
  ),
}

enum class LoveStep {
  GENDER,
  YOUR_NAME,
  CRUSH_NAME,
  LOADING,
  RESULT,
}

data class LoveResult(
  val gender: Gender,
  val yourName: String,
  val crushName: String,
  val outcome: LoveOutcome,
  val sparkPercent: Int,
  val attemptNumber: Int,
)

object LoveEffectEngine {
  /**
   * Computes one of the 7 LoveEffect outcomes influenced by the entered names and gender, while
   * varying across attempts so consecutive checks never get stuck on the same outcome.
   */
  fun evaluate(
    gender: Gender,
    yourName: String,
    crushName: String,
    attemptCount: Int,
    lastOutcome: LoveOutcome?,
    random: Random = Random.Default,
  ): LoveResult {
    val cleanYourName = yourName.trim()
    val cleanCrushName = crushName.trim()
    val normalizedKey =
      "${gender.name}:${cleanYourName.lowercase()}|${cleanCrushName.lowercase()}"

    val nameHash = abs(normalizedKey.fold(17) { acc, ch -> acc * 31 + ch.code })
    val allOutcomes = LoveOutcome.entries
    val candidates =
      if (lastOutcome != null) {
        allOutcomes.filter { it != lastOutcome }
      } else {
        allOutcomes
      }

    // Blend deterministic name resonance with a dynamic variation offset per attempt
    val variationOffset = attemptCount * 3 + random.nextInt(candidates.size)
    val selectedIndex = abs(nameHash + variationOffset) % candidates.size
    val chosenOutcome = candidates[selectedIndex]

    val range = chosenOutcome.sparkRange
    val sparkPercent =
      range.first + (abs(nameHash + attemptCount + random.nextInt(100)) % (range.last - range.first + 1))

    return LoveResult(
      gender = gender,
      yourName = cleanYourName,
      crushName = cleanCrushName,
      outcome = chosenOutcome,
      sparkPercent = sparkPercent,
      attemptNumber = attemptCount,
    )
  }
}
