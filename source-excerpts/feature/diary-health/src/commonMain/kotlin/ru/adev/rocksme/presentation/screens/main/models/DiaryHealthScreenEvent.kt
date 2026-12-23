package ru.adev.rocksme.presentation.screens.main.models

import ru.adev.rocksme.models.ChipData
import ru.adev.rocksme.models.enums.SymptomCategory

internal sealed interface DiaryHealthEvent {

    data object OnBackPressedClick : DiaryHealthEvent

    data object AnalysisOnClick : DiaryHealthEvent

    data object OnDismissDialog : DiaryHealthEvent

    data class SaveButtonClick(
        val symptomCategory: SymptomCategory,
        val chips: List<ChipData>
    ) : DiaryHealthEvent

    data class SymptomsCategoryClick(
        val questionnaireUiData: QuestionnaireUiData
    ) : DiaryHealthEvent

    data class DismissResultDialog(val resultHandle: Boolean) : DiaryHealthEvent
}