package com.example.paggingapp.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.paggingapp.data.local.UNSPLASH_REMOTE_KEY_TABLE

@Entity(tableName = UNSPLASH_REMOTE_KEY_TABLE)
data class RemoteKeys(
    @PrimaryKey(autoGenerate = false)
    val id: String,
    val prevPage: Int?,
    val nxtPage: Int?
)
