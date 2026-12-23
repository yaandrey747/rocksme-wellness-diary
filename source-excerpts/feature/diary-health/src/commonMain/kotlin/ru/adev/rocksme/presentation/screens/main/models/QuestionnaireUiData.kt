package ru.adev.rocksme.presentation.screens.main.models

import androidx.compose.runtime.Stable
import ru.adev.rocksme.models.ChipData
import ru.adev.rocksme.models.enums.SymptomCategory
import ru.adev.rocksme.models.enums.UserCategory

@Stable
internal data class QuestionnaireUiData(
    val name: String,
    val category: UserCategory,
    val symptomCategory: SymptomCategory,
    val items: List<ChipData>,
    val isSaved: Boolean = false,
) {
    val isSingleChecked: Boolean
        get() {
            return symptomCategory == SymptomCategory.PregnancySelections ||
                    symptomCategory == SymptomCategory.PostpartumSelections ||
                    symptomCategory == SymptomCategory.PregnancyMusclePain ||
                    symptomCategory == SymptomCategory.PostpartumPainInMusclesAndJoints
        }

    companion object {
        val Empty = QuestionnaireUiData(
            name = "",
            category = UserCategory.UNKNOWN,
            symptomCategory = SymptomCategory.Unknown,
            items = emptyList(),
            isSaved = false
        )
    }
}
