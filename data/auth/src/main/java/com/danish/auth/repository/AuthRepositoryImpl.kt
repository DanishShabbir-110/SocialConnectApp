package com.danish.auth.repository

import com.danish.auth.model.AuthSession
import com.danish.auth.remote.api.AuthApi
import com.danish.auth.remote.dto.LoginRequestDto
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
                val session=result.data
                sessionStorage.saveTokens(session.accessToken,session.refreshToken)
                session
            }

            is ApiResult.Error -> throw AuthRequestException(
                message = result.message,
                statusCode = result.code
            )
        }
    }

    override suspend fun logout() {
        sessionStorage.clearTokens()
    }
}