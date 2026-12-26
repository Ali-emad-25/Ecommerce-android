package com.example.ecommerceapp.ui.feature.auth.domain.use_case

import com.example.ecommerceapp.ui.feature.auth.domain.entity.login.LoginRequest
import com.example.ecommerceapp.ui.feature.auth.domain.repository.AuthRepository
import com.example.ecommerceapp.ui.feature.network.utilty.ApiResult
import javax.inject.Inject

class LoginUseCase @Inject constructor(val authRepository: AuthRepository) {

    suspend fun invoke(loginRequest: LoginRequest): ApiResult<Unit> =
        authRepository.login(loginRequest)
}
