package com.example.ecommerceapp.ui.feature.auth.data.data_source.remote

import com.example.ecommerceapp.ui.feature.network.models.request.auth.forgot_password.ForgotPasswordRequestDto
import com.example.ecommerceapp.ui.feature.network.models.request.auth.login.LoginRequestDto
import com.example.ecommerceapp.ui.feature.network.models.request.auth.register.RegisterRequestDto
import com.example.ecommerceapp.ui.feature.network.models.request.auth.reset_password.ResetPasswordRequestDto
import com.example.ecommerceapp.ui.feature.network.models.request.auth.verify_reset_code.VerifyResetCodeRequestDto
import com.example.ecommerceapp.ui.feature.network.models.response.auth.AuthResponseDto
import com.example.ecommerceapp.ui.feature.network.models.response.auth.MessageResponseDto
import com.example.ecommerceapp.ui.feature.network.utilty.ApiResult

interface AuthRemoteDataSource {

    suspend fun login(loginRequestDto: LoginRequestDto): ApiResult<AuthResponseDto>

    suspend fun register(registerRequestDto: RegisterRequestDto): ApiResult<AuthResponseDto>

    suspend fun forgotPassword(
        forgotPasswordRequestDto: ForgotPasswordRequestDto
    ): ApiResult<MessageResponseDto>

    suspend fun verifyResetCode(
        verifyResetCodeRequestDto: VerifyResetCodeRequestDto
    ): ApiResult<MessageResponseDto>

    suspend fun resetPassword(
        resetPasswordRequestDto: ResetPasswordRequestDto
    ): ApiResult<AuthResponseDto>
}
