package com.example.ecommerceapp.ui.feature.auth.domain.repository

import com.example.ecommerceapp.ui.feature.auth.domain.entity.forgot_password.ForgotPasswordRequest
import com.example.ecommerceapp.ui.feature.auth.domain.entity.login.LoginRequest
import com.example.ecommerceapp.ui.feature.auth.domain.entity.register.RegisterRequest
import com.example.ecommerceapp.ui.feature.auth.domain.entity.reset_password.ResetPasswordRequest
import com.example.ecommerceapp.ui.feature.auth.domain.entity.verify_reset_code.VerifyResetCodeRequest
import com.example.ecommerceapp.ui.feature.network.utilty.ApiResult
import kotlinx.coroutines.flow.Flow

interface AuthRepository {

    suspend fun login(loginRequest: LoginRequest): ApiResult<Unit>

    suspend fun register(registerRequest: RegisterRequest): ApiResult<Unit>

    suspend fun forgotPassword(forgotPasswordRequest: ForgotPasswordRequest): ApiResult<Unit>

    suspend fun verifyResetCode(verifyResetCodeRequest: VerifyResetCodeRequest): ApiResult<Unit>

    suspend fun resetPassword(resetPasswordRequest: ResetPasswordRequest): ApiResult<Unit>

    val tokenFlow: Flow<String?>

    val isFirstTimeFlow: Flow<Boolean>

    suspend fun saveToken(token: String)

    suspend fun removeToken()

    suspend fun setFirstTimeCompleted()
}
