package com.example.ecommerceapp.ui.feature.auth.ui.forgot_password

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecommerceapp.ui.feature.auth.domain.entity.forgot_password.ForgotPasswordRequest
import com.example.ecommerceapp.ui.feature.auth.domain.use_case.ForgotPasswordUseCase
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

data class ForgotPasswordStates(
    val email: String = "",
    val forgotPasswordState: Resource<Unit> = Resource.Initial
)

sealed interface ForgotPasswordIntent {
    data class EmailChanged(val email: String) : ForgotPasswordIntent
    data object OnSendClicked : ForgotPasswordIntent
    data object OnBackToLoginClicked : ForgotPasswordIntent
}

sealed interface ForgotPasswordEffects {
    data class ShowToast(val message: String) : ForgotPasswordEffects

    // the API mailed a reset code, the user has to type it on the next screen
    data class OnNavigateToVerifyResetCode(val email: String) : ForgotPasswordEffects
    data object OnNavigateToLogin : ForgotPasswordEffects
}

@HiltViewModel
class ForgotPasswordViewModel @Inject constructor(
    val forgotPasswordUseCase: ForgotPasswordUseCase
) : ViewModel() {

    private val _states: MutableStateFlow<ForgotPasswordStates> =
        MutableStateFlow(value = ForgotPasswordStates())
    val states: StateFlow<ForgotPasswordStates> = _states.asStateFlow()

    private val _effects: Channel<ForgotPasswordEffects> = Channel()
    val effects = _effects.receiveAsFlow()

    fun onIntent(intent: ForgotPasswordIntent) {
        when (intent) {
            is ForgotPasswordIntent.EmailChanged -> changeEmail(email = intent.email)
            ForgotPasswordIntent.OnSendClicked -> sendResetLink()
            ForgotPasswordIntent.OnBackToLoginClicked -> onBackToLogin()
        }
    }

    private fun changeEmail(email: String) {
        _states.update { it.copy(email = email, forgotPasswordState = Resource.Initial) }
    }

    private fun sendResetLink() {
        _states.update { it.copy(forgotPasswordState = Resource.Loading) }
        viewModelScope.launch {
            val result = forgotPasswordUseCase.invoke(
                forgotPasswordRequest = ForgotPasswordRequest(email = _states.value.email)
            )
            when (result) {
                is ApiResult.ErrorApiResult -> {
                    _states.update {
                        it.copy(forgotPasswordState = Resource.Error(errorMessage = result.error.errorMessage))
                    }
                }

                is ApiResult.SuccessApiResult<Unit> -> {
                    _states.update { it.copy(forgotPasswordState = Resource.Success(data = Unit)) }
                    _effects.send(
                        element = ForgotPasswordEffects.ShowToast(
                            message = "Reset code sent to your email"
                        )
                    )
                    _effects.send(
                        element = ForgotPasswordEffects.OnNavigateToVerifyResetCode(
                            email = _states.value.email.trim()
                        )
                    )
                }
            }
        }
    }

    private fun onBackToLogin() {
        viewModelScope.launch {
            _effects.send(element = ForgotPasswordEffects.OnNavigateToLogin)
        }
    }
}
