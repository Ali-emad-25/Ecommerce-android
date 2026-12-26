package com.example.ecommerceapp.ui.feature.auth.data.data_source.remote

import com.example.ecommerceapp.ui.feature.network.api.ApiServices
import com.example.ecommerceapp.ui.feature.network.models.request.auth.forgot_password.ForgotPasswordRequestDto
import com.example.ecommerceapp.ui.feature.network.models.request.auth.login.LoginRequestDto
import com.example.ecommerceapp.ui.feature.network.models.request.auth.register.RegisterRequestDto
import com.example.ecommerceapp.ui.feature.network.models.request.auth.reset_password.ResetPasswordRequestDto
import com.example.ecommerceapp.ui.feature.network.models.request.auth.verify_reset_code.VerifyResetCodeRequestDto
import com.example.ecommerceapp.ui.feature.network.models.response.auth.AuthResponseDto
import com.example.ecommerceapp.ui.feature.network.models.response.auth.MessageResponseDto
import com.example.ecommerceapp.ui.feature.network.utilty.ApiResult
import com.example.ecommerceapp.ui.feature.network.utilty.safeApiCall
import javax.inject.Inject

class AuthRemoteDataSourceImpl @Inject constructor(
    private val apiServices: ApiServices
) : AuthRemoteDataSource {

    override suspend fun login(loginRequestDto: LoginRequestDto): ApiResult<AuthResponseDto> =
        safeApiCall { apiServices.login(loginRequestDto) }

    override suspend fun register(registerRequestDto: RegisterRequestDto): ApiResult<AuthResponseDto> =
        safeApiCall { apiServices.register(registerRequestDto) }

    override suspend fun forgotPassword(
        forgotPasswordRequestDto: ForgotPasswordRequestDto
    ): ApiResult<MessageResponseDto> =
        safeApiCall { apiServices.forgotPassword(forgotPasswordRequestDto) }

    override suspend fun verifyResetCode(
        verifyResetCodeRequestDto: VerifyResetCodeRequestDto
    ): ApiResult<MessageResponseDto> =
        safeApiCall { apiServices.verifyResetCode(verifyResetCodeRequestDto) }

    override suspend fun resetPassword(
        resetPasswordRequestDto: ResetPasswordRequestDto
    ): ApiResult<AuthResponseDto> =
        safeApiCall { apiServices.resetPassword(resetPasswordRequestDto) }
}
