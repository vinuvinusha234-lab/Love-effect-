package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

private val DarkColorScheme =
  darkColorScheme(
    primary = RosePrimaryDark,
    onPrimary = OnRosePrimaryDark,
    primaryContainer = RosePrimaryContainerDark,
    onPrimaryContainer = OnRosePrimaryContainerDark,
    secondary = ChampagneSecondaryDark,
    onSecondary = OnChampagneSecondaryDark,
    secondaryContainer = ChampagneSecondaryContainerDark,
    onSecondaryContainer = OnChampagneSecondaryContainerDark,
    tertiary = PlumTertiaryDark,
    onTertiary = OnPlumTertiaryDark,
    tertiaryContainer = PlumTertiaryContainerDark,
    onTertiaryContainer = OnPlumTertiaryContainerDark,
    background = VelvetBackgroundDark,
    onBackground = CreamInkDark,
    surface = VelvetSurfaceDark,
    onSurface = CreamInkDark,
    surfaceVariant = VelvetSurfaceVariantDark,
    onSurfaceVariant = RoseMutedDark,
    outline = RoseOutlineDark,
    outlineVariant = RoseOutlineVariantDark,
  )

private val LightColorScheme =
  lightColorScheme(
    primary = RosePrimary,
    onPrimary = OnRosePrimary,
    primaryContainer = RosePrimaryContainer,
    onPrimaryContainer = OnRosePrimaryContainer,
    secondary = ChampagneSecondary,
    onSecondary = OnChampagneSecondary,
    secondaryContainer = ChampagneSecondaryContainer,
    onSecondaryContainer = OnChampagneSecondaryContainer,
    tertiary = PlumTertiary,
    onTertiary = OnPlumTertiary,
    tertiaryContainer = PlumTertiaryContainer,
    onTertiaryContainer = OnPlumTertiaryContainer,
    background = BlushBackground,
    onBackground = EspressoInk,
    surface = BlushSurface,
    onSurface = EspressoInk,
    surfaceVariant = BlushSurfaceVariant,
    onSurfaceVariant = EspressoMuted,
    outline = RoseOutline,
    outlineVariant = RoseOutlineVariant,
  )

private val AppShapes =
  Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(36.dp),
  )

@Composable
fun LoveEffectTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme =
    when {
      dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
        val context = LocalContext.current
        if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
      }
      darkTheme -> DarkColorScheme
      else -> LightColorScheme
    }

  MaterialTheme(
    colorScheme = colorScheme,
    typography = Typography,
    shapes = AppShapes,
    content = content,
  )
}
