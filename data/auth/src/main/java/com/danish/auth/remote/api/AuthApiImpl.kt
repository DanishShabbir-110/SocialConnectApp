package com.danish.auth.remote.api

import com.danish.auth.remote.dto.CurrentUserResponseDto
import com.danish.auth.remote.dto.LoginRequestDto
import com.danish.auth.remote.dto.LoginResponseDto
import com.danish.auth.remote.dto.RefreshTokenRequestDto
import com.danish.auth.remote.dto.RefreshTokenResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.bearerAuth
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class AuthApiImpl(private val client: HttpClient) : AuthApi {
    override suspend fun login(requestDto: LoginRequestDto): LoginResponseDto {
        return client.post(LOGIN_ENDPOINT) {
            contentType(ContentType.Application.Json)
            setBody(requestDto)
        }.body()
    }

    override suspend fun getCurrentUser(accessToken: String): CurrentUserResponseDto {
        return client.get(CURRENT_USER_ENDPOINT){
            bearerAuth(accessToken)
        }.body()
    }

    override suspend fun refreshToken(request: RefreshTokenRequestDto): RefreshTokenResponseDto {
        return client.get(REFRESH_TOKEN_ENDPOINT){
            contentType(ContentType.Application.Json)
            setBody(request)
        }.body()
    }

    private companion object {
        const val LOGIN_ENDPOINT = "auth/login"
        const val CURRENT_USER_ENDPOINT = "auth/me"
        const val REFRESH_TOKEN_ENDPOINT = "auth/refresh"
    }
}