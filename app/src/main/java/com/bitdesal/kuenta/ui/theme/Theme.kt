package com.bitdesal.kuenta.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = MintTealAccent,
    onPrimary = SurfaceDark,
    primaryContainer = DarkTeal,
    onPrimaryContainer = SoftTealAccent,
    secondary = LightTealAccent,
    onSecondary = SurfaceDark,
    secondaryContainer = DarkTeal,
    onSecondaryContainer = SoftTealAccent,
    tertiary = PositiveGreen,
    onTertiary = SurfaceDark,
    background = SurfaceDark,
    onBackground = TextPrimaryDark,
    surface = SurfaceDark,
    onSurface = TextPrimaryDark,
    surfaceVariant = Color(0xFF1E2D2A),
    onSurfaceVariant = Color(0xFFC0C9C6),
    surfaceContainer = CardDark,
    surfaceContainerLow = Color(0xFF111F1D),
    surfaceContainerHigh = Color(0xFF1C2C29),
    outline = Color(0xFF899390),
    outlineVariant = Color(0xFF404947),
    error = FailedRed,
    onError = Color.White,
    errorContainer = Color(0xFF7F1D1D),
    onErrorContainer = FailedRedContainer
)

private val LightColorScheme = lightColorScheme(
    primary = DeepTeal,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFCCECE8),
    onPrimaryContainer = Color(0xFF00201C),
    secondary = LightTealAccent,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFBCEEE8),
    onSecondaryContainer = Color(0xFF00201C),
    tertiary = PositiveGreen,
    onTertiary = Color.White,
    background = SurfaceLight,
    onBackground = TextPrimaryLight,
    surface = SurfaceLight,
    onSurface = TextPrimaryLight,
    surfaceVariant = Color(0xFFE2E9E7),
    onSurfaceVariant = Color(0xFF404947),
    surfaceContainer = CardLight,
    surfaceContainerLow = Color(0xFFF3F5F4),
    surfaceContainerHigh = Color(0xFFEDF1F0),
    outline = Color(0xFF6F7977),
    outlineVariant = Color(0xFFC0C9C6),
    error = FailedRed,
    onError = Color.White,
    errorContainer = FailedRedContainer,
    onErrorContainer = Color(0xFF991B1B)
)

val MaterialTheme.customColors: KuentaCustomColors
    @Composable
    @ReadOnlyComposable
    get() = LocalKuentaCustomColors.current

@Composable
fun KuentaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    val customColors = if (darkTheme) DarkCustomColors else LightCustomColors

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                window.statusBarColor = Color.Transparent.toArgb()
                WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
            }
        }
    }

    CompositionLocalProvider(
        LocalKuentaCustomColors provides customColors
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = Shapes,
            content = content
        )
    }
}
