package com.example.ecommerceapp.ui.feature.auth.ui.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecommerceapp.ui.feature.auth.domain.entity.register.RegisterRequest
import com.example.ecommerceapp.ui.feature.auth.domain.use_case.RegisterUseCase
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

data class RegisterStates(
    val name: String = "",
    val email: String = "",
    val phone: String = "",
    val password: String = "",
    val rePassword: String = "",
    val registerState: Resource<Unit> = Resource.Initial
)

sealed interface RegisterIntent {
    data class NameChanged(val name: String) : RegisterIntent
    data class EmailChanged(val email: String) : RegisterIntent
    data class PhoneChanged(val phone: String) : RegisterIntent
    data class PasswordChanged(val password: String) : RegisterIntent
    data class RePasswordChanged(val rePassword: String) : RegisterIntent
    data object OnRegisterClicked : RegisterIntent
    data object OnLoginClicked : RegisterIntent
}

sealed interface RegisterEffects {
    data class ShowToast(val message: String) : RegisterEffects
    data object OnNavigateToHome : RegisterEffects
    data object OnNavigateToLogin : RegisterEffects
}

@HiltViewModel
class RegisterViewModel @Inject constructor(val registerUseCase: RegisterUseCase) : ViewModel() {

    private val _states: MutableStateFlow<RegisterStates> = MutableStateFlow(value = RegisterStates())
    val states: StateFlow<RegisterStates> = _states.asStateFlow()

    private val _effects: Channel<RegisterEffects> = Channel()
    val effects = _effects.receiveAsFlow()

    fun onIntent(intent: RegisterIntent) {
        when (intent) {
            is RegisterIntent.NameChanged -> _states.update { it.copy(name = intent.name, registerState = Resource.Initial) }
            is RegisterIntent.EmailChanged -> _states.update { it.copy(email = intent.email, registerState = Resource.Initial) }
            is RegisterIntent.PhoneChanged -> _states.update { it.copy(phone = intent.phone, registerState = Resource.Initial) }
            is RegisterIntent.PasswordChanged -> _states.update { it.copy(password = intent.password, registerState = Resource.Initial) }
            is RegisterIntent.RePasswordChanged -> _states.update { it.copy(rePassword = intent.rePassword, registerState = Resource.Initial) }
            RegisterIntent.OnRegisterClicked -> register()
            RegisterIntent.OnLoginClicked -> onLoginClicked()
        }
    }

    private fun register() {
        _states.update { it.copy(registerState = Resource.Loading) }
        viewModelScope.launch {
            val result = registerUseCase.invoke(
                registerRequest = RegisterRequest(
                    name = _states.value.name,
                    email = _states.value.email,
                    phone = _states.value.phone,
                    password = _states.value.password,
                    rePassword = _states.value.rePassword
                )
            )
            when (result) {
                is ApiResult.ErrorApiResult -> {
                    _states.update {
                        it.copy(registerState = Resource.Error(errorMessage = result.error.errorMessage))
                    }
                }

                is ApiResult.SuccessApiResult<Unit> -> {
                    _states.update { it.copy(registerState = Resource.Success(data = Unit)) }
                    _effects.send(element = RegisterEffects.ShowToast(message = "Account Created Successfully"))
                    _effects.send(element = RegisterEffects.OnNavigateToHome)
                }
            }
        }
    }

    private fun onLoginClicked() {
        viewModelScope.launch {
            _effects.send(element = RegisterEffects.OnNavigateToLogin)
        }
    }
}
