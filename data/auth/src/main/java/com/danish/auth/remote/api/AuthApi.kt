package com.danish.auth.remote.api

import com.danish.auth.remote.dto.LoginRequestDto
import com.danish.auth.remote.dto.LoginResponseDto

interface AuthApi {
    suspend fun login(requestDto: LoginRequestDto): LoginResponseDto
}