package com.example.ecommerceapp.ui.feature.network.utilty

import com.example.ecommerceapp.ui.core.errors.AppErrors
import com.example.ecommerceapp.ui.feature.network.models.response.error.CustomResponseError
import com.google.gson.Gson
import java.io.IOException
import retrofit2.HttpException

suspend fun <T> safeApiCall(apiCall: suspend () -> T): ApiResult<T> {
    return try {
        ApiResult.SuccessApiResult(data = apiCall())
    } catch (e: IOException) {
        ApiResult.ErrorApiResult(error = AppErrors.NetworkError())
    } catch (e: HttpException) {
        val json = runCatching { e.response()?.errorBody()?.string() }.getOrNull()
        val error = runCatching { Gson().fromJson(json, CustomResponseError::class.java) }.getOrNull()
        ApiResult.ErrorApiResult(
            error = AppErrors.ServerError(message = error?.userMessage() ?: "Something went wrong")
        )
    } catch (e: Throwable) {
        ApiResult.ErrorApiResult(error = AppErrors.UnknownError(message = e.localizedMessage ?: "Something went wrong"))
    }
}
