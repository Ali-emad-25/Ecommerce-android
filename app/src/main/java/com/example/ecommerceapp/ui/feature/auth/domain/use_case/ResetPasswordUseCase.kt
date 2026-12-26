package com.example.ecommerceapp.ui.feature.auth.domain.use_case

import com.example.ecommerceapp.ui.feature.auth.domain.entity.reset_password.ResetPasswordRequest
import com.example.ecommerceapp.ui.feature.auth.domain.repository.AuthRepository
import com.example.ecommerceapp.ui.feature.network.utilty.ApiResult
import javax.inject.Inject

class ResetPasswordUseCase @Inject constructor(val authRepository: AuthRepository) {

    suspend fun invoke(resetPasswordRequest: ResetPasswordRequest): ApiResult<Unit> =
        authRepository.resetPassword(resetPasswordRequest)
}
