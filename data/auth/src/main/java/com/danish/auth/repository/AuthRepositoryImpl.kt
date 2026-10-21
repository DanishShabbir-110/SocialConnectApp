package com.danish.auth.repository

import com.danish.auth.model.AuthSession
import com.danish.auth.model.AuthTokens
import com.danish.auth.model.AuthUser
import com.danish.auth.remote.api.AuthApi
import com.danish.auth.remote.dto.LoginRequestDto
import com.danish.auth.remote.dto.RefreshTokenRequestDto
import com.danish.auth.remote.dto.toDomain
import com.danish.datastore.core.SessionStorage
import com.danish.network.ApiResult
import com.danish.network.safeApiCall

class AuthRepositoryImpl(
    private val authApi: AuthApi,
    private val sessionStorage: SessionStorage
) : AuthRepository {
    override suspend fun login(
        username: String,
        password: String
    ): AuthSession {
        val result = safeApiCall {
            val request = LoginRequestDto(username, password)
            authApi.login(request).toDomain()
        }
        return when (result) {
            is ApiResult.Success -> {
                val session = result.data
                sessionStorage.saveTokens(session.accessToken, session.refreshToken)
                session
            }

            is ApiResult.Error -> {
                val errorMessage = when (result.code) {
                    400, 401 -> "Incorrect username or password"
                    429 -> "Too many login attempts. Please try again later"
                    in 500..599 -> "Server error. Please try again later"
                    else -> result.message.ifBlank {
                        "Login failed. Please try again"
                    }
                }

                throw AuthRequestException(
                    message = errorMessage,
                    statusCode = result.code
                )
            }
        }
    }

    override suspend fun getCurrentUser(): AuthUser {
        val accessToken = sessionStorage.getAccessToken()
            ?: throw AuthRequestException(message = "User is not logged in")
        val result = safeApiCall {
            authApi.getCurrentUser(accessToken = accessToken).toDomain()
        }
        return when (result) {
            is ApiResult.Error -> throw AuthRequestException(
                message = result.message,
                statusCode = result.code
            )

            is ApiResult.Success -> result.data
        }
    }

    override suspend fun refreshToken(): AuthTokens {
        val savedRefreshToken = sessionStorage.getRefreshToken() ?: throw AuthRequestException(
            message = "Refresh token not found"
        )
        val result = safeApiCall {
            authApi.refreshToken(RefreshTokenRequestDto(refreshToken = savedRefreshToken))
        }
        return when (result) {
            is ApiResult.Error -> throw AuthRequestException(
                message = result.message,
                statusCode = result.code
            )

            is ApiResult.Success -> {
                val response = result.data
                sessionStorage.saveTokens(
                    accessToken = response.accessToken,
                    refreshToken = response.refreshToken
                )
                AuthTokens(
                    accessToken = response.accessToken,
                    refreshToken = response.refreshToken
                )
            }
        }
    }

    override suspend fun logout() {
        sessionStorage.clearTokens()
    }
}