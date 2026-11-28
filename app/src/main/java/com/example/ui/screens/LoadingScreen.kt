package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.components.CoupleNamesPill
import kotlin.math.roundToInt

@Composable
fun LoadingScreen(
  yourName: String,
  crushName: String,
  progress: Float,
  phraseIndex: Int,
  onCancelBack: () -> Unit,
  modifier: Modifier = Modifier,
) {
  BackHandler(onBack = onCancelBack)

  val infiniteTransition = rememberInfiniteTransition(label = "heart_pulse")
  val pulseScale by
    infiniteTransition.animateFloat(
      initialValue = 0.92f,
      targetValue = 1.14f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(durationMillis = 650, easing = FastOutSlowInEasing),
          repeatMode = RepeatMode.Reverse,
        ),
      label = "pulse_scale",
    )
  val rippleProgress by
    infiniteTransition.animateFloat(
      initialValue = 0.35f,
      targetValue = 1f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(durationMillis = 1200, easing = FastOutSlowInEasing),
          repeatMode = RepeatMode.Restart,
        ),
      label = "ripple_progress",
    )

  val primaryColor = MaterialTheme.colorScheme.primary
  val secondaryColor = MaterialTheme.colorScheme.secondary

  val loadingPhrase =
    when (phraseIndex) {
      0 -> stringResource(R.string.loading_phrase_1)
      1 -> stringResource(R.string.loading_phrase_2)
      else -> stringResource(R.string.loading_phrase_3)
    }

  Column(
    modifier = modifier.fillMaxSize().padding(horizontal = 24.dp, vertical = 24.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.Center,
  ) {
    CoupleNamesPill(yourName = yourName, crushName = crushName)

    Spacer(modifier = Modifier.height(40.dp))

    Box(
      modifier = Modifier.size(190.dp).testTag("loading_indicator"),
      contentAlignment = Alignment.Center,
    ) {
      Canvas(modifier = Modifier.fillMaxSize()) {
        val outerRadius = (size.minDimension / 2f) * rippleProgress
        drawCircle(
          color = primaryColor.copy(alpha = (1f - rippleProgress) * 0.45f),
          radius = outerRadius,
          style = Stroke(width = 4.dp.toPx()),
        )
        drawCircle(
          color = secondaryColor.copy(alpha = 0.2f),
          radius = (size.minDimension / 2f) * 0.72f,
          style = Stroke(width = 2.dp.toPx()),
        )
        drawArc(
          color = primaryColor,
          startAngle = -90f,
          sweepAngle = progress * 360f,
          useCenter = false,
          style = Stroke(width = 6.dp.toPx(), cap = StrokeCap.Round),
        )
      }

      Surface(
        shape = CircleShape,
        color = MaterialTheme.colorScheme.primaryContainer,
        shadowElevation = 6.dp,
        modifier = Modifier.size(96.dp).scale(pulseScale),
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(
            imageVector = Icons.Rounded.Favorite,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(48.dp),
          )
        }
      }
    }

    Spacer(modifier = Modifier.height(32.dp))

    Text(
      text = stringResource(R.string.loading_title),
      style = MaterialTheme.typography.headlineLarge,
      color = MaterialTheme.colorScheme.onBackground,
      textAlign = TextAlign.Center,
    )

    Spacer(modifier = Modifier.height(8.dp))

    AnimatedContent(targetState = loadingPhrase, label = "loading_phrase") { phrase ->
      Text(
        text = phrase,
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        textAlign = TextAlign.Center,
      )
    }

    Spacer(modifier = Modifier.height(24.dp))

    LinearProgressIndicator(
      progress = { progress.coerceIn(0f, 1f) },
      modifier = Modifier.fillMaxWidth(0.75f).height(8.dp).clip(CircleShape),
      color = MaterialTheme.colorScheme.primary,
      trackColor = MaterialTheme.colorScheme.surfaceVariant,
      strokeCap = StrokeCap.Round,
    )

    Spacer(modifier = Modifier.height(10.dp))

    Text(
      text = "${(progress * 100).roundToInt()}%",
      style = MaterialTheme.typography.labelLarge,
      fontWeight = FontWeight.Bold,
      color = MaterialTheme.colorScheme.primary,
    )
  }
}
