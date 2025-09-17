package com.example.fublesapp

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

sealed class UserState {
    object Loading : UserState()
    data class LoggedIn(val user: User) : UserState()
    object LoggedOut : UserState()
}

class MainViewModel(private val authRepository: AuthRepository) : ViewModel() {

    var userState by mutableStateOf<UserState>(UserState.Loading)
        private set

    init {
        checkCurrentUser()
    }

    private fun checkCurrentUser() {
        viewModelScope.launch {
            val user = authRepository.getCurrentUser()
            userState = if (user != null) {
                UserState.LoggedIn(user)
            } else {
                UserState.LoggedOut
            }
        }
    }

    fun onLoginSuccess() {
        checkCurrentUser()
    }

    fun onSignOut() {
        authRepository.signOut()
        userState = UserState.LoggedOut
    }
}