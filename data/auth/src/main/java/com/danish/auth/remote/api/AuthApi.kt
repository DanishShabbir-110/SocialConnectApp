package com.danish.auth.remote.api

import com.danish.auth.remote.dto.CurrentUserResponseDto
import com.danish.auth.remote.dto.LoginRequestDto
import com.danish.auth.remote.dto.LoginResponseDto
import com.danish.auth.remote.dto.RefreshTokenRequestDto
import com.danish.auth.remote.dto.RefreshTokenResponseDto

interface AuthApi {
    suspend fun login(requestDto: LoginRequestDto): LoginResponseDto
    suspend fun getCurrentUser(accessToken: String): CurrentUserResponseDto
    suspend fun refreshToken(request: RefreshTokenRequestDto): RefreshTokenResponseDto
}