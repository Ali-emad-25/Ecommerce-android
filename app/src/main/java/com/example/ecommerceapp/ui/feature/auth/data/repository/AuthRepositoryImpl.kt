package com.example.ecommerceapp.ui.feature.auth.data.repository

import com.example.ecommerceapp.ui.core.errors.AppErrors
import com.example.ecommerceapp.ui.feature.auth.data.data_source.local.AuthLocalDataSource
import com.example.ecommerceapp.ui.feature.auth.data.data_source.remote.AuthRemoteDataSource
import com.example.ecommerceapp.ui.feature.auth.data.mappers.toForgotPasswordRequestDto
import com.example.ecommerceapp.ui.feature.auth.data.mappers.toLoginRequestDto
import com.example.ecommerceapp.ui.feature.auth.data.mappers.toRegisterRequestDto
import com.example.ecommerceapp.ui.feature.auth.data.mappers.toResetPasswordRequestDto
import com.example.ecommerceapp.ui.feature.auth.data.mappers.toVerifyResetCodeRequestDto
import com.example.ecommerceapp.ui.feature.auth.domain.entity.forgot_password.ForgotPasswordRequest
import com.example.ecommerceapp.ui.feature.auth.domain.entity.login.LoginRequest
import com.example.ecommerceapp.ui.feature.auth.domain.entity.register.RegisterRequest
import com.example.ecommerceapp.ui.feature.auth.domain.entity.reset_password.ResetPasswordRequest
import com.example.ecommerceapp.ui.feature.auth.domain.entity.verify_reset_code.VerifyResetCodeRequest
import com.example.ecommerceapp.ui.feature.auth.domain.repository.AuthRepository
import com.example.ecommerceapp.ui.feature.network.models.response.auth.AuthResponseDto
import com.example.ecommerceapp.ui.feature.network.utilty.ApiResult
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    val authRemoteDataSource: AuthRemoteDataSource,
    val authLocalDataSource: AuthLocalDataSource
) : AuthRepository {

    override suspend fun login(loginRequest: LoginRequest): ApiResult<Unit> {
        return when (val result = authRemoteDataSource.login(loginRequestDto = loginRequest.toLoginRequestDto())) {
            is ApiResult.ErrorApiResult ->
                ApiResult.ErrorApiResult(error = AppErrors.ServerError(message = result.error.errorMessage))

            is ApiResult.SuccessApiResult<AuthResponseDto> -> {
                result.data.token?.let { token -> authLocalDataSource.saveToken(token) }
                ApiResult.SuccessApiResult(data = Unit)
            }
        }
    }

    override suspend fun register(registerRequest: RegisterRequest): ApiResult<Unit> {
        return when (val result = authRemoteDataSource.register(registerRequestDto = registerRequest.toRegisterRequestDto())) {
            is ApiResult.ErrorApiResult ->
                ApiResult.ErrorApiResult(error = AppErrors.ServerError(message = result.error.errorMessage))

            is ApiResult.SuccessApiResult<AuthResponseDto> -> {
                result.data.token?.let { token -> authLocalDataSource.saveToken(token) }
                ApiResult.SuccessApiResult(data = Unit)
            }
        }
    }

    override suspend fun forgotPassword(forgotPasswordRequest: ForgotPasswordRequest): ApiResult<Unit> {
        return when (val result = authRemoteDataSource.forgotPassword(forgotPasswordRequest.toForgotPasswordRequestDto())) {
            is ApiResult.ErrorApiResult ->
                ApiResult.ErrorApiResult(error = AppErrors.ServerError(message = result.error.errorMessage))

            is ApiResult.SuccessApiResult<*> ->
                ApiResult.SuccessApiResult(data = Unit)
        }
    }

    override suspend fun verifyResetCode(verifyResetCodeRequest: VerifyResetCodeRequest): ApiResult<Unit> {
        return when (val result = authRemoteDataSource.verifyResetCode(verifyResetCodeRequest.toVerifyResetCodeRequestDto())) {
            is ApiResult.ErrorApiResult ->
                ApiResult.ErrorApiResult(error = AppErrors.ServerError(message = result.error.errorMessage))

            is ApiResult.SuccessApiResult<*> ->
                ApiResult.SuccessApiResult(data = Unit)
        }
    }

    override suspend fun resetPassword(resetPasswordRequest: ResetPasswordRequest): ApiResult<Unit> {
        return when (val result = authRemoteDataSource.resetPassword(resetPasswordRequest.toResetPasswordRequestDto())) {
            is ApiResult.ErrorApiResult ->
                ApiResult.ErrorApiResult(error = AppErrors.ServerError(message = result.error.errorMessage))

            is ApiResult.SuccessApiResult<AuthResponseDto> -> {
                result.data.token?.let { token -> authLocalDataSource.saveToken(token) }
                ApiResult.SuccessApiResult(data = Unit)
            }
        }
    }

    override val tokenFlow: Flow<String?>
        get() = authLocalDataSource.tokenFlow

    override val isFirstTimeFlow: Flow<Boolean>
        get() = authLocalDataSource.isFirstTime

    override suspend fun saveToken(token: String) = authLocalDataSource.saveToken(token)

    override suspend fun removeToken() = authLocalDataSource.removeToken()

    override suspend fun setFirstTimeCompleted() = authLocalDataSource.setFirstTimeCompleted()
}
