package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.Gender
import com.example.ui.components.CoupleNamesPill
import com.example.ui.components.StepHeaderBar

@Composable
fun YourNameScreen(
  selectedGender: Gender?,
  yourName: String,
  onYourNameChange: (String) -> Unit,
  onContinue: () -> Unit,
  onBack: () -> Unit,
  modifier: Modifier = Modifier,
) {
  BackHandler(onBack = onBack)

  val canContinue = yourName.trim().isNotEmpty()

  Column(
    modifier =
      modifier
        .fillMaxSize()
        .verticalScroll(rememberScrollState())
        .padding(horizontal = 20.dp, vertical = 12.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    StepHeaderBar(
      currentStep = 2,
      totalSteps = 3,
      selectedGender = selectedGender,
      onBackClick = onBack,
    )

    Spacer(modifier = Modifier.height(24.dp))

    Surface(
      shape = CircleShape,
      color = MaterialTheme.colorScheme.primaryContainer,
      modifier = Modifier.size(68.dp),
    ) {
      Icon(
        imageVector = Icons.Rounded.Person,
        contentDescription = null,
        tint = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(16.dp).fillMaxSize(),
      )
    }

    Spacer(modifier = Modifier.height(20.dp))

    Text(
      text = stringResource(R.string.your_name_title),
      style = MaterialTheme.typography.displayMedium,
      color = MaterialTheme.colorScheme.onBackground,
      textAlign = TextAlign.Center,
    )

    Spacer(modifier = Modifier.height(8.dp))

    Text(
      text = stringResource(R.string.your_name_subtitle),
      style = MaterialTheme.typography.bodyLarge,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
      textAlign = TextAlign.Center,
      modifier = Modifier.padding(horizontal = 12.dp),
    )

    Spacer(modifier = Modifier.height(28.dp))

    Card(
      shape = MaterialTheme.shapes.large,
      colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
      elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
      modifier = Modifier.fillMaxWidth(),
    ) {
      Column(modifier = Modifier.fillMaxWidth().padding(20.dp)) {
        OutlinedTextField(
          value = yourName,
          onValueChange = onYourNameChange,
          label = { Text(stringResource(R.string.your_name_label)) },
          placeholder = { Text(stringResource(R.string.your_name_placeholder)) },
          leadingIcon = {
            Icon(
              imageVector = Icons.Rounded.Person,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
            )
          },
          trailingIcon = {
            if (yourName.isNotEmpty()) {
              IconButton(
                onClick = { onYourNameChange("") },
                modifier = Modifier.minimumInteractiveComponentSize(),
              ) {
                Icon(
                  imageVector = Icons.Rounded.Clear,
                  contentDescription = stringResource(R.string.cd_clear_text),
                )
              }
            }
          },
          singleLine = true,
          shape = MaterialTheme.shapes.medium,
          keyboardOptions =
            KeyboardOptions(
              capitalization = KeyboardCapitalization.Words,
              imeAction = ImeAction.Next,
            ),
          keyboardActions =
            KeyboardActions(
              onNext = { if (canContinue) onContinue() },
            ),
          colors =
            OutlinedTextFieldDefaults.colors(
              focusedBorderColor = MaterialTheme.colorScheme.primary,
              unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
            ),
          modifier = Modifier.fillMaxWidth().testTag("your_name_input"),
        )
      }
    }

    Spacer(modifier = Modifier.weight(1f, fill = true))
    Spacer(modifier = Modifier.height(24.dp))

    Button(
      onClick = onContinue,
      enabled = canContinue,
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
          .testTag("your_name_continue_button"),
    ) {
      Text(
        text = stringResource(R.string.next_button),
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
fun CrushNameScreen(
  selectedGender: Gender?,
  yourName: String,
  crushName: String,
  onCrushNameChange: (String) -> Unit,
  onSubmit: () -> Unit,
  onBack: () -> Unit,
  modifier: Modifier = Modifier,
) {
  BackHandler(onBack = onBack)

  val canSubmit = crushName.trim().isNotEmpty()

  Column(
    modifier =
      modifier
        .fillMaxSize()
        .verticalScroll(rememberScrollState())
        .padding(horizontal = 20.dp, vertical = 12.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    StepHeaderBar(
      currentStep = 3,
      totalSteps = 3,
      selectedGender = selectedGender,
      onBackClick = onBack,
    )

    Spacer(modifier = Modifier.height(16.dp))

    CoupleNamesPill(
      yourName = yourName,
      crushName = crushName.trim().takeIf { it.isNotEmpty() },
    )

    Spacer(modifier = Modifier.height(24.dp))

    Surface(
      shape = CircleShape,
      color = MaterialTheme.colorScheme.primaryContainer,
      modifier = Modifier.size(68.dp),
    ) {
      Icon(
        imageVector = Icons.Rounded.Favorite,
        contentDescription = null,
        tint = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(16.dp).fillMaxSize(),
      )
    }

    Spacer(modifier = Modifier.height(20.dp))

    Text(
      text = stringResource(R.string.crush_name_title),
      style = MaterialTheme.typography.displayMedium,
      color = MaterialTheme.colorScheme.onBackground,
      textAlign = TextAlign.Center,
    )

    Spacer(modifier = Modifier.height(8.dp))

    Text(
      text = stringResource(R.string.crush_name_subtitle),
      style = MaterialTheme.typography.bodyLarge,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
      textAlign = TextAlign.Center,
      modifier = Modifier.padding(horizontal = 12.dp),
    )

    Spacer(modifier = Modifier.height(28.dp))

    Card(
      shape = MaterialTheme.shapes.large,
      colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
      elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
      modifier = Modifier.fillMaxWidth(),
    ) {
      Column(modifier = Modifier.fillMaxWidth().padding(20.dp)) {
        OutlinedTextField(
          value = crushName,
          onValueChange = onCrushNameChange,
          label = { Text(stringResource(R.string.crush_name_label)) },
          placeholder = { Text(stringResource(R.string.crush_name_placeholder)) },
          leadingIcon = {
            Icon(
              imageVector = Icons.Rounded.Favorite,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
            )
          },
          trailingIcon = {
            if (crushName.isNotEmpty()) {
              IconButton(
                onClick = { onCrushNameChange("") },
                modifier = Modifier.minimumInteractiveComponentSize(),
              ) {
                Icon(
                  imageVector = Icons.Rounded.Clear,
                  contentDescription = stringResource(R.string.cd_clear_text),
                )
              }
            }
          },
          singleLine = true,
          shape = MaterialTheme.shapes.medium,
          keyboardOptions =
            KeyboardOptions(
              capitalization = KeyboardCapitalization.Words,
              imeAction = ImeAction.Done,
            ),
          keyboardActions =
            KeyboardActions(
              onDone = { if (canSubmit) onSubmit() },
            ),
          colors =
            OutlinedTextFieldDefaults.colors(
              focusedBorderColor = MaterialTheme.colorScheme.primary,
              unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
            ),
          modifier = Modifier.fillMaxWidth().testTag("crush_name_input"),
        )
      }
    }

    Spacer(modifier = Modifier.weight(1f, fill = true))
    Spacer(modifier = Modifier.height(24.dp))

    Button(
      onClick = onSubmit,
      enabled = canSubmit,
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
          .testTag("crush_submit_button"),
    ) {
      Icon(
        imageVector = Icons.Rounded.AutoAwesome,
        contentDescription = null,
      )
      Spacer(modifier = Modifier.size(8.dp))
      Text(
        text = stringResource(R.string.reveal_button),
        style = MaterialTheme.typography.titleMedium,
      )
    }

    Spacer(modifier = Modifier.height(12.dp))
  }
}
