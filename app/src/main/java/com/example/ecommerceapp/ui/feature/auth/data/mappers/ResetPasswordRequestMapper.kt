package com.example.ecommerceapp.ui.feature.auth.data.mappers

import com.example.ecommerceapp.ui.feature.auth.domain.entity.reset_password.ResetPasswordRequest
import com.example.ecommerceapp.ui.feature.network.models.request.auth.reset_password.ResetPasswordRequestDto

fun ResetPasswordRequest.toResetPasswordRequestDto(): ResetPasswordRequestDto {
    return ResetPasswordRequestDto(
        email = email,
        newPassword = newPassword
    )
}
