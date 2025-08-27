package com.example.paggingapp.domain.model

import androidx.room.Embedded
import kotlinx.serialization.Serializable

data class Users(
    @Embedded
    val links:Links,
    val username: String)
