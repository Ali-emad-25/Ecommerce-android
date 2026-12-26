package com.example.ecommerceapp.ui.feature.auth.ui.reset_password

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecommerceapp.ui.feature.auth.domain.entity.reset_password.ResetPasswordRequest
import com.example.ecommerceapp.ui.feature.auth.domain.use_case.ResetPasswordUseCase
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

data class ResetPasswordStates(
    val password: String = "",
    val rePassword: String = "",
    val resetState: Resource<Unit> = Resource.Initial
)

sealed interface ResetPasswordIntent {
    data class PasswordChanged(val password: String) : ResetPasswordIntent
    data class RePasswordChanged(val rePassword: String) : ResetPasswordIntent
    data object OnResetClicked : ResetPasswordIntent
    data object OnBackToLoginClicked : ResetPasswordIntent
}

sealed interface ResetPasswordEffects {
    data class ShowToast(val message: String) : ResetPasswordEffects
    data object OnNavigateToLogin : ResetPasswordEffects
}

@HiltViewModel
class ResetPasswordViewModel @Inject constructor(
    val resetPasswordUseCase: ResetPasswordUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    private val email: String = savedStateHandle.get<String>("email").orEmpty()

    private val _states: MutableStateFlow<ResetPasswordStates> =
        MutableStateFlow(value = ResetPasswordStates())
    val states: StateFlow<ResetPasswordStates> = _states.asStateFlow()

    private val _effects: Channel<ResetPasswordEffects> = Channel()
    val effects = _effects.receiveAsFlow()

    fun onIntent(intent: ResetPasswordIntent) {
        when (intent) {
            is ResetPasswordIntent.PasswordChanged -> changePassword(password = intent.password)
            is ResetPasswordIntent.RePasswordChanged -> changeRePassword(rePassword = intent.rePassword)
            ResetPasswordIntent.OnResetClicked -> resetPassword()
            ResetPasswordIntent.OnBackToLoginClicked -> onBackToLogin()
        }
    }

    private fun changePassword(password: String) {
        _states.update { it.copy(password = password, resetState = Resource.Initial) }
    }

    private fun changeRePassword(rePassword: String) {
        _states.update { it.copy(rePassword = rePassword, resetState = Resource.Initial) }
    }

    private fun resetPassword() {
        _states.update { it.copy(resetState = Resource.Loading) }
        viewModelScope.launch {
            val result = resetPasswordUseCase.invoke(
                resetPasswordRequest = ResetPasswordRequest(
                    email = email,
                    newPassword = _states.value.password
                )
            )
            when (result) {
                is ApiResult.ErrorApiResult -> {
                    _states.update {
                        it.copy(resetState = Resource.Error(errorMessage = result.error.errorMessage))
                    }
                }

                is ApiResult.SuccessApiResult<Unit> -> {
                    _states.update { it.copy(resetState = Resource.Success(data = Unit)) }
                    _effects.send(
                        element = ResetPasswordEffects.ShowToast(message = "Password changed successfully")
                    )
                    _effects.send(element = ResetPasswordEffects.OnNavigateToLogin)
                }
            }
        }
    }

    private fun onBackToLogin() {
        viewModelScope.launch {
            _effects.send(element = ResetPasswordEffects.OnNavigateToLogin)
        }
    }
}
