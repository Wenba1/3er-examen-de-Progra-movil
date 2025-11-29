package com.example.myapplication.features.time.data.datasource

import android.util.Log
import kotlinx.coroutines.delay

class TimeRemoteDataSource {
    companion object {

        private var serverBaseTime: Long? = null
        private var serverBaseElapsedRealtime: Long? = null
    }

    suspend fun getServerTime(): Result<Long> {
        return try {
            delay(500)

            if (serverBaseTime == null) {
                // Hora fija: 1 de enero de 2025, 12:00:00
                val calendar = java.util.Calendar.getInstance()
                calendar.set(2025, 0, 1, 12, 0, 0)
                serverBaseTime = calendar.timeInMillis

                Log.d("TimeRemoteDataSource", "Hora fija del servidor: $serverBaseTime")
            }

            Result.success(serverBaseTime!!)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }


    fun resetServer() {
        Log.d("TimeRemoteDataSource", "Reseteando servidor")
        serverBaseTime = null
        serverBaseElapsedRealtime = null
    }
}