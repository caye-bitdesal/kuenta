package com.bitdesal.kuenta.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

// Primary Dark Slate Teal Palette
val DeepTeal = Color(0xFF005C53)
val MediumTeal = Color(0xFF008080)
val DarkTeal = Color(0xFF1F4E45)

// Light Teal Accent Palette
val LightTealAccent = Color(0xFF2A9D8F)
val SoftTealAccent = Color(0xFF80E5D9)
val MintTealAccent = Color(0xFF48C9B0)

// Surface & Card Colors
val SurfaceLight = Color(0xFFF8FAF9)
val SurfaceDark = Color(0xFF0D1917)
val CardLight = Color(0xFFFFFFFF)
val CardDark = Color(0xFF162523)

// Text Colors
val TextPrimaryLight = Color(0xFF111827)
val TextSecondaryLight = Color(0xFF4B5563)
val TextPrimaryDark = Color(0xFFF3F4F6)
val TextSecondaryDark = Color(0xFF9CA3AF)

// Status & Semantic Colors
val PositiveGreen = Color(0xFF10B981)
val PositiveGreenContainer = Color(0xFFD1FAE5)
val PendingOrange = Color(0xFFF59E0B)
val PendingOrangeContainer = Color(0xFFFEF3C7)
val FailedRed = Color(0xFFEF4444)
val FailedRedContainer = Color(0xFFFEE2E2)

// Custom semantic color tokens for Kuenta
@Immutable
data class KuentaCustomColors(
    val positiveGreen: Color,
    val positiveGreenContainer: Color,
    val pendingOrange: Color,
    val pendingOrangeContainer: Color,
    val failedRed: Color,
    val failedRedContainer: Color,
    val cardBackground: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val chipBackground: Color,
    val headerGradientStart: Color,
    val headerGradientEnd: Color
)

val LocalKuentaCustomColors = staticCompositionLocalOf {
    KuentaCustomColors(
        positiveGreen = PositiveGreen,
        positiveGreenContainer = PositiveGreenContainer,
        pendingOrange = PendingOrange,
        pendingOrangeContainer = PendingOrangeContainer,
        failedRed = FailedRed,
        failedRedContainer = FailedRedContainer,
        cardBackground = CardLight,
        textPrimary = TextPrimaryLight,
        textSecondary = TextSecondaryLight,
        chipBackground = Color(0xFFE5E7EB),
        headerGradientStart = DeepTeal,
        headerGradientEnd = DarkTeal
    )
}

val LightCustomColors = KuentaCustomColors(
    positiveGreen = PositiveGreen,
    positiveGreenContainer = PositiveGreenContainer,
    pendingOrange = PendingOrange,
    pendingOrangeContainer = PendingOrangeContainer,
    failedRed = FailedRed,
    failedRedContainer = FailedRedContainer,
    cardBackground = CardLight,
    textPrimary = TextPrimaryLight,
    textSecondary = TextSecondaryLight,
    chipBackground = Color(0xFFE2E9E7),
    headerGradientStart = DeepTeal,
    headerGradientEnd = LightTealAccent
)

val DarkCustomColors = KuentaCustomColors(
    positiveGreen = Color(0xFF34D399),
    positiveGreenContainer = Color(0xFF064E3B),
    pendingOrange = Color(0xFFFBBF24),
    pendingOrangeContainer = Color(0xFF78350F),
    failedRed = Color(0xFFF87171),
    failedRedContainer = Color(0xFF7F1D1D),
    cardBackground = CardDark,
    textPrimary = TextPrimaryDark,
    textSecondary = TextSecondaryDark,
    chipBackground = Color(0xFF1E2D2A),
    headerGradientStart = DarkTeal,
    headerGradientEnd = DeepTeal
)
