package ru.adev.rocksme.presentation.screens.main

import ru.adev.rocksme.base.BaseViewModel
import ru.adev.rocksme.domain.models.diary_helath.SymptomEntity
import ru.adev.rocksme.domain.usecases.GetLastHealthCheckUseCase
import ru.adev.rocksme.domain.usecases.GetQuestionnaireUseCase
import ru.adev.rocksme.domain.usecases.GetTodayHealthCheckUseCase
import ru.adev.rocksme.domain.usecases.SaveSymptomsUseCase
import ru.adev.rocksme.models.ChipData
import ru.adev.rocksme.models.enums.SymptomCategory
import ru.adev.rocksme.presentation.screens.main.models.DiaryHealthAction
import ru.adev.rocksme.presentation.screens.main.models.DiaryHealthEvent
import ru.adev.rocksme.presentation.screens.main.models.DiaryHealthScreenState
import ru.adev.rocksme.presentation.screens.main.models.QuestionnaireUiData
import ru.adev.rocksme.utils.DateTimeUtils

internal class DiaryHealthScreenViewModel(
    private val questionnaireUseCase: GetQuestionnaireUseCase,
    private val saveSymptomsUseCase: SaveSymptomsUseCase,
    private val getTodayHealthCheckUseCase: GetTodayHealthCheckUseCase,
    private val getLastHealthCheckUseCase: GetLastHealthCheckUseCase,
) : BaseViewModel<DiaryHealthScreenState, DiaryHealthAction, DiaryHealthEvent>(
    defaultState = DiaryHealthScreenState()
) {
    init {
        loadTodayHealthCheck()
        getQuestionnaire()
    }

    override fun obtainEvent(viewEvent: DiaryHealthEvent) {
        when (viewEvent) {
            DiaryHealthEvent.AnalysisOnClick -> saveSymptoms(
                symptomsIds = viewState.questionnaireUiData
                    .filter { it.isSaved }
                    .flatMap { it.items }
                    .filter { it.isSelected }
                    .map { it.id },
                checkId = viewState.checkId
            )

            DiaryHealthEvent.OnBackPressedClick -> onBackPressed(DiaryHealthAction.OnBackPressedAction)

            DiaryHealthEvent.OnDismissDialog -> {
                dismissDialog()
            }

            is DiaryHealthEvent.SymptomsCategoryClick -> {
                updateState {
                    copy(
                        currentCategorySelected = viewEvent.questionnaireUiData.symptomCategory,
                        showSingleCheckedDialog = viewEvent.questionnaireUiData.isSingleChecked,
                        showMultipleCheckedDialog = !viewEvent.questionnaireUiData.isSingleChecked
                    )
                }
            }

            is DiaryHealthEvent.SaveButtonClick -> {
                saveSymptomData(viewEvent.symptomCategory, viewEvent.chips)
                checkSelectedValue()
            }

            is DiaryHealthEvent.DismissResultDialog -> {
                updateState {
                    copy(
                        showResultDialog = false,
                        state = DiaryHealthScreenState.State.ComeBackTomorrow
                    )
                }

                if (viewEvent.resultHandle) {
                    sendAction { DiaryHealthAction.NavigateToWorkout }
                }
            }
        }
    }

    private fun saveSymptomData(
        symptomCategory: SymptomCategory,
        chipsList: List<ChipData>
    ) {
        updateState {
            copy(
                questionnaireUiData = questionnaireUiData.map { data ->
                    if (symptomCategory == data.symptomCategory) {
                        data.copy(
                            items = chipsList,
                            isSaved = chipsList.any { it.isSelected }
                        )
                    } else {
                        data.copy()
                    }
                },
                showSingleCheckedDialog = false,
                showMultipleCheckedDialog = false
            )
        }
    }

    private fun getQuestionnaire() {
        fun mapToChipData(
            itemEntity: SymptomEntity,
            symptomCategory: SymptomCategory,
        ): ChipData {
            return ChipData(
                id = itemEntity.id,
                chipName = itemEntity.textRu,
                otherData = symptomCategory
            )
        }

        runMethod(
            method = {
                questionnaireUseCase()
            },
            onSuccess = { questionnaire ->
                updateState {
                    copy(
                        questionnaireUiData = questionnaire.items.map { item ->
                            QuestionnaireUiData(
                                name = item.nameRu,
                                category = item.categoryId,
                                symptomCategory = item.id,
                                items = item.symptoms.sortedBy { it.id }.map {
                                    mapToChipData(
                                        itemEntity = it,
                                        symptomCategory = item.id,
                                    )
                                }
                            )
                        }
                    )
                }
            },
            onLoading = {
                updateState { copy(isLoading = it) }
            }
        )
    }

    private fun loadTodayHealthCheck() {
        runMethod(
            method = {
                getTodayHealthCheckUseCase.getTodayHealthCheck()
            },
            onSuccess = { healthCheck ->
                val state = if (healthCheck?.symptoms.isNullOrEmpty()) {
                    DiaryHealthScreenState.State.SelectSymptoms
                } else {
                    DiaryHealthScreenState.State.ComeBackTomorrow
                }

                updateState {
                    copy(
                        state = state,
                        finalPriorityHealth = healthCheck?.finalPriority,
                    )
                }
            },
            onLoading = {
                updateState { copy(isLoading = it) }
            }
        )
    }

    private fun loadLastHealthCheck() {
        runMethod(
            method = {
                getTodayHealthCheckUseCase.getTodayHealthCheck()
            },
            onSuccess = { healthCheck ->
                healthCheck ?: return@runMethod

                updateState {
                    copy(
                        checkId = healthCheck.checkId,
                        finalPriorityHealth = healthCheck.finalPriority,
                        lastHealthCheckDate = DateTimeUtils.getCorrectlyDate(healthCheck.createdAt)
                    )
                }
            },
            onLoading = {
                updateState { copy(isLoading = it) }
            }
        )
    }

    private fun saveSymptoms(
        symptomsIds: List<Int>,
        checkId: Int? = null
    ) {
        runMethod(
            method = {
                saveSymptomsUseCase(symptomsIds, if (checkId == 0) null else checkId)
            },
            onSuccess = { symptomsData ->
                updateState {
                    copy(
                        symptomsDataResult = symptomsData,
                        isEnabledButton = false,
                        showResultDialog = true,
                        showSingleCheckedDialog = false,
                        showMultipleCheckedDialog = false
                    )
                }
            },
            onLoading = {
                updateState { copy(isLoading = it) }
            }
        )
    }

    private fun checkSelectedValue() {
        updateState { copy(isEnabledButton = questionnaireUiData.any { it.isSaved }) }
    }

    private fun dismissDialog() {
        updateState {
            copy(
                showSingleCheckedDialog = false,
                showMultipleCheckedDialog = false
            )
        }
    }
}
