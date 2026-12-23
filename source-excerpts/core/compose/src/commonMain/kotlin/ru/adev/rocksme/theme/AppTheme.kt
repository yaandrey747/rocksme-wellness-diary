package ru.adev.rocksme.theme

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.Font
import rocksme.core.resources.generated.resources.Res
import rocksme.core.resources.generated.resources.rubik_bold
import rocksme.core.resources.generated.resources.rubik_extrabold
import rocksme.core.resources.generated.resources.rubik_light
import rocksme.core.resources.generated.resources.rubik_medium
import rocksme.core.resources.generated.resources.rubik_regular
import rocksme.core.resources.generated.resources.rubik_semibold
import kotlin.properties.Delegates

object AppTheme {
    @Stable
    private var defaultFontFamily: FontFamily by Delegates.notNull()

    fun getDefaultFamily(): FontFamily = defaultFontFamily

    @Composable
    fun initDefaultFont() {
        val rubik = FontFamily(
            Font(Res.font.rubik_light, weight = FontWeight.Light, style = FontStyle.Normal),
            Font(Res.font.rubik_regular, weight = FontWeight.Normal, style = FontStyle.Normal),
            Font(Res.font.rubik_medium, weight = FontWeight.Medium, style = FontStyle.Normal),
            Font(Res.font.rubik_semibold, weight = FontWeight.SemiBold, style = FontStyle.Normal),
            Font(Res.font.rubik_bold, weight = FontWeight.Bold, style = FontStyle.Normal),
            Font(Res.font.rubik_extrabold, weight = FontWeight.ExtraBold, style = FontStyle.Normal)
        )

        defaultFontFamily = rubik
    }

    val colors: RocksMeColors
        @Composable
        @ReadOnlyComposable
        get() = LocalAppColor.current

    val typography: Typography
        @Composable
        @ReadOnlyComposable
        get() = LocalAppTypography.current

    val shapes: AppShapes
        @Composable
        @ReadOnlyComposable
        get() = LocalAppShapes.current
}

val LocalAppShapes = staticCompositionLocalOf { AppShapes() }

@Immutable
data class AppShapes(
    val small: Shape = RoundedCornerShape(4.dp),
    val medium: Shape = RoundedCornerShape(8.dp),
    val large: Shape = RoundedCornerShape(12.dp),
    val extraLarge: Shape = RoundedCornerShape(28.dp),
    val circle: Shape = CircleShape
)