package com.example.ecommerceapp.ui.feature.auth.data.mappers

import com.example.ecommerceapp.ui.feature.auth.domain.entity.login.LoginRequest
import com.example.ecommerceapp.ui.feature.network.models.request.auth.login.LoginRequestDto

fun LoginRequest.toLoginRequestDto(): LoginRequestDto {
    return LoginRequestDto(
        email = email,
        password = password
    )
}
