package com.example.ecommerceapp.ui.feature.auth.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecommerceapp.ui.feature.auth.domain.use_case.CheckIsFirstTimeUseCase
import com.example.ecommerceapp.ui.feature.auth.domain.use_case.GetTokenUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface MainEffects {
    data object OnNavigateToLogin : MainEffects
    data object OnNavigateToHome : MainEffects
}

@HiltViewModel
class MainViewModel @Inject constructor(
    val getTokenUseCase: GetTokenUseCase,
    val checkIsFirstTimeUseCase: CheckIsFirstTimeUseCase
) : ViewModel() {

    private val _effects: Channel<MainEffects> = Channel()
    val effects = _effects.receiveAsFlow()

    fun checkToken() {
        viewModelScope.launch {
            val token: String? = getTokenUseCase.invoke().first()
            if (token.isNullOrEmpty()) {
                _effects.send(element = MainEffects.OnNavigateToLogin)
            } else {
                _effects.send(element = MainEffects.OnNavigateToHome)
            }
        }
    }
}
