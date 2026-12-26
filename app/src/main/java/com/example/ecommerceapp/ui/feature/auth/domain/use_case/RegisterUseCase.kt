package com.example.ecommerceapp.ui.feature.auth.domain.use_case

import com.example.ecommerceapp.ui.feature.auth.domain.entity.register.RegisterRequest
import com.example.ecommerceapp.ui.feature.auth.domain.repository.AuthRepository
import com.example.ecommerceapp.ui.feature.network.utilty.ApiResult
import javax.inject.Inject

class RegisterUseCase @Inject constructor(val authRepository: AuthRepository) {

    suspend fun invoke(registerRequest: RegisterRequest): ApiResult<Unit> =
        authRepository.register(registerRequest)
}
