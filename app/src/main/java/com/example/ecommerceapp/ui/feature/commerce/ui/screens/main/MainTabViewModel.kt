package com.example.ecommerceapp.ui.feature.commerce.ui.screens.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecommerceapp.ui.feature.auth.domain.use_case.ClearTokenUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface MainIntent {
    data object OnLogoutClicked : MainIntent
}

sealed interface MainEffects {
    data object OnNavigateToLogin : MainEffects
}

@HiltViewModel
class MainTabViewModel @Inject constructor(
    val clearTokenUseCase: ClearTokenUseCase
) : ViewModel() {

    private val _effects: Channel<MainEffects> = Channel()
    val effects = _effects.receiveAsFlow()

    fun onIntent(intent: MainIntent) {
        when (intent) {
            MainIntent.OnLogoutClicked -> logout()
        }
    }

    private fun logout() {
        viewModelScope.launch {
            //todo: remove token
            clearTokenUseCase.removeToken()
            //todo: navigate to login
            _effects.send(element = MainEffects.OnNavigateToLogin)
        }
    }
}
