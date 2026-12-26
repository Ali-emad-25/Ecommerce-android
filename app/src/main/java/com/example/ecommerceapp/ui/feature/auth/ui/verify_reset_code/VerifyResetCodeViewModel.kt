package com.example.ecommerceapp.ui.feature.auth.ui.verify_reset_code

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecommerceapp.ui.feature.auth.domain.entity.verify_reset_code.VerifyResetCodeRequest
import com.example.ecommerceapp.ui.feature.auth.domain.use_case.VerifyResetCodeUseCase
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

data class VerifyResetCodeStates(
    val code: String = "",
    val verifyState: Resource<Unit> = Resource.Initial
)

sealed interface VerifyResetCodeIntent {
    data class CodeChanged(val code: String) : VerifyResetCodeIntent
    data object OnVerifyClicked : VerifyResetCodeIntent
    data object OnBackToLoginClicked : VerifyResetCodeIntent
}

sealed interface VerifyResetCodeEffects {
    data class ShowToast(val message: String) : VerifyResetCodeEffects
    data class OnNavigateToResetPassword(val email: String) : VerifyResetCodeEffects
    data object OnNavigateToLogin : VerifyResetCodeEffects
}

@HiltViewModel
class VerifyResetCodeViewModel @Inject constructor(
    val verifyResetCodeUseCase: VerifyResetCodeUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    private val email: String = savedStateHandle.get<String>("email").orEmpty()

    private val _states: MutableStateFlow<VerifyResetCodeStates> =
        MutableStateFlow(value = VerifyResetCodeStates())
    val states: StateFlow<VerifyResetCodeStates> = _states.asStateFlow()

    private val _effects: Channel<VerifyResetCodeEffects> = Channel()
    val effects = _effects.receiveAsFlow()

    fun onIntent(intent: VerifyResetCodeIntent) {
        when (intent) {
            is VerifyResetCodeIntent.CodeChanged -> changeCode(code = intent.code)
            VerifyResetCodeIntent.OnVerifyClicked -> verifyCode()
            VerifyResetCodeIntent.OnBackToLoginClicked -> onBackToLogin()
        }
    }

    private fun changeCode(code: String) {
        _states.update { it.copy(code = code, verifyState = Resource.Initial) }
    }

    private fun verifyCode() {
        _states.update { it.copy(verifyState = Resource.Loading) }
        viewModelScope.launch {
            val result = verifyResetCodeUseCase.invoke(
                verifyResetCodeRequest = VerifyResetCodeRequest(resetCode = _states.value.code.trim())
            )
            when (result) {
                is ApiResult.ErrorApiResult -> {
                    _states.update {
                        it.copy(verifyState = Resource.Error(errorMessage = result.error.errorMessage))
                    }
                }

                is ApiResult.SuccessApiResult<Unit> -> {
                    _states.update { it.copy(verifyState = Resource.Success(data = Unit)) }
                    _effects.send(element = VerifyResetCodeEffects.OnNavigateToResetPassword(email = email))
                }
            }
        }
    }

    private fun onBackToLogin() {
        viewModelScope.launch {
            _effects.send(element = VerifyResetCodeEffects.OnNavigateToLogin)
        }
    }
}
