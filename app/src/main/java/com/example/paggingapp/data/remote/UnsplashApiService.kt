package com.example.paggingapp.data.remote

import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.Query
import com.example.paggingapp.BuildConfig
import com.example.paggingapp.domain.model.Searchresclass
import com.example.paggingapp.domain.model.Unsplashdto

interface UnsplashApiService {
    @Headers("Authorization: Client-ID 0ca6FyBQEYHlkRNCKFnpuaQJNPUXth7OGHmWHVkXfKw")
    @GET("/photos")
    suspend fun getAlImages(@Query("page")page: Int,@Query("per_page")perpage: Int): List<Unsplashdto>


    @Headers("Authorization: Client-ID 0ca6FyBQEYHlkRNCKFnpuaQJNPUXth7OGHmWHVkXfKw")
    @GET("/search/photos")
    suspend fun searchImages(@Query("query")keyword: String,@Query("page")page: Int): Searchresclass
}