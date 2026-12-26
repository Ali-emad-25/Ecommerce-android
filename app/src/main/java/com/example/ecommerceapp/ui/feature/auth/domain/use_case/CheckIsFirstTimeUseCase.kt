package com.example.ecommerceapp.ui.feature.auth.domain.use_case

import com.example.ecommerceapp.ui.feature.auth.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CheckIsFirstTimeUseCase @Inject constructor(
    val authRepository: AuthRepository
) {

    fun invoke(): Flow<Boolean> = authRepository.isFirstTimeFlow
}
