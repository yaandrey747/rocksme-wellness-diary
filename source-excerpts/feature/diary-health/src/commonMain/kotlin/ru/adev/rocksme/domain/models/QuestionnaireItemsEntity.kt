package ru.adev.rocksme.domain.models

import androidx.compose.runtime.Stable
import ru.adev.rocksme.domain.models.diary_helath.SymptomEntity
import ru.adev.rocksme.models.enums.SymptomCategory
import ru.adev.rocksme.models.enums.UserCategory

@Stable
internal data class QuestionnaireItemsEntity (
    val nameRu: String,
    val nameEn: String,
    val categoryId: UserCategory,
    val orderNumber: Int,
    val isActive: Boolean,
    val id: SymptomCategory,
    val symptoms: List<SymptomEntity>,
    val createdAt: String,
    val updatedAt: String
) {
    companion object {
        val Empty = QuestionnaireItemsEntity(
            nameRu = "",
            nameEn = "",
            categoryId = UserCategory.UNKNOWN,
            orderNumber = 0,
            isActive = false,
            id = SymptomCategory.Unknown,
            symptoms = listOf(),
            createdAt = "",
            updatedAt = ""
        )
    }
}
