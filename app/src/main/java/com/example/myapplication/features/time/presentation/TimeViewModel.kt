package com.example.myapplication.features.time.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.features.time.domain.TimeManager
import com.example.myapplication.features.time.domain.usecases.GetSyncedTimeUseCase
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class TimeViewModel(
    private val getSyncedTime: GetSyncedTimeUseCase
) : ViewModel() {

    private val _syncedTime = MutableStateFlow("--:--:--")
    val syncedTime: StateFlow<String> = _syncedTime

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading

    init {
        initialize()
    }

    private fun initialize() {
        viewModelScope.launch {
            _isLoading.value = true

            getSyncedTime.invoke().fold(
                onSuccess = {
                    TimeManager.setSyncedTime(it)
                    startClock()
                },
                onFailure = {
                    _syncedTime.value = "Error"
                }
            )

            _isLoading.value = false
        }
    }

    private fun startClock() {
        viewModelScope.launch {
            while (true) {
                val ms = TimeManager.getCurrentTime()
                if (ms != null) {
                    _syncedTime.value = format(ms)
                }
                delay(1000)
            }
        }
    }

    private fun format(ms: Long): String {
        val f = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
        return f.format(Date(ms))
    }
}
