package ru.adev.rocksme.domain.models

internal data class QuestionnaireEntity(
    val total: Int,
    val items: List<QuestionnaireItemsEntity>
) {
    companion object {
        val Empty = QuestionnaireEntity(
            total = 0,
            items = listOf()
        )
    }
}