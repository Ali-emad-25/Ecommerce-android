package com.example.ecommerceapp.ui.feature.auth.ui.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecommerceapp.ui.feature.auth.domain.entity.login.LoginRequest
import com.example.ecommerceapp.ui.feature.auth.domain.use_case.LoginUseCase
import com.example.ecommerceapp.ui.feature.commerce.domain.utility.Resource
import com.example.ecommerceapp.ui.feature.network.utilty.ApiResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class LoginStates(
    val email: String = "",
    val password: String = "",
    val loginState: Resource<Unit> = Resource.Initial
)

sealed interface LoginIntent {
    data class EmailChanged(val email: String) : LoginIntent
    data class PasswordChanged(val password: String) : LoginIntent
    data object OnLoginClicked : LoginIntent
    data object OnCreateAccountClicked : LoginIntent
    data object OnForgotPasswordClicked : LoginIntent
}

sealed interface LoginEffects {
    data class ShowToast(val message: String) : LoginEffects
    data object OnNavigateToHome : LoginEffects
    data object OnNavigateToRegister : LoginEffects
    data object OnNavigateToForgotPassword : LoginEffects
}

@HiltViewModel
class LoginViewModel @Inject constructor(val loginUseCase: LoginUseCase) : ViewModel() {

    private val _states: MutableStateFlow<LoginStates> = MutableStateFlow(value = LoginStates())
    val states: StateFlow<LoginStates> = _states.asStateFlow()

    private val _effects: Channel<LoginEffects> = Channel()
    val effects = _effects.receiveAsFlow()

    fun onIntent(intent: LoginIntent) {
        when (intent) {
            is LoginIntent.EmailChanged -> changeEmail(email = intent.email)
            is LoginIntent.PasswordChanged -> changePassword(password = intent.password)
            LoginIntent.OnLoginClicked -> login()
            LoginIntent.OnCreateAccountClicked -> onSignUpClicked()
            LoginIntent.OnForgotPasswordClicked -> onForgotPasswordClicked()
        }
    }

    private fun changeEmail(email: String) {
        _states.update { it.copy(email = email, loginState = Resource.Initial) }
    }

    private fun changePassword(password: String) {
        _states.update { it.copy(password = password, loginState = Resource.Initial) }
    }

    private fun login() {
        //todo: loading
        _states.update { it.copy(loginState = Resource.Loading) }
        viewModelScope.launch {
            val result = loginUseCase.invoke(
                loginRequest = LoginRequest(
                    email = _states.value.email,
                    password = _states.value.password
                )
            )
            when (result) {
                is ApiResult.ErrorApiResult -> {
                    //todo: error
                    _states.update {
                        it.copy(loginState = Resource.Error(errorMessage = result.error.errorMessage))
                    }
                }

                is ApiResult.SuccessApiResult<Unit> -> {
                    //todo: success
                    _states.update { it.copy(loginState = Resource.Success(data = Unit)) }
                    //todo: show toast
                    _effects.send(element = LoginEffects.ShowToast(message = "Login Successfully"))
                    //todo: navigate to home screen
                    _effects.send(element = LoginEffects.OnNavigateToHome)
                }
            }
        }
    }

    private fun onSignUpClicked() {
        viewModelScope.launch {
            _effects.send(element = LoginEffects.OnNavigateToRegister)
        }
    }

    private fun onForgotPasswordClicked() {
        viewModelScope.launch {
            _effects.send(element = LoginEffects.OnNavigateToForgotPassword)
        }
    }
}
