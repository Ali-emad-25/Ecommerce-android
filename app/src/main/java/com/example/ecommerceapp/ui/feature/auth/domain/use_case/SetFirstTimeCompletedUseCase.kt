package com.example.ecommerceapp.ui.feature.auth.domain.use_case

import com.example.ecommerceapp.ui.feature.auth.domain.repository.AuthRepository
import javax.inject.Inject

class SetFirstTimeCompletedUseCase @Inject constructor(val authRepository: AuthRepository) {

    suspend fun invoke() = authRepository.setFirstTimeCompleted()
}
