package com.example.ecommerceapp.ui.feature.auth.domain.use_case

import com.example.ecommerceapp.ui.feature.auth.domain.entity.forgot_password.ForgotPasswordRequest
import com.example.ecommerceapp.ui.feature.auth.domain.repository.AuthRepository
import com.example.ecommerceapp.ui.feature.network.utilty.ApiResult
import javax.inject.Inject

class ForgotPasswordUseCase @Inject constructor(val authRepository: AuthRepository) {

    suspend fun invoke(forgotPasswordRequest: ForgotPasswordRequest): ApiResult<Unit> =
        authRepository.forgotPassword(forgotPasswordRequest)
}
