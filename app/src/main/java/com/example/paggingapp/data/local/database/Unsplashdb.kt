package com.example.paggingapp.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.paggingapp.data.local.Dao.RemoteKeyDao
import com.example.paggingapp.data.local.Dao.UnsplashImageDao
import com.example.paggingapp.data.local.UNSPLASH_IMAGE_TABLE
import com.example.paggingapp.domain.model.RemoteKeys
import com.example.paggingapp.domain.model.Unsplashdto
import javax.inject.Inject

@Database(entities = [Unsplashdto::class, RemoteKeys::class], version = 1, exportSchema = false)
abstract class Unsplashdb
    : RoomDatabase() {
     abstract fun getunsplashimagedao(): UnsplashImageDao
    abstract fun getremotekeydao(): RemoteKeyDao
}