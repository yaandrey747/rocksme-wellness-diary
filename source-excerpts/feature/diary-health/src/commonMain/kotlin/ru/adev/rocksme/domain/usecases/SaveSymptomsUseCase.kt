package ru.adev.rocksme.domain.usecases

import ru.adev.rocksme.domain.repository.DiaryHealthRepository

internal class SaveSymptomsUseCase(
    private val repository: DiaryHealthRepository
) {
    suspend operator fun invoke(
        symptomsIds: List<Int>,
        checkId: Int?
    ) = repository.saveSymptoms(symptomsIds, checkId)
}