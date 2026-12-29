package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/**
 * Manhotna Alasl brand palette.
 * Deep violet surfaces with lavender, cyan and warm gold accents.
 */
internal object TachiyomiColorScheme : BaseColorScheme() {

    override val darkScheme = darkColorScheme(
        primary = Color(0xFFD4B8FF),
        onPrimary = Color(0xFF32105F),
        primaryContainer = Color(0xFF4B2780),
        onPrimaryContainer = Color(0xFFEBDDFF),
        inversePrimary = Color(0xFF68449E),
        secondary = Color(0xFF80D9E8),
        onSecondary = Color(0xFF00363E),
        secondaryContainer = Color(0xFF14505A),
        onSecondaryContainer = Color(0xFFB8F1FA),
        tertiary = Color(0xFFF2C66D),
        onTertiary = Color(0xFF402D00),
        tertiaryContainer = Color(0xFF5B4300),
        onTertiaryContainer = Color(0xFFFFE2A8),
        background = Color(0xFF100D18),
        onBackground = Color(0xFFECE5F4),
        surface = Color(0xFF100D18),
        onSurface = Color(0xFFECE5F4),
        surfaceVariant = Color(0xFF252033),
        onSurfaceVariant = Color(0xFFCBC2D9),
        surfaceTint = Color(0xFFD4B8FF),
        inverseSurface = Color(0xFFECE5F4),
        inverseOnSurface = Color(0xFF292332),
        error = Color(0xFFFFB4AB),
        onError = Color(0xFF690005),
        errorContainer = Color(0xFF93000A),
        onErrorContainer = Color(0xFFFFDAD6),
        outline = Color(0xFF958BA5),
        outlineVariant = Color(0xFF494254),
        surfaceContainerLowest = Color(0xFF0B0911),
        surfaceContainerLow = Color(0xFF171321),
        surfaceContainer = Color(0xFF1C1727),
        surfaceContainerHigh = Color(0xFF262032),
        surfaceContainerHighest = Color(0xFF312A3D),
    )

    override val lightScheme = lightColorScheme(
        primary = Color(0xFF68449E),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFEBDDFF),
        onPrimaryContainer = Color(0xFF230A4D),
        inversePrimary = Color(0xFFD4B8FF),
        secondary = Color(0xFF006874),
        onSecondary = Color(0xFFFFFFFF),
        secondaryContainer = Color(0xFFB8F1FA),
        onSecondaryContainer = Color(0xFF001F25),
        tertiary = Color(0xFF765900),
        onTertiary = Color(0xFFFFFFFF),
        tertiaryContainer = Color(0xFFFFE2A8),
        onTertiaryContainer = Color(0xFF261A00),
        background = Color(0xFFFFF9FF),
        onBackground = Color(0xFF1D1825),
        surface = Color(0xFFFFF9FF),
        onSurface = Color(0xFF1D1825),
        surfaceVariant = Color(0xFFF0EAF7),
        onSurfaceVariant = Color(0xFF4A4355),
        surfaceTint = Color(0xFF68449E),
        inverseSurface = Color(0xFF322D3A),
        inverseOnSurface = Color(0xFFF5EFFA),
        error = Color(0xFFBA1A1A),
        onError = Color(0xFFFFFFFF),
        errorContainer = Color(0xFFFFDAD6),
        onErrorContainer = Color(0xFF410002),
        outline = Color(0xFF7B7287),
        outlineVariant = Color(0xFFCDC4D8),
        surfaceContainerLowest = Color(0xFFFFFFFF),
        surfaceContainerLow = Color(0xFFFAF4FF),
        surfaceContainer = Color(0xFFF4EEF9),
        surfaceContainerHigh = Color(0xFFEFE8F5),
        surfaceContainerHighest = Color(0xFFE9E2F0),
    )
}
