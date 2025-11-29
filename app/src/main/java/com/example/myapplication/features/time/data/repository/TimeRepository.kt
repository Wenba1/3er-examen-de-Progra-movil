package com.example.myapplication.features.time.data.repository

import android.os.SystemClock
import com.example.myapplication.features.time.data.datasource.TimeLocalDataSource
import com.example.myapplication.features.time.data.datasource.TimeRemoteDataSource
import com.example.myapplication.features.time.domain.TimeManager
import com.example.myapplication.features.time.domain.model.SyncedTime
import com.example.myapplication.features.time.domain.repository.ITimeRepository

class TimeRepository(
    private val remote: TimeRemoteDataSource,
    private val local: TimeLocalDataSource
) : ITimeRepository {

    override suspend fun syncTime(): Result<SyncedTime> {
        return remote.getServerTime().mapCatching { serverTimestamp ->

            val elapsed = SystemClock.elapsedRealtime()

            val synced = SyncedTime(
                serverTimestamp = serverTimestamp,
                elapsedRealtimeAtSync = elapsed
            )

            local.saveSyncedTime(synced)
            TimeManager.setSyncedTime(synced)

            synced
        }
    }

    override suspend fun getSyncedTime(): SyncedTime? {

        // 1) Si ya está en memoria, usarlo
        TimeManager.getSyncedTimeCopy()?.let {
            return it
        }

        // 2) Si no está en memoria, cargar de DataStore
        val stored = local.getSyncedTime()

        stored?.let {
            TimeManager.setSyncedTime(it)
        }

        return stored
    }

    override suspend fun clearSyncedTime() {
        local.clearSyncedTime()
        TimeManager.clear()
    }
}
