package ru.adev.rocksme.theme

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val LocalAppTypography = staticCompositionLocalOf { getTypography() }

interface Typography {
    val fontFamily: FontFamily
    val titleMedium: TextStyle
    val subtitle1: TextStyle
    val subtitle2: TextStyle
    val subtitle2_1: TextStyle
    val subtitle3: TextStyle
    val inputText: TextStyle
    val hintText: TextStyle
    val body: TextStyle
    val bodyMedium: TextStyle
    val bodySmall: TextStyle
    val bodyLarge: TextStyle
    val button: TextStyle
    val caption: TextStyle
    val overLine: TextStyle
    val labelMedium: TextStyle
}

fun getTypography(): Typography {
    return object : Typography {
        override val fontFamily: FontFamily
            get() = AppTheme.getDefaultFamily()

        override val titleMedium: TextStyle
            get() = TextStyle(
                color = palette.textDark,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                fontFamily = fontFamily
            )

        override val subtitle1 = TextStyle(
            color = palette.textDark,
            fontSize = 24.sp,
            fontWeight = FontWeight.Normal,
            fontFamily = fontFamily
        )

        override val subtitle2 = TextStyle(
            color = palette.textDark,
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold,
            fontFamily = fontFamily
        )

        override val subtitle2_1 = TextStyle(
            color = palette.textDark,
            fontSize = 18.sp,
            fontWeight = FontWeight.Normal,
            fontFamily = fontFamily
        )

        override val subtitle3 = TextStyle(
            color = palette.textDark,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            fontFamily = fontFamily
        )

        override val inputText = TextStyle(
            color = palette.textDark,
            fontSize = 16.sp,
            fontWeight = FontWeight.Normal,
            fontFamily = fontFamily
        )

        override val hintText = TextStyle(
            color = palette.gray60,
            fontSize = 12.sp,
            fontWeight = FontWeight.Normal,
            fontFamily = fontFamily
        )

        override val body = TextStyle(
            color = palette.textDark,
            fontSize = 14.sp,
            fontWeight = FontWeight.Normal,
            fontFamily = fontFamily
        )
        override val bodyMedium: TextStyle
            get() = TextStyle(
                color = palette.textDark,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                fontFamily = fontFamily
            )

        override val bodySmall = TextStyle(
            color = palette.textDark,
            fontSize = 12.sp,
            fontWeight = FontWeight.Normal,
            fontFamily = fontFamily
        )

        override val bodyLarge = TextStyle(
            color = palette.textDark,
            fontSize = 20.sp,
            fontWeight = FontWeight.Normal,
            fontFamily = fontFamily
        )

        override val button = TextStyle(
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            fontFamily = fontFamily
        )

        override val caption = TextStyle(
            color = palette.textDark,
            fontSize = 12.sp,
            fontWeight = FontWeight.Normal,
            fontFamily = fontFamily
        )

        override val overLine = TextStyle(
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            fontFamily = fontFamily
        )

        override val labelMedium: TextStyle = TextStyle(
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            fontFamily = fontFamily
        )
    }
}