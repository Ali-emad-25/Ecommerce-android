package com.example.ecommerceapp.ui.feature.auth.domain.use_case

import com.example.ecommerceapp.ui.feature.auth.domain.entity.verify_reset_code.VerifyResetCodeRequest
import com.example.ecommerceapp.ui.feature.auth.domain.repository.AuthRepository
import com.example.ecommerceapp.ui.feature.network.utilty.ApiResult
import javax.inject.Inject

class VerifyResetCodeUseCase @Inject constructor(val authRepository: AuthRepository) {

    suspend fun invoke(verifyResetCodeRequest: VerifyResetCodeRequest): ApiResult<Unit> =
        authRepository.verifyResetCode(verifyResetCodeRequest)
}
