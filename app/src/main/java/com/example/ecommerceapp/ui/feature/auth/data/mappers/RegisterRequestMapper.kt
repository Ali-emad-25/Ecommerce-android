package com.example.ecommerceapp.ui.feature.auth.data.mappers

import com.example.ecommerceapp.ui.feature.auth.domain.entity.register.RegisterRequest
import com.example.ecommerceapp.ui.feature.network.models.request.auth.register.RegisterRequestDto

fun RegisterRequest.toRegisterRequestDto(): RegisterRequestDto {
    return RegisterRequestDto(
        name = name,
        email = email,
        password = password,
        rePassword = rePassword,
        phone = phone
    )
}
