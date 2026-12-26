package com.example.ecommerceapp.ui.feature.network.api

import com.example.ecommerceapp.ui.feature.network.models.request.auth.forgot_password.ForgotPasswordRequestDto
import com.example.ecommerceapp.ui.feature.network.models.request.auth.login.LoginRequestDto
import com.example.ecommerceapp.ui.feature.network.models.request.auth.register.RegisterRequestDto
import com.example.ecommerceapp.ui.feature.network.models.request.auth.reset_password.ResetPasswordRequestDto
import com.example.ecommerceapp.ui.feature.network.models.request.auth.verify_reset_code.VerifyResetCodeRequestDto
import com.example.ecommerceapp.ui.feature.network.models.response.auth.AuthResponseDto
import com.example.ecommerceapp.ui.feature.network.models.response.auth.MessageResponseDto
import com.example.ecommerceapp.ui.feature.network.models.response.auth.VerifyTokenResponseDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.PUT

interface ApiServices {

    @POST("api/v1/auth/signin")
    suspend fun login(@Body loginRequestDto: LoginRequestDto): AuthResponseDto

    @POST("api/v1/auth/signup")
    suspend fun register(@Body registerRequestDto: RegisterRequestDto): AuthResponseDto

    @POST("api/v1/auth/forgotPasswords")
    suspend fun forgotPassword(
        @Body forgotPasswordRequestDto: ForgotPasswordRequestDto
    ): MessageResponseDto

    @POST("api/v1/auth/verifyResetCode")
    suspend fun verifyResetCode(
        @Body verifyResetCodeRequestDto: VerifyResetCodeRequestDto
    ): MessageResponseDto

    @PUT("api/v1/auth/resetPassword")
    suspend fun resetPassword(
        @Body resetPasswordRequestDto: ResetPasswordRequestDto
    ): AuthResponseDto

    @GET("api/v1/auth/verifyToken")
    suspend fun verifyToken(@Header("token") token: String): VerifyTokenResponseDto
}
