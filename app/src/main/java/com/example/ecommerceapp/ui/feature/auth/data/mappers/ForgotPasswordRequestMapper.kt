package com.example.ecommerceapp.ui.feature.auth.data.mappers

import com.example.ecommerceapp.ui.feature.auth.domain.entity.forgot_password.ForgotPasswordRequest
import com.example.ecommerceapp.ui.feature.network.models.request.auth.forgot_password.ForgotPasswordRequestDto

fun ForgotPasswordRequest.toForgotPasswordRequestDto(): ForgotPasswordRequestDto {
    return ForgotPasswordRequestDto(email = email)
}
