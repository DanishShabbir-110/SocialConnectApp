package com.danish.auth.repository

import com.danish.auth.model.AuthSession
import com.danish.auth.model.AuthTokens
import com.danish.auth.model.AuthUser

interface AuthRepository {
    suspend fun login(username:String,password:String): AuthSession
//    suspend fun getCurrentUser(): AuthUser
//    suspend fun refreshToken(): AuthTokens
    suspend fun logout()
}