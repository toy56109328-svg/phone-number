package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkGovColorScheme = darkColorScheme(
  primary = GovBlueLight,
  secondary = GovBlueSecondary,
  tertiary = GovGoldBadge,
  background = GovNavyDark,
  surface = Color(0xFF0F2647),
  onPrimary = Color.White,
  onSecondary = Color.White,
  onBackground = Color(0xFFE2EBF6),
  onSurface = Color(0xFFE2EBF6),
  surfaceVariant = Color(0xFF1B3860),
  onSurfaceVariant = Color(0xFFC2D5ED),
  outline = GovCardBorder
)

private val LightGovColorScheme = lightColorScheme(
  primary = GovNavyPrimary,
  secondary = GovBlueSecondary,
  tertiary = GovGoldBadge,
  background = GovBlueTintBackground,
  surface = GovSurfaceCard,
  onPrimary = Color.White,
  onSecondary = Color.White,
  onBackground = GovTextPrimary,
  onSurface = GovTextPrimary,
  surfaceVariant = GovChipBackground,
  onSurfaceVariant = GovTextSecondary,
  outline = GovCardBorder
)

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  // Disable dynamic color so official Government Blue tone is guaranteed
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit
) {
  val colorScheme = if (darkTheme) DarkGovColorScheme else LightGovColorScheme

  MaterialTheme(
    colorScheme = colorScheme,
    typography = Typography,
    content = content
  )
}

