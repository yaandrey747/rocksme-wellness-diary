package ru.adev.rocksme.domain.repository

import ru.adev.rocksme.base.BaseResponse
import ru.adev.rocksme.domain.models.QuestionnaireEntity
import ru.adev.rocksme.domain.models.diary_helath.SymptomsDataEntity

internal interface DiaryHealthRepository {
    suspend fun getQuestionnaire(): BaseResponse<QuestionnaireEntity>
    suspend fun saveSymptoms(symptomsIds: List<Int>, checkId: Int?): BaseResponse<SymptomsDataEntity>
    suspend fun getCurrentHealthCheck(): BaseResponse<SymptomsDataEntity?>
    suspend fun getHistory(): BaseResponse<List<SymptomsDataEntity>>
    suspend fun getTodayHealthCheck(): BaseResponse<SymptomsDataEntity?>
}