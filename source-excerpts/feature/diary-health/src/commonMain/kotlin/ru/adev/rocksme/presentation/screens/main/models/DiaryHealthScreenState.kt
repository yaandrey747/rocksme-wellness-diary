package ru.adev.rocksme.presentation.screens.main.models

import androidx.compose.runtime.Stable
import ru.adev.rocksme.domain.models.diary_helath.SymptomsDataEntity
import ru.adev.rocksme.models.enums.PriorityHealth
import ru.adev.rocksme.models.enums.SymptomCategory

@Stable
internal data class DiaryHealthScreenState(
    val state: State = State.Preload,
    val checkId: Int? = null,
    val finalPriorityHealth: PriorityHealth? = null,
    val lastHealthCheckDate: String? = null,
    val questionnaireUiData: List<QuestionnaireUiData> = emptyList(),
    val symptomsDataResult: SymptomsDataEntity = SymptomsDataEntity.Empty,

    val isLoading: Boolean = false,
    val isEnabledButton: Boolean = false,
    val diaryIsFilled: Boolean = false,

    val currentCategorySelected: SymptomCategory = SymptomCategory.Unknown,
    val showSingleCheckedDialog: Boolean = false,
    val showMultipleCheckedDialog: Boolean = false,
    val showResultDialog: Boolean = false,
) {
    enum class State {
        Preload,
        SelectSymptoms,
        ComeBackTomorrow,
        Error,
    }
}