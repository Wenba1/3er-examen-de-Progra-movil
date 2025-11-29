package com.example.myapplication.features.time.domain.usecases

import com.example.myapplication.features.time.domain.model.SyncedTime
import com.example.myapplication.features.time.domain.repository.ITimeRepository

class GetSyncedTimeUseCase(
    private val repo: ITimeRepository
) {
    suspend fun invoke(): Result<SyncedTime> {

        val stored = repo.getSyncedTime()

        return if (stored != null) {
            Result.success(stored)
        } else {
            repo.syncTime()
        }
    }
}
