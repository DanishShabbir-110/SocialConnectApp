package com.danish.auth.repository

class AuthRequestException(
    message: String,
    val statusCode: Int? = null
) : Exception(message)