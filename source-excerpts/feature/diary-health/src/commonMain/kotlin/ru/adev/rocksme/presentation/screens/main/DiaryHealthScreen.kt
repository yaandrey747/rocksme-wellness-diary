package ru.adev.rocksme.presentation.screens.main

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.coroutines.flow.collectLatest
import org.koin.compose.viewmodel.koinViewModel
import ru.adev.rocksme.components.LoadingView
import ru.adev.rocksme.models.NavigationScreen
import ru.adev.rocksme.navigation.NavigationState
import ru.adev.rocksme.presentation.components.MultipleCheckedSymptomsDialog
import ru.adev.rocksme.presentation.components.SingleCheckedSymptomsDialog
import ru.adev.rocksme.presentation.components.dialog.ResultDialog
import ru.adev.rocksme.presentation.screens.ComeBackTomorrowContent
import ru.adev.rocksme.presentation.screens.main.models.DiaryHealthAction
import ru.adev.rocksme.presentation.screens.main.models.DiaryHealthAction.OnBackPressedAction
import ru.adev.rocksme.presentation.screens.main.models.DiaryHealthEvent
import ru.adev.rocksme.presentation.screens.main.models.DiaryHealthScreenState
import ru.adev.rocksme.theme.LocalBottomItemSelected
import ru.adev.rocksme.theme.selectedWorkoutTab

fun NavGraphBuilder.diaryHealthScreen(
    localNavigationState: NavigationState,
) {
    composable<NavigationScreen.DiaryHealthGraph.Main> {
        val bottomItemSelected = LocalBottomItemSelected.current

        DiaryHealthScreen(
            onBackPressed = { localNavigationState.onBack() },
            navigateToWorkout = {
                selectedWorkoutTab(bottomItemSelected)
            },
        )
    }
}

@Composable
internal fun DiaryHealthScreen(
    onBackPressed: () -> Unit,
    navigateToWorkout: () -> Unit,
    viewModel: DiaryHealthScreenViewModel = koinViewModel()
) {
    val state by viewModel.viewStates().collectAsState()

    LaunchedEffect(Unit) {
        viewModel.viewActions().collectLatest { action ->
            when (action) {
                OnBackPressedAction -> onBackPressed()

                is DiaryHealthAction.NavigateToWorkout -> navigateToWorkout()
            }
        }
    }

    AnimatedContent(
        targetState = state.state,
        transitionSpec = {
            fadeIn(animationSpec = tween(400, delayMillis = 90))
                .togetherWith(fadeOut(animationSpec = tween(400, delayMillis = 90)))
        },
    ) { targetState ->
        when (targetState) {
            DiaryHealthScreenState.State.Preload -> {
                LoadingView()
            }

            DiaryHealthScreenState.State.SelectSymptoms -> {
                DiaryHealthContent(state = state) {
                    viewModel.obtainEvent(it)
                }
            }

            DiaryHealthScreenState.State.ComeBackTomorrow -> {
                ComeBackTomorrowContent {
                    viewModel.obtainEvent(DiaryHealthEvent.OnBackPressedClick)
                }
            }

            DiaryHealthScreenState.State.Error -> {

            }
        }
    }

    if (state.showSingleCheckedDialog) {
        SingleCheckedSymptomsDialog(
            questionnaireUiData = state.questionnaireUiData.first { it.symptomCategory == state.currentCategorySelected },
            eventHandler = viewModel::obtainEvent
        )
    }

    if (state.showMultipleCheckedDialog) {
        MultipleCheckedSymptomsDialog(
            questionnaireUiData = state.questionnaireUiData.first { it.symptomCategory == state.currentCategorySelected },
            eventHandler = viewModel::obtainEvent
        )
    }

    if (state.showResultDialog) {
        ResultDialog(
            symptomsDataEntity = state.symptomsDataResult,
            onDismissRequest = {
                viewModel.obtainEvent(DiaryHealthEvent.DismissResultDialog(false))
            },
            onDismissWithResult = { priority ->
                viewModel.obtainEvent(DiaryHealthEvent.DismissResultDialog(true))
            }
        )
    }
}