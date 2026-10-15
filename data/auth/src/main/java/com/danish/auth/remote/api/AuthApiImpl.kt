package com.danish.auth.remote.api

import com.danish.auth.remote.dto.LoginRequestDto
import com.danish.auth.remote.dto.LoginResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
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

    private companion object {
        const val LOGIN_ENDPOINT = "auth/login"
    }
}