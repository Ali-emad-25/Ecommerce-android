package com.example.ecommerceapp.ui.feature.auth.data.mappers

import com.example.ecommerceapp.ui.feature.auth.domain.entity.verify_reset_code.VerifyResetCodeRequest
import com.example.ecommerceapp.ui.feature.network.models.request.auth.verify_reset_code.VerifyResetCodeRequestDto

fun VerifyResetCodeRequest.toVerifyResetCodeRequestDto(): VerifyResetCodeRequestDto {
    return VerifyResetCodeRequestDto(resetCode = resetCode)
}
