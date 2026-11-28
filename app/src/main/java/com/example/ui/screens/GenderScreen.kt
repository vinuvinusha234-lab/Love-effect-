package com.example.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.Gender
import com.example.ui.components.StepHeaderBar
import com.example.ui.theme.BoyAccent
import com.example.ui.theme.GirlAccent

@Composable
fun GenderScreen(
  selectedGender: Gender?,
  onSelectGender: (Gender) -> Unit,
  onContinue: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Column(
    modifier =
      modifier
        .fillMaxSize()
        .verticalScroll(rememberScrollState())
        .padding(horizontal = 20.dp, vertical = 12.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    StepHeaderBar(
      currentStep = 1,
      totalSteps = 3,
      selectedGender = selectedGender,
      onBackClick = null,
    )

    Spacer(modifier = Modifier.height(8.dp))

    // Hero Romantic Banner Card
    Box(
      modifier =
        Modifier.fillMaxWidth()
          .height(176.dp)
          .clip(MaterialTheme.shapes.large),
    ) {
      Image(
        painter = painterResource(id = R.drawable.img_love_banner),
        contentDescription = stringResource(R.string.cd_hero_banner),
        contentScale = ContentScale.Crop,
        modifier = Modifier.fillMaxSize(),
      )
      Box(
        modifier =
          Modifier.fillMaxSize()
            .background(
              Brush.verticalGradient(
                colors =
                  listOf(
                    Color.Black.copy(alpha = 0.08f),
                    Color.Black.copy(alpha = 0.56f),
                  ),
              ),
            ),
      )
      Column(
        modifier = Modifier.align(Alignment.BottomStart).padding(20.dp),
      ) {
        Surface(
          shape = RoundedCornerShape(50),
          color = MaterialTheme.colorScheme.primary.copy(alpha = 0.92f),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp),
          ) {
            Icon(
              imageVector = Icons.Rounded.Favorite,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.onPrimary,
              modifier = Modifier.size(13.dp),
            )
            Text(
              text = stringResource(R.string.app_name),
              style = MaterialTheme.typography.labelMedium,
              color = MaterialTheme.colorScheme.onPrimary,
              fontWeight = FontWeight.Bold,
            )
          }
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
          text = stringResource(R.string.gender_prompt_title),
          style = MaterialTheme.typography.headlineLarge,
          color = Color.White,
        )
      }
    }

    Spacer(modifier = Modifier.height(16.dp))

    Text(
      text = stringResource(R.string.gender_prompt_subtitle),
      style = MaterialTheme.typography.bodyLarge,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
      textAlign = TextAlign.Center,
      modifier = Modifier.padding(horizontal = 8.dp),
    )

    Spacer(modifier = Modifier.height(24.dp))

    BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
      val useColumn = maxWidth < 310.dp
      if (useColumn) {
        Column(
          modifier = Modifier.fillMaxWidth(),
          verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
          GenderOptionCard(
            gender = Gender.BOY,
            imageRes = R.drawable.img_boy_crest,
            imageContentDescription = stringResource(R.string.cd_boy_avatar),
            accentColor = BoyAccent,
            isSelected = selectedGender == Gender.BOY,
            onClick = { onSelectGender(Gender.BOY) },
            modifier = Modifier.fillMaxWidth().testTag("gender_boy_card"),
          )
          GenderOptionCard(
            gender = Gender.GIRL,
            imageRes = R.drawable.img_girl_crest,
            imageContentDescription = stringResource(R.string.cd_girl_avatar),
            accentColor = GirlAccent,
            isSelected = selectedGender == Gender.GIRL,
            onClick = { onSelectGender(Gender.GIRL) },
            modifier = Modifier.fillMaxWidth().testTag("gender_girl_card"),
          )
        }
      } else {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
          GenderOptionCard(
            gender = Gender.BOY,
            imageRes = R.drawable.img_boy_crest,
            imageContentDescription = stringResource(R.string.cd_boy_avatar),
            accentColor = BoyAccent,
            isSelected = selectedGender == Gender.BOY,
            onClick = { onSelectGender(Gender.BOY) },
            modifier = Modifier.weight(1f).testTag("gender_boy_card"),
          )
          GenderOptionCard(
            gender = Gender.GIRL,
            imageRes = R.drawable.img_girl_crest,
            imageContentDescription = stringResource(R.string.cd_girl_avatar),
            accentColor = GirlAccent,
            isSelected = selectedGender == Gender.GIRL,
            onClick = { onSelectGender(Gender.GIRL) },
            modifier = Modifier.weight(1f).testTag("gender_girl_card"),
          )
        }
      }
    }

    Spacer(modifier = Modifier.weight(1f, fill = true))
    Spacer(modifier = Modifier.height(24.dp))

    if (selectedGender == null) {
      Text(
        text = stringResource(R.string.gender_helper_hint),
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(bottom = 10.dp),
      )
    }

    Button(
      onClick = onContinue,
      enabled = selectedGender != null,
      shape = RoundedCornerShape(50),
      colors =
        ButtonDefaults.buttonColors(
          containerColor = MaterialTheme.colorScheme.primary,
          contentColor = MaterialTheme.colorScheme.onPrimary,
        ),
      modifier =
        Modifier.fillMaxWidth()
          .height(58.dp)
          .minimumInteractiveComponentSize()
          .testTag("gender_continue_button"),
    ) {
      Text(
        text = stringResource(R.string.continue_button),
        style = MaterialTheme.typography.titleMedium,
      )
      Spacer(modifier = Modifier.size(8.dp))
      Icon(
        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
        contentDescription = null,
      )
    }

    Spacer(modifier = Modifier.height(12.dp))
  }
}

@Composable
private fun GenderOptionCard(
  gender: Gender,
  imageRes: Int,
  imageContentDescription: String,
  accentColor: Color,
  isSelected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val scale by
    animateFloatAsState(
      targetValue = if (isSelected) 1.02f else 1f,
      animationSpec = spring(),
      label = "gender_scale",
    )
  val borderColor by
    animateColorAsState(
      targetValue = if (isSelected) accentColor else MaterialTheme.colorScheme.outlineVariant,
      label = "gender_border",
    )
  val containerColor by
    animateColorAsState(
      targetValue =
        if (isSelected) {
          accentColor.copy(alpha = 0.12f)
        } else {
          MaterialTheme.colorScheme.surface
        },
      label = "gender_container",
    )

  Card(
    onClick = onClick,
    shape = MaterialTheme.shapes.large,
    border = BorderStroke(width = if (isSelected) 2.5.dp else 1.dp, color = borderColor),
    colors = CardDefaults.cardColors(containerColor = containerColor),
    elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 6.dp else 2.dp),
    modifier = modifier.scale(scale).minimumInteractiveComponentSize(),
  ) {
    Box(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
      if (isSelected) {
        Icon(
          imageVector = Icons.Rounded.CheckCircle,
          contentDescription = null,
          tint = accentColor,
          modifier = Modifier.align(Alignment.TopEnd).size(24.dp),
        )
      }

      Column(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
      ) {
        Box(
          modifier =
            Modifier.size(92.dp)
              .clip(CircleShape)
              .background(accentColor.copy(alpha = 0.15f))
              .padding(4.dp),
        ) {
          Image(
            painter = painterResource(id = imageRes),
            contentDescription = imageContentDescription,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize().clip(CircleShape),
          )
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text(
          text = gender.displayLabel,
          style = MaterialTheme.typography.headlineMedium,
          color = if (isSelected) accentColor else MaterialTheme.colorScheme.onSurface,
        )
      }
    }
  }
}
