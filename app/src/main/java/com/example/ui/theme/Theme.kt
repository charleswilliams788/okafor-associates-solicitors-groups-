package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val ChambersDarkColorScheme = darkColorScheme(
  primary = Gold500,
  onPrimary = Navy950,
  primaryContainer = Navy800,
  onPrimaryContainer = Gold400,
  secondary = Gold400,
  onSecondary = Navy950,
  secondaryContainer = Navy700,
  onSecondaryContainer = Color.White,
  tertiary = Emerald300,
  onTertiary = Navy950,
  background = Navy950,
  onBackground = Color.White,
  surface = Navy900,
  onSurface = Color.White,
  surfaceVariant = Navy800,
  onSurfaceVariant = Slate400,
  outline = Gold500.copy(alpha = 0.4f),
  outlineVariant = Color.White.copy(alpha = 0.12f),
  error = Crimson600,
  onError = Color.White,
)

private val ChambersLightColorScheme = lightColorScheme(
  primary = Navy900,
  onPrimary = Gold400,
  primaryContainer = Navy800,
  onPrimaryContainer = Color.White,
  secondary = Gold500,
  onSecondary = Navy950,
  secondaryContainer = GoldSoft,
  onSecondaryContainer = Navy900,
  tertiary = Emerald500,
  onTertiary = Color.White,
  background = Stone50,
  onBackground = Slate800,
  surface = Color.White,
  onSurface = Slate800,
  surfaceVariant = Stone100,
  onSurfaceVariant = Slate600,
  outline = Gold500,
  outlineVariant = Slate200,
  error = Crimson600,
  onError = Color.White,
)

@Composable
fun OkaforChambersTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) ChambersDarkColorScheme else ChambersLightColorScheme

  MaterialTheme(
    colorScheme = colorScheme,
    typography = Typography,
    content = content,
  )
}
