package com.example.fublesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.fublesapp.ui.screens.*
import com.example.fublesapp.ui.theme.FublesAppTheme

enum class Screen {
    AUTH,
    LOGIN,
    REGISTER
}

class MainActivity : ComponentActivity() {

    private val mainViewModel: MainViewModel by viewModels {
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val authRepository = AuthRepository()
                @Suppress("UNCHECKED_CAST")
                return MainViewModel(authRepository) as T
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val authRepository = AuthRepository()

        setContent {
            FublesAppTheme {
                var authScreen by remember { mutableStateOf(Screen.AUTH) }
                val userState = mainViewModel.userState

                when (val state = userState) {
                    is UserState.LoggedIn -> {
                        val homeViewModel: HomeViewModel = viewModel(
                            factory = HomeViewModelFactory(authRepository)
                        )
                        HomeScreen(
                            username = homeViewModel.username,
                            onSignOut = { mainViewModel.onSignOut() }
                        )
                    }
                    is UserState.LoggedOut -> {
                        when (authScreen) {
                            Screen.AUTH -> AuthScreen(
                                onLoginClicked = { authScreen = Screen.LOGIN },
                                onRegisterClicked = { authScreen = Screen.REGISTER }
                            )
                            Screen.LOGIN -> LoginScreen(
                                authRepository = authRepository,
                                onLoginSuccess = { mainViewModel.onLoginSuccess() },
                                onNavigateBack = { authScreen = Screen.AUTH },
                                onNavigateToRegister = { authScreen = Screen.REGISTER }
                            )
                            Screen.REGISTER -> RegisterScreen(
                                authRepository = authRepository,
                                onRegisterSuccess = { authScreen = Screen.LOGIN },
                                onNavigateBack = { authScreen = Screen.AUTH },
                                onNavigateToLogin = { authScreen = Screen.LOGIN }
                            )
                        }
                    }
                    is UserState.Loading -> {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }
                }
            }
        }
    }
}