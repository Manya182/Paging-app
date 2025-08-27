package com.example.paggingapp.domain.model

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.paggingapp.data.local.UNSPLASH_IMAGE_TABLE
import kotlinx.serialization.Serializable

@Entity(tableName = UNSPLASH_IMAGE_TABLE)

data class Unsplashdto(
    @PrimaryKey(autoGenerate = false)
    val id: String,
    @Embedded
    val urls: Url,
    val likes: Int,
    @Embedded
    val user:Users
)