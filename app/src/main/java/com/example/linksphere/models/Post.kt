package com.example.linksphere.models

data class Post(
    val id: String,
    val authorName: String,
    val content: String,
    val timestamp: String,
    val likes: Int = 0,
    val comments: Int = 0
)