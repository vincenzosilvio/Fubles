package com.example.fublesapp

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class HomeViewModel(private val authRepository: AuthRepository) : ViewModel() {

    var username by mutableStateOf("User")
        private set

    init {
        viewModelScope.launch {
            username = authRepository.getCurrentUser()?.username ?: "User"
        }
    }
}