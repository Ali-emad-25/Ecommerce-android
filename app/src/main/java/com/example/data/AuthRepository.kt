package com.example.data

import com.example.data.local.RouteSession
import com.example.data.local.SessionPreferences
import com.example.data.remote.ForgotPasswordRequest
import com.example.data.remote.ResetPasswordRequest
import com.example.data.remote.RouteAuthApi
import com.example.data.remote.SignInRequest
import com.example.data.remote.SignUpRequest
import com.example.data.remote.VerifyResetCodeRequest
import kotlinx.coroutines.flow.Flow
import org.json.JSONArray
import org.json.JSONObject
import retrofit2.Response
import java.io.IOException

sealed interface ApiResult<out T> {
    data class Success<T>(val data: T) : ApiResult<T>
    data class Error(val message: String?) : ApiResult<Nothing>
}

class AuthRepository(
    private val authApi: RouteAuthApi,
    private val sessionPreferences: SessionPreferences,
) {
    val activeSession: Flow<RouteSession?> = sessionPreferences.activeSession

    suspend fun signUp(
        fullName: String,
        mobileNumber: String,
        email: String,
        password: String,
    ): ApiResult<RouteSession> {
        return try {
            val trimmedName = fullName.trim()
            val trimmedPhone = mobileNumber.trim()
            val trimmedEmail = email.trim()

            val response = authApi.signUp(
                SignUpRequest(
                    name = trimmedName,
                    email = trimmedEmail,
                    password = password,
                    rePassword = password,
                    phone = trimmedPhone,
                ),
            )
            val body = response.body()
            if (response.isSuccessful && body?.token != null && body.user != null) {
                val session = RouteSession(
                    token = body.token,
                    name = body.user.name,
                    email = body.user.email,
                    role = body.user.role ?: "user",
                    phone = trimmedPhone,
                )
                sessionPreferences.saveSession(session)
                ApiResult.Success(session)
            } else {
                ApiResult.Error(extractApiErrorMessage(response))
            }
        } catch (_: IOException) {
            ApiResult.Error(null)
        } catch (e: Exception) {
            ApiResult.Error(e.localizedMessage)
        }
    }

    suspend fun signIn(email: String, password: String): ApiResult<RouteSession> {
        return try {
            val response = authApi.signIn(
                SignInRequest(
                    email = email.trim(),
                    password = password,
                ),
            )
            val body = response.body()
            if (response.isSuccessful && body?.token != null && body.user != null) {
                val session = RouteSession(
                    token = body.token,
                    name = body.user.name,
                    email = body.user.email,
                    role = body.user.role ?: "user",
                )
                sessionPreferences.saveSession(session)
                ApiResult.Success(session)
            } else {
                ApiResult.Error(extractApiErrorMessage(response))
            }
        } catch (_: IOException) {
            ApiResult.Error(null)
        } catch (e: Exception) {
            ApiResult.Error(e.localizedMessage)
        }
    }

    suspend fun requestPasswordResetCode(email: String): ApiResult<String?> {
        return try {
            val response = authApi.forgotPasswords(
                ForgotPasswordRequest(email = email.trim()),
            )
            if (response.isSuccessful) {
                ApiResult.Success(response.body()?.message)
            } else {
                ApiResult.Error(extractApiErrorMessage(response))
            }
        } catch (_: IOException) {
            ApiResult.Error(null)
        } catch (e: Exception) {
            ApiResult.Error(e.localizedMessage)
        }
    }

    suspend fun verifyResetCode(resetCode: String): ApiResult<Unit> {
        return try {
            val response = authApi.verifyResetCode(
                VerifyResetCodeRequest(resetCode = resetCode.trim()),
            )
            if (response.isSuccessful) {
                ApiResult.Success(Unit)
            } else {
                ApiResult.Error(extractApiErrorMessage(response))
            }
        } catch (_: IOException) {
            ApiResult.Error(null)
        } catch (e: Exception) {
            ApiResult.Error(e.localizedMessage)
        }
    }

    suspend fun resetPassword(email: String, newPassword: String): ApiResult<Unit> {
        return try {
            val response = authApi.resetPassword(
                ResetPasswordRequest(
                    email = email.trim(),
                    newPassword = newPassword,
                ),
            )
            if (response.isSuccessful) {
                ApiResult.Success(Unit)
            } else {
                ApiResult.Error(extractApiErrorMessage(response))
            }
        } catch (_: IOException) {
            ApiResult.Error(null)
        } catch (e: Exception) {
            ApiResult.Error(e.localizedMessage)
        }
    }

    suspend fun signOut() {
        sessionPreferences.clearSession()
    }

    private fun extractApiErrorMessage(response: Response<*>): String? {
        val rawError = response.errorBody()?.string()?.takeIf { it.isNotBlank() } ?: return null
        return try {
            val json = JSONObject(rawError)
            val errorsObj = json.opt("errors")
            val detailedMessage = when (errorsObj) {
                is JSONObject -> errorsObj.optString("msg").takeIf { it.isNotBlank() }
                is JSONArray -> {
                    (0 until errorsObj.length())
                        .asSequence()
                        .mapNotNull { index ->
                            errorsObj.optJSONObject(index)?.optString("msg")?.takeIf { it.isNotBlank() }
                        }
                        .firstOrNull()
                }
                else -> null
            }
            detailedMessage ?: json.optString("message").takeIf { it.isNotBlank() }
        } catch (_: Exception) {
            null
        }
    }
}
