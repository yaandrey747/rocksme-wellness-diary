package ru.adev.rocksme.domain.usecases

import ru.adev.rocksme.base.BaseResponse
import ru.adev.rocksme.domain.models.QuestionnaireEntity
import ru.adev.rocksme.domain.repository.DiaryHealthRepository

internal class GetQuestionnaireUseCase internal constructor(
    private val repository: DiaryHealthRepository
) {
    suspend operator fun invoke(): BaseResponse<QuestionnaireEntity>{
      return  repository.getQuestionnaire()
    }
}