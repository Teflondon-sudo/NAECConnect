package com.naec.connect.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Primary Color Palette
val DeepNavyBlue = Color(0xFF0A2540)
val AtomicBlue = Color(0xFF0066CC)
val EnergyCyan = Color(0xFF00BCD4)
val EmeraldGreen = Color(0xFF16A34A)
val Amber = Color(0xFFF59E0B)
val CrimsonRed = Color(0xFFDC2626)
val BackgroundLight = Color(0xFFF5F7FA)
val CardWhite = Color(0xFFFFFFFF)
val TextPrimary = Color(0xFF1A1A1A)
val TextSecondary = Color(0xFF6B7280)

// Department Colors for accents
val DepartmentEngineeringBlue = Color(0xFF0066CC)
val DepartmentResearchGreen = Color(0xFF10B981)
val DepartmentSafetyRed = Color(0xFFEF4444)
val DepartmentManagementPurple = Color(0xFF8B5CF6)
val DepartmentITOrange = Color(0xFFF97316)
val DepartmentHRPink = Color(0xFFEC4899)

// Premium gradient colors
val GlassLight = Color(0xFFFFFFFF).copy(alpha = 0.15f)
val GlassDark = Color(0xFF000000).copy(alpha = 0.25f)

// Accent colors
val SurfaceVariantLight = Color(0xFFE8E8E8)
val OutlineLight = Color(0xFF79747E)

val LightColorScheme = lightColorScheme(
    primary = DeepNavyBlue,
    onPrimary = CardWhite,
    primaryContainer = AtomicBlue,
    onPrimaryContainer = CardWhite,
    secondary = AtomicBlue,
    onSecondary = CardWhite,
    secondaryContainer = EnergyCyan,
    onSecondaryContainer = TextPrimary,
    tertiary = EmeraldGreen,
    onTertiary = CardWhite,
    tertiaryContainer = Amber,
    onTertiaryContainer = TextPrimary,
    error = CrimsonRed,
    onError = CardWhite,
    background = BackgroundLight,
    onBackground = TextPrimary,
    surface = CardWhite,
    onSurface = TextPrimary,
    surfaceVariant = SurfaceVariantLight,
    onSurfaceVariant = TextSecondary,
    outline = OutlineLight,
)

val DarkColorScheme = darkColorScheme(
    primary = AtomicBlue,
    onPrimary = TextPrimary,
    primaryContainer = DeepNavyBlue,
    onPrimaryContainer = CardWhite,
    secondary = EnergyCyan,
    onSecondary = TextPrimary,
    secondaryContainer = AtomicBlue,
    onSecondaryContainer = CardWhite,
    tertiary = EmeraldGreen,
    onTertiary = TextPrimary,
    tertiaryContainer = Amber,
    onTertiaryContainer = TextPrimary,
    error = CrimsonRed,
    onError = TextPrimary,
    background = Color(0xFF121212),
    onBackground = CardWhite,
    surface = Color(0xFF1E1E1E),
    onSurface = CardWhite,
    surfaceVariant = Color(0xFF2C2C2C),
    onSurfaceVariant = Color(0xFFB0B0B0),
    outline = Color(0xFF4F4F4F),
)

@Composable
fun NAECConnectTheme(
    useDarkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        useDarkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = NAECTypography,
        content = content
    )
}
