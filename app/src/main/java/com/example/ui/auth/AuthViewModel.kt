package com.example.ui.auth

import androidx.annotation.StringRes
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.R
import com.example.data.ApiResult
import com.example.data.AuthRepository
import com.example.data.local.RouteSession
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class SignInUiState(
    val userName: String = "",
    val password: String = "",
    val passwordVisible: Boolean = false,
    @StringRes val userNameErrorRes: Int? = null,
    @StringRes val passwordErrorRes: Int? = null,
    val formErrorMessage: String? = null,
    @StringRes val formErrorFallbackRes: Int? = null,
    @StringRes val statusMessageRes: Int? = null,
    val isLoading: Boolean = false,
)

data class SignUpUiState(
    val fullName: String = "",
    val mobileNumber: String = "",
    val email: String = "",
    val password: String = "",
    val passwordVisible: Boolean = false,
    @StringRes val fullNameErrorRes: Int? = null,
    @StringRes val mobileErrorRes: Int? = null,
    @StringRes val emailErrorRes: Int? = null,
    @StringRes val passwordErrorRes: Int? = null,
    val formErrorMessage: String? = null,
    @StringRes val formErrorFallbackRes: Int? = null,
    val isLoading: Boolean = false,
)

enum class ForgotPasswordStep {
    ENTER_EMAIL,
    VERIFY_CODE,
    NEW_PASSWORD,
}

data class ForgotPasswordUiState(
    val isVisible: Boolean = false,
    val step: ForgotPasswordStep = ForgotPasswordStep.ENTER_EMAIL,
    val email: String = "",
    val resetCode: String = "",
    val newPassword: String = "",
    val passwordVisible: Boolean = false,
    @StringRes val emailErrorRes: Int? = null,
    @StringRes val resetCodeErrorRes: Int? = null,
    @StringRes val passwordErrorRes: Int? = null,
    val formErrorMessage: String? = null,
    @StringRes val formErrorFallbackRes: Int? = null,
    val infoMessage: String? = null,
    val isSubmitting: Boolean = false,
)

sealed interface AuthNavigationEvent {
    data object NavigateToHome : AuthNavigationEvent
    data object NavigateToSignIn : AuthNavigationEvent
}

class AuthViewModel(
    private val repository: AuthRepository,
) : ViewModel() {

    private val _signInState = MutableStateFlow(SignInUiState())
    val signInState: StateFlow<SignInUiState> = _signInState.asStateFlow()

    private val _signUpState = MutableStateFlow(SignUpUiState())
    val signUpState: StateFlow<SignUpUiState> = _signUpState.asStateFlow()

    private val _forgotPasswordState = MutableStateFlow(ForgotPasswordUiState())
    val forgotPasswordState: StateFlow<ForgotPasswordUiState> = _forgotPasswordState.asStateFlow()

    private val _activeSession = MutableStateFlow<RouteSession?>(null)
    val activeSession: StateFlow<RouteSession?> = _activeSession.asStateFlow()

    private val _isSessionLoaded = MutableStateFlow(false)
    val isSessionLoaded: StateFlow<Boolean> = _isSessionLoaded.asStateFlow()

    private val _navigationEvents = MutableSharedFlow<AuthNavigationEvent>()
    val navigationEvents: SharedFlow<AuthNavigationEvent> = _navigationEvents.asSharedFlow()

    init {
        viewModelScope.launch {
            repository.activeSession.collect { session ->
                _activeSession.value = session
                _isSessionLoaded.value = true
            }
        }
    }

    fun onSignInUserNameChange(value: String) {
        _signInState.update {
            it.copy(
                userName = value,
                userNameErrorRes = null,
                formErrorMessage = null,
                formErrorFallbackRes = null,
                statusMessageRes = null,
            )
        }
    }

    fun onSignInPasswordChange(value: String) {
        _signInState.update {
            it.copy(
                password = value,
                passwordErrorRes = null,
                formErrorMessage = null,
                formErrorFallbackRes = null,
                statusMessageRes = null,
            )
        }
    }

    fun onToggleSignInPasswordVisibility() {
        _signInState.update { it.copy(passwordVisible = !it.passwordVisible) }
    }

    fun submitSignIn() {
        val current = _signInState.value
        val emailErr = when {
            current.userName.isBlank() -> R.string.error_user_name_required
            !isValidEmail(current.userName) -> R.string.error_email_invalid
            else -> null
        }
        val passErr = if (current.password.length < 6) R.string.error_password_too_short else null

        if (emailErr != null || passErr != null) {
            _signInState.update {
                it.copy(
                    userNameErrorRes = emailErr,
                    passwordErrorRes = passErr,
                    formErrorMessage = null,
                    formErrorFallbackRes = null,
                )
            }
            return
        }

        viewModelScope.launch {
            _signInState.update {
                it.copy(isLoading = true, formErrorMessage = null, formErrorFallbackRes = null)
            }
            when (val result = repository.signIn(current.userName, current.password)) {
                is ApiResult.Success -> {
                    _signInState.value = SignInUiState()
                    _navigationEvents.emit(AuthNavigationEvent.NavigateToHome)
                }
                is ApiResult.Error -> {
                    _signInState.update {
                        it.copy(
                            isLoading = false,
                            formErrorMessage = result.message,
                            formErrorFallbackRes = if (result.message == null) {
                                R.string.error_network_unavailable
                            } else {
                                null
                            },
                        )
                    }
                }
            }
        }
    }

    fun onSignUpFullNameChange(value: String) {
        _signUpState.update {
            it.copy(
                fullName = value,
                fullNameErrorRes = null,
                formErrorMessage = null,
                formErrorFallbackRes = null,
            )
        }
    }

    fun onSignUpMobileChange(value: String) {
        val filtered = value.filter { it.isDigit() || it == '+' || it == ' ' || it == '-' }
        _signUpState.update {
            it.copy(
                mobileNumber = filtered,
                mobileErrorRes = null,
                formErrorMessage = null,
                formErrorFallbackRes = null,
            )
        }
    }

    fun onSignUpEmailChange(value: String) {
        _signUpState.update {
            it.copy(
                email = value,
                emailErrorRes = null,
                formErrorMessage = null,
                formErrorFallbackRes = null,
            )
        }
    }

    fun onSignUpPasswordChange(value: String) {
        _signUpState.update {
            it.copy(
                password = value,
                passwordErrorRes = null,
                formErrorMessage = null,
                formErrorFallbackRes = null,
            )
        }
    }

    fun onToggleSignUpPasswordVisibility() {
        _signUpState.update { it.copy(passwordVisible = !it.passwordVisible) }
    }

    fun submitSignUp() {
        val current = _signUpState.value
        val nameErr = if (current.fullName.trim().length < 3) R.string.error_full_name_required else null
        val digitCount = current.mobileNumber.count { it.isDigit() }
        val mobileErr = if (digitCount < 10) R.string.error_mobile_invalid else null
        val emailErr = if (!isValidEmail(current.email)) R.string.error_email_invalid else null
        val passErr = if (current.password.length < 6) R.string.error_password_too_short else null

        if (nameErr != null || mobileErr != null || emailErr != null || passErr != null) {
            _signUpState.update {
                it.copy(
                    fullNameErrorRes = nameErr,
                    mobileErrorRes = mobileErr,
                    emailErrorRes = emailErr,
                    passwordErrorRes = passErr,
                    formErrorMessage = null,
                    formErrorFallbackRes = null,
                )
            }
            return
        }

        viewModelScope.launch {
            _signUpState.update {
                it.copy(isLoading = true, formErrorMessage = null, formErrorFallbackRes = null)
            }
            when (
                val result = repository.signUp(
                    fullName = current.fullName,
                    mobileNumber = current.mobileNumber,
                    email = current.email,
                    password = current.password,
                )
            ) {
                is ApiResult.Success -> {
                    _signUpState.value = SignUpUiState()
                    _navigationEvents.emit(AuthNavigationEvent.NavigateToHome)
                }
                is ApiResult.Error -> {
                    _signUpState.update {
                        it.copy(
                            isLoading = false,
                            formErrorMessage = result.message,
                            formErrorFallbackRes = if (result.message == null) {
                                R.string.error_network_unavailable
                            } else {
                                null
                            },
                        )
                    }
                }
            }
        }
    }

    fun openForgotPassword() {
        val prefilledEmail = _signInState.value.userName.takeIf { it.contains("@") }.orEmpty()
        _forgotPasswordState.value = ForgotPasswordUiState(
            isVisible = true,
            step = ForgotPasswordStep.ENTER_EMAIL,
            email = prefilledEmail,
        )
    }

    fun dismissForgotPassword() {
        _forgotPasswordState.value = ForgotPasswordUiState()
    }

    fun onForgotPasswordEmailChange(value: String) {
        _forgotPasswordState.update {
            it.copy(
                email = value,
                emailErrorRes = null,
                formErrorMessage = null,
                formErrorFallbackRes = null,
            )
        }
    }

    fun onForgotPasswordCodeChange(value: String) {
        val digitsOnly = value.filter { it.isDigit() }.take(6)
        _forgotPasswordState.update {
            it.copy(
                resetCode = digitsOnly,
                resetCodeErrorRes = null,
                formErrorMessage = null,
                formErrorFallbackRes = null,
            )
        }
    }

    fun onForgotPasswordNewPasswordChange(value: String) {
        _forgotPasswordState.update {
            it.copy(
                newPassword = value,
                passwordErrorRes = null,
                formErrorMessage = null,
                formErrorFallbackRes = null,
            )
        }
    }

    fun onToggleForgotPasswordVisibility() {
        _forgotPasswordState.update { it.copy(passwordVisible = !it.passwordVisible) }
    }

    fun submitForgotPasswordStep() {
        val current = _forgotPasswordState.value
        when (current.step) {
            ForgotPasswordStep.ENTER_EMAIL -> {
                if (!isValidEmail(current.email)) {
                    _forgotPasswordState.update { it.copy(emailErrorRes = R.string.error_email_invalid) }
                    return
                }
                viewModelScope.launch {
                    _forgotPasswordState.update {
                        it.copy(isSubmitting = true, formErrorMessage = null, formErrorFallbackRes = null)
                    }
                    when (val result = repository.requestPasswordResetCode(current.email)) {
                        is ApiResult.Success -> {
                            _forgotPasswordState.update {
                                it.copy(
                                    isSubmitting = false,
                                    step = ForgotPasswordStep.VERIFY_CODE,
                                    infoMessage = result.data,
                                )
                            }
                        }
                        is ApiResult.Error -> {
                            _forgotPasswordState.update {
                                it.copy(
                                    isSubmitting = false,
                                    formErrorMessage = result.message,
                                    formErrorFallbackRes = if (result.message == null) {
                                        R.string.error_network_unavailable
                                    } else {
                                        null
                                    },
                                )
                            }
                        }
                    }
                }
            }

            ForgotPasswordStep.VERIFY_CODE -> {
                if (current.resetCode.length < 4) {
                    _forgotPasswordState.update {
                        it.copy(resetCodeErrorRes = R.string.error_reset_code_required)
                    }
                    return
                }
                viewModelScope.launch {
                    _forgotPasswordState.update {
                        it.copy(isSubmitting = true, formErrorMessage = null, formErrorFallbackRes = null)
                    }
                    when (val result = repository.verifyResetCode(current.resetCode)) {
                        is ApiResult.Success -> {
                            _forgotPasswordState.update {
                                it.copy(
                                    isSubmitting = false,
                                    step = ForgotPasswordStep.NEW_PASSWORD,
                                    infoMessage = null,
                                )
                            }
                        }
                        is ApiResult.Error -> {
                            _forgotPasswordState.update {
                                it.copy(
                                    isSubmitting = false,
                                    formErrorMessage = result.message,
                                    formErrorFallbackRes = if (result.message == null) {
                                        R.string.error_network_unavailable
                                    } else {
                                        null
                                    },
                                )
                            }
                        }
                    }
                }
            }

            ForgotPasswordStep.NEW_PASSWORD -> {
                if (current.newPassword.length < 6) {
                    _forgotPasswordState.update {
                        it.copy(passwordErrorRes = R.string.error_password_too_short)
                    }
                    return
                }
                viewModelScope.launch {
                    _forgotPasswordState.update {
                        it.copy(isSubmitting = true, formErrorMessage = null, formErrorFallbackRes = null)
                    }
                    when (val result = repository.resetPassword(current.email, current.newPassword)) {
                        is ApiResult.Success -> {
                            _forgotPasswordState.value = ForgotPasswordUiState()
                            _signInState.update {
                                it.copy(
                                    userName = current.email.trim(),
                                    password = "",
                                    formErrorMessage = null,
                                    formErrorFallbackRes = null,
                                    statusMessageRes = R.string.msg_password_updated,
                                )
                            }
                        }
                        is ApiResult.Error -> {
                            _forgotPasswordState.update {
                                it.copy(
                                    isSubmitting = false,
                                    formErrorMessage = result.message,
                                    formErrorFallbackRes = if (result.message == null) {
                                        R.string.error_network_unavailable
                                    } else {
                                        null
                                    },
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    fun signOut() {
        viewModelScope.launch {
            repository.signOut()
            _navigationEvents.emit(AuthNavigationEvent.NavigateToSignIn)
        }
    }

    private fun isValidEmail(raw: String): Boolean {
        val trimmed = raw.trim()
        val atIndex = trimmed.indexOf('@')
        val dotIndex = trimmed.lastIndexOf('.')
        return atIndex > 0 && dotIndex > atIndex + 1 && dotIndex < trimmed.length - 1
    }

    class Factory(private val repository: AuthRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return AuthViewModel(repository) as T
        }
    }
}
