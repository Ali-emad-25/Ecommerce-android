package com.example.ecommerceapp.ui.feature.network.utilty

import com.example.ecommerceapp.ui.core.errors.AppErrors

sealed interface ApiResult<out T> {

    data class SuccessApiResult<T>(val data: T) : ApiResult<T>

    data class ErrorApiResult(val error: AppErrors) : ApiResult<Nothing>
}
