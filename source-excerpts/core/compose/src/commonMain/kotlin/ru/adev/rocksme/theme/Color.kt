package ru.adev.rocksme.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

@Immutable
data class RocksMeColors(
    val primary: Color,
    val primary100: Color,
    val primary090: Color,
    val primary080: Color,
    val primary070: Color,
    val primary060: Color,
    val primary040: Color,
    val primary035: Color,
    val primary030: Color,
    val primary020: Color,
    val primary010: Color,
    val textDark: Color,
    val textWhite: Color,
    val gradient: Brush,
    val background: Brush,
    val background2: Color,
    val mint: Color,
    val purple: Color,
    val peach: Color,
    val pink: Color,
    val error: Color,
    val success: Color,
    val warning: Color,
    val gray80: Color,
    val gray70: Color,
    val gray60: Color,
    val gray50: Color,
    val gray40: Color,
    val gray30: Color,
    val gray20: Color,
    val gray10: Color,
    val gray5: Color,
    val white: Color,
    val yellow: Color,
    val unavailable: Color,
    val gradientBgEnd: Color,
    val transparent: Color
)

internal val palette = RocksMeColors(
    primary = Color(0xFF158EFE),
    primary100 = Color(0xFF002547),
    primary090 = Color(0xFF022F59),
    primary080 = Color(0xFF043A6C),
    primary070 = Color(0xFF084F90),
    primary060 = Color(0xFF1179D9),
    primary040 = Color(0xFF66B5FE),
    primary035 = Color(0xFFA3D3FF),
    primary030 = Color(0xFFB7DCFF),
    primary020 = Color(0xFFCCE6FF),
    primary010 = Color(0xFFE0F0FF),
    textDark = Color(0xFF242424),
    textWhite = Color(0xFFFFFFFF),
    gradient = Brush.horizontalGradient(
        listOf(
            Color(0xFF158EFE), Color(0xFF00FFD2)
        )
    ),
    background = Brush.verticalGradient(
        listOf(
            Color(0xFFFFFFFF),
            Color(0xFFFFFFFF),
            Color(0xFFE9F4FF)
        )
    ),
    background2 = Color(0xFFEAF5FF),
    mint = Color(0xFF3CDABE),
    purple = Color(0xFFB184DE),
    peach = Color(0xFFFD7D55),
    pink = Color(0xFFEB7BB4),
    error = Color(0xFFE5665E),
    success = Color(0xFF63B52B),
    warning = Color(0xFFF89843),
    gray80 = Color(0xFF383B46),
    gray70 = Color(0xFF51545D),
    gray60 = Color(0xFF6A6C74),
    gray50 = Color(0xFF82848B),
    gray40 = Color(0xFF9B9DA3),
    gray30 = Color(0xFFB4B6BA),
    gray20 = Color(0xFFCDCED1),
    gray10 = Color(0xFFE6E7E8),
    gray5 = Color(0xFFF9F9F9),
    white = Color(0xFFFFFFFF),
    yellow = Color(0xFFFFCE2F),
    unavailable = Color(0xB2FFFFFF),
    gradientBgEnd = Color(0xFFE9F4FF),
    transparent = Color(0x00FFFFFF)
)

private fun getRocksMeColor() = RocksMeColors(
    primary = Color(0xFF158EFE),
    primary100 = Color(0xFF002547),
    primary090 = Color(0xFF022F59),
    primary080 = Color(0xFF043A6C),
    primary070 = Color(0xFF084F90),
    primary060 = Color(0xFF1179D9),
    primary040 = Color(0xFF66B5FE),
    primary035 = Color(0xFFA3D3FF),
    primary030 = Color(0xFFB7DCFF),
    primary020 = Color(0xFFCCE6FF),
    primary010 = Color(0xFFE0F0FF),
    textDark = Color(0xFF242424),
    textWhite = Color(0xFFFFFFFF),
    gradient = Brush.horizontalGradient(
        listOf(
            Color(0xFF158EFE), Color(0xFF00FFD2)
        )
    ),
    background = Brush.verticalGradient(listOf(Color(0xFFFFFFFF), Color(0xFFE9F4FF))),
    background2 = Color(0xFFEAF5FF),
    mint = Color(0xFF3CDABE),
    purple = Color(0xFFB184DE),
    peach = Color(0xFFFD7D55),
    pink = Color(0xFFEB7BB4),
    error = Color(0xFFE5665E),
    success = Color(0xFF63B52B),
    warning = Color(0xFFF89843),
    gray80 = Color(0xFF383B46),
    gray70 = Color(0xFF51545D),
    gray60 = Color(0xFF6A6C74),
    gray50 = Color(0xFF82848B),
    gray40 = Color(0xFF9B9DA3),
    gray30 = Color(0xFFB4B6BA),
    gray20 = Color(0xFFCDCED1),
    gray10 = Color(0xFFE6E7E8),
    gray5 = Color(0xFFF9F9F9),
    white = Color(0xFFFFFFFF),
    yellow = Color(0xFFFFCE2F),
    unavailable = Color(0xB2FFFFFF),
    gradientBgEnd = Color(0xFFE9F4FF),
    transparent = Color(0x00FFFFFF)
)

val LocalAppColor =
    staticCompositionLocalOf<RocksMeColors> { getRocksMeColor() }