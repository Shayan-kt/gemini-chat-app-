package com.example.roomapp.viewModel

import android.app.Application
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.roomapp.data.remote.remoteUtils.isNetworkAvailable
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashScreenViewModel @Inject constructor(
    private val app: Application,
) : ViewModel() {
    private val _text = mutableStateOf("")
    val text = _text

    private val _isConnected = MutableStateFlow<Boolean?>(null)
    val isConnected = _isConnected

    init {
        setText()
    }

    fun setText() {
        viewModelScope.launch {
            text.value = "در حال برسی وضعیت اینترنت"
            delay(2500)
            _isConnected.value = isNetworkAvailable(app)
            when (_isConnected.value) {
                false -> {
                    text.value = "اتصال به اینترنت برقرار نشد"
                }
                else -> {
                    text.value = "اینترنت شما وصل است"
                }
            }
        }
    }
}