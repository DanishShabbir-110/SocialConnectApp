package com.danish.domain.feed.model

data class PostAuthor(
    val id: Int,
    val firstName: String,
    val lastName: String,
    val username: String,
    val image: String?
){
    val fullName get() = "$firstName $lastName".trim()
}