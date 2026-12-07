package com.example.booknest.features.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

@HiltViewModel
class SplashVM @Inject constructor() : ViewModel() {

    private val _loading = MutableStateFlow(0f)
    val loading: StateFlow<Float> = _loading.asStateFlow()

    init {
        startLoading()
    }

    private fun startLoading() {
        viewModelScope.launch {
            val duration = 3000L
            val totalSteps = 100
            val stepDuration = duration / totalSteps
            for (i in 0..totalSteps) {
                _loading.value = i.toFloat() / totalSteps
                delay(stepDuration.milliseconds)
            }
        }
    }
}
