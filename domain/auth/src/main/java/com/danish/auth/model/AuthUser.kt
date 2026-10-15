package com.danish.auth.model

data class AuthUser(
    val id:Int,
    val userName:String,
    val firstName:String,
    val lastName:String,
    val email:String,
    val image:String?=null
)