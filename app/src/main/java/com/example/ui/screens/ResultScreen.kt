package com.example.ui.screens

import android.content.Intent
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Celebration
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Group
import androidx.compose.material.icons.rounded.HeartBroken
import androidx.compose.material.icons.rounded.HourglassBottom
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.LoveOutcome
import com.example.model.LoveResult
import com.example.model.OutcomeMood
import com.example.ui.components.CoupleNamesPill
import com.example.ui.theme.CautionAmber
import com.example.ui.theme.DramaticPlum
import com.example.ui.theme.GoldSpark
import com.example.ui.theme.RosePrimary

@Composable
fun ResultScreen(
  result: LoveResult,
  recentResults: List<LoveResult>,
  onTryAgain: () -> Unit,
  onNewNames: () -> Unit,
  onStartOver: () -> Unit,
  onBack: () -> Unit,
  modifier: Modifier = Modifier,
) {
  BackHandler(onBack = onBack)

  var revealed by remember(result) { mutableStateOf(false) }
  LaunchedEffect(result) { revealed = true }

  val moodColors =
    when (result.outcome.mood) {
      OutcomeMood.DEEP_ROMANCE -> listOf(RosePrimary, Color(0xFFD9385E), GoldSpark)
      OutcomeMood.WARM_PLAYFUL -> listOf(Color(0xFF2B6CB0), CautionAmber)
      OutcomeMood.DRAMATIC_TWIST -> listOf(DramaticPlum, Color(0xFF422138))
    }

  val outcomeIcon: ImageVector =
    when (result.outcome) {
      LoveOutcome.LOVE_MARRIAGE -> Icons.Rounded.Celebration
      LoveOutcome.BEST_LOVE -> Icons.Rounded.AutoAwesome
      LoveOutcome.LOVE -> Icons.Rounded.Favorite
      LoveOutcome.FRIEND -> Icons.Rounded.Group
      LoveOutcome.TIME_PASS -> Icons.Rounded.HourglassBottom
      LoveOutcome.FAKE_LOVE -> Icons.Rounded.WarningAmber
      LoveOutcome.BREAKUP -> Icons.Rounded.HeartBroken
    }

  Column(
    modifier =
      modifier
        .fillMaxSize()
        .verticalScroll(rememberScrollState())
        .padding(horizontal = 20.dp, vertical = 16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    Spacer(modifier = Modifier.height(8.dp))

    Surface(
      shape = RoundedCornerShape(50),
      color = MaterialTheme.colorScheme.secondaryContainer,
    ) {
      Text(
        text = result.gender.displayLabel,
        style = MaterialTheme.typography.labelMedium,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onSecondaryContainer,
        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
      )
    }

    Spacer(modifier = Modifier.height(12.dp))

    CoupleNamesPill(
      yourName = result.yourName,
      crushName = result.crushName,
    )

    Spacer(modifier = Modifier.height(22.dp))

    AnimatedVisibility(
      visible = revealed,
      enter =
        fadeIn(animationSpec = spring()) +
          scaleIn(initialScale = 0.88f, animationSpec = spring()),
    ) {
      Card(
        shape = MaterialTheme.shapes.extraLarge,
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Box(
          modifier =
            Modifier.fillMaxWidth()
              .background(Brush.linearGradient(colors = moodColors))
              .padding(horizontal = 24.dp, vertical = 32.dp),
          contentAlignment = Alignment.Center,
        ) {
          Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth(),
          ) {
            Text(
              text = stringResource(R.string.result_header_label),
              style = MaterialTheme.typography.labelMedium,
              color = Color.White.copy(alpha = 0.85f),
              fontWeight = FontWeight.Bold,
            )

            Spacer(modifier = Modifier.height(18.dp))

            Surface(
              shape = CircleShape,
              color = Color.White.copy(alpha = 0.2f),
              modifier = Modifier.size(76.dp),
            ) {
              Box(contentAlignment = Alignment.Center) {
                Icon(
                  imageVector = outcomeIcon,
                  contentDescription = null,
                  tint = Color.White,
                  modifier = Modifier.size(40.dp),
                )
              }
            }

            Spacer(modifier = Modifier.height(18.dp))

            Text(
              text = result.outcome.displayText,
              style = MaterialTheme.typography.displayLarge,
              color = Color.White,
              textAlign = TextAlign.Center,
              modifier = Modifier.testTag("result_outcome_text"),
            )

            Spacer(modifier = Modifier.height(12.dp))

            Surface(
              shape = RoundedCornerShape(50),
              color = Color.White.copy(alpha = 0.22f),
            ) {
              Text(
                text = stringResource(R.string.result_compatibility_label, result.sparkPercent),
                style = MaterialTheme.typography.labelLarge,
                color = Color.White,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 7.dp),
              )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
              text = result.outcome.subtitle,
              style = MaterialTheme.typography.bodyLarge,
              color = Color.White.copy(alpha = 0.92f),
              textAlign = TextAlign.Center,
            )
          }
        }
      }
    }

    Spacer(modifier = Modifier.height(24.dp))

    Button(
      onClick = onTryAgain,
      shape = RoundedCornerShape(50),
      colors =
        ButtonDefaults.buttonColors(
          containerColor = MaterialTheme.colorScheme.primary,
          contentColor = MaterialTheme.colorScheme.onPrimary,
        ),
      modifier =
        Modifier.fillMaxWidth()
          .height(56.dp)
          .minimumInteractiveComponentSize()
          .testTag("try_again_button"),
    ) {
      Icon(imageVector = Icons.Rounded.Refresh, contentDescription = null)
      Spacer(modifier = Modifier.width(8.dp))
      Text(
        text = stringResource(R.string.try_again_button),
        style = MaterialTheme.typography.titleMedium,
      )
    }

    Spacer(modifier = Modifier.height(12.dp))

    val context = LocalContext.current
    val shareText =
      stringResource(
        R.string.share_result_message,
        result.yourName,
        result.crushName,
        result.outcome.displayText,
        result.sparkPercent,
      )
    val shareTitle = stringResource(R.string.share_chooser_title)

    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      OutlinedButton(
        onClick = onNewNames,
        shape = RoundedCornerShape(50),
        modifier =
          Modifier.weight(1f)
            .height(54.dp)
            .minimumInteractiveComponentSize()
            .testTag("new_names_button"),
      ) {
        Icon(imageVector = Icons.Rounded.Edit, contentDescription = null)
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = stringResource(R.string.new_crush_button),
          style = MaterialTheme.typography.titleMedium,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
      }

      OutlinedButton(
        onClick = {
          val sendIntent =
            Intent(Intent.ACTION_SEND).apply {
              type = "text/plain"
              putExtra(Intent.EXTRA_TEXT, shareText)
            }
          context.startActivity(Intent.createChooser(sendIntent, shareTitle))
        },
        shape = RoundedCornerShape(50),
        modifier =
          Modifier.weight(1f)
            .height(54.dp)
            .minimumInteractiveComponentSize()
            .testTag("share_result_button"),
      ) {
        Icon(imageVector = Icons.Rounded.Share, contentDescription = null)
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = stringResource(R.string.share_result_button),
          style = MaterialTheme.typography.titleMedium,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
      }
    }

    Spacer(modifier = Modifier.height(4.dp))

    TextButton(
      onClick = onStartOver,
      modifier = Modifier.minimumInteractiveComponentSize().testTag("start_over_button"),
    ) {
      Text(
        text = stringResource(R.string.start_over_button),
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }

    if (recentResults.size > 1) {
      Spacer(modifier = Modifier.height(16.dp))
      RecentReadingsSection(recentResults = recentResults.drop(1))
    }

    Spacer(modifier = Modifier.height(12.dp))
  }
}

@Composable
private fun RecentReadingsSection(
  recentResults: List<LoveResult>,
  modifier: Modifier = Modifier,
) {
  Column(modifier = modifier.fillMaxWidth()) {
    Text(
      text = stringResource(R.string.recent_vibes_title),
      style = MaterialTheme.typography.titleMedium,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
      modifier = Modifier.padding(bottom = 10.dp),
    )

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
      recentResults.forEach { item ->
        Surface(
          shape = MaterialTheme.shapes.medium,
          color = MaterialTheme.colorScheme.surface,
          tonalElevation = 1.dp,
          modifier = Modifier.fillMaxWidth().clip(MaterialTheme.shapes.medium),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Text(
              text = "${item.yourName} ♥ ${item.crushName}",
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurface,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
              modifier = Modifier.weight(1f).padding(end = 12.dp),
            )
            Surface(
              shape = RoundedCornerShape(50),
              color = MaterialTheme.colorScheme.primaryContainer,
            ) {
              Text(
                text = item.outcome.displayText,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
              )
            }
          }
        }
      }
    }
  }
}
