package ru.adev.rocksme.domain.usecases

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import ru.adev.rocksme.base.onSuccess
import ru.adev.rocksme.domain.repository.DiaryHealthRepository

class GetTodayHealthCheckUseCase internal constructor(
    private val repository: DiaryHealthRepository
) {
    private val _isNeedEnterDiaryHealthState = MutableStateFlow(false)
    val isNeedEnterDiaryHealthState = _isNeedEnterDiaryHealthState.asStateFlow()

    suspend fun getTodayHealthCheck() = repository.getTodayHealthCheck().onSuccess {
        _isNeedEnterDiaryHealthState.value = it?.symptoms.isNullOrEmpty()
    }
}