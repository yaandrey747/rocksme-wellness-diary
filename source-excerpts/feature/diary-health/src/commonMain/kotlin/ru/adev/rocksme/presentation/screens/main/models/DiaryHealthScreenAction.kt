package ru.adev.rocksme.presentation.screens.main.models

internal sealed interface DiaryHealthAction {
    object NavigateToWorkout : DiaryHealthAction

    object OnBackPressedAction : DiaryHealthAction
}