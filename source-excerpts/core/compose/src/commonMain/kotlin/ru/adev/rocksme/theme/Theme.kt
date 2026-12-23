package ru.adev.rocksme.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.unit.IntSize
import ru.adev.rocksme.models.NavigationScreen
import ru.adev.rocksme.models.enums.Device

val LocalDeviceProvider = staticCompositionLocalOf<Device> { error("Device not provider") }
val LocalScreenSize = compositionLocalOf { mutableStateOf(IntSize.Zero) }
val LocalBottomNavVisibility = compositionLocalOf { mutableStateOf(true) }
val LocalPlatformIsIos = staticCompositionLocalOf<Boolean> { error("Device not provider") }
val LocalBottomItemSelected =
    compositionLocalOf { mutableStateOf<NavigationScreen>(NavigationScreen.HomeGraph) }

fun hideBottomNavigation(mutableState: MutableState<Boolean>) {
    mutableState.value = false
}

fun showBottomNavigation(mutableState: MutableState<Boolean>) {
    mutableState.value = true
}

fun selectedHomeTab(state: MutableState<NavigationScreen>) {
    state.value = NavigationScreen.HomeGraph
}

fun selectedWorkoutTab(state: MutableState<NavigationScreen>) {
    state.value = NavigationScreen.WorkOutsGraph
}

fun selectedProfileTab(state: MutableState<NavigationScreen>) {
    state.value = NavigationScreen.ProfileGraph
}

@Composable
expect fun SystemAppearance(isDark: Boolean)

@Composable
fun RocksMeAppTheme(
    isIos: Boolean = false,
    device: Device = Device.Unknown,
    content: @Composable () -> Unit
) {
    val mutableScreenSize = remember { mutableStateOf(IntSize.Zero) }
    val bottomVisibilityState = remember { mutableStateOf(true) }
    AppTheme.initDefaultFont()

    CompositionLocalProvider(
        LocalAppColor provides palette,
        LocalScreenSize provides mutableScreenSize,
        LocalBottomNavVisibility provides bottomVisibilityState,
        LocalPlatformIsIos provides isIos,
        LocalDeviceProvider provides device,
    ) {
        Layout(
            content = {
                content()
            },
            measurePolicy = { measurables, constraints ->
                val width = constraints.maxWidth
                val height = constraints.maxHeight

                mutableScreenSize.value = IntSize(width, height)

                val placeables = measurables.map { measurable ->
                    measurable.measure(constraints)
                }

                layout(width, height) {
                    var yPosition = 0
                    placeables.forEach { placeable ->
                        placeable.placeRelative(x = 0, y = yPosition)
                        yPosition += placeable.height
                    }
                }
            }
        )
    }
}


