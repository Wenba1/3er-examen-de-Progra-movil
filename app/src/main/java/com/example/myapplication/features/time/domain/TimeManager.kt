package com.example.myapplication.features.time.domain

import com.example.myapplication.features.time.domain.model.SyncedTime

object TimeManager {

    private var syncedTime: SyncedTime? = null

    fun setSyncedTime(time: SyncedTime) {
        syncedTime = time
    }

    fun hasSyncedTime(): Boolean = syncedTime != null

    fun getCurrentTime(): Long? = syncedTime?.getCurrentSyncedTime()

    fun getSyncedTimeCopy(): SyncedTime? = syncedTime

    fun clear() {
        syncedTime = null
    }
}
