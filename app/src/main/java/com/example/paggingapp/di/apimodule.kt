package com.example.paggingapp.di

import android.content.Context
import androidx.room.Room

import com.example.paggingapp.data.local.database.Unsplashdb
import com.example.paggingapp.data.remote.UnsplashApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object apimodule {
    @Provides
    @Singleton
    fun apiobjectt(): UnsplashApiService{
        return Retrofit.Builder()
            .baseUrl("https://api.unsplash.com")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(UnsplashApiService::class.java)
    }
}

@Module
@InstallIn(SingletonComponent::class)
object dbob{
    @Provides
    @Singleton
    fun givedbobject(@ApplicationContext context: Context): Unsplashdb{
        return Room.databaseBuilder(context, Unsplashdb::class.java,"UnsplashDataBase")
            .build()

    }
}