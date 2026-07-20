package com.example.signix.model

data class SignVideo(
    val id: String,
    val videoUrl: String,
    val title: String,
    val creatorName: String,
    val signLanguage: String,
    val description: String,
    val likes: Int = 0,
    val shares: Int = 0,
    val isFavorite: Boolean = false
)
