package com.example.paggingapp.data.Repository

import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.room.Query
import com.example.paggingapp.data.local.database.Unsplashdb
import com.example.paggingapp.data.remote.UnsplashApiService
import com.example.paggingapp.data.remotemediator.RemoteMediatoor
import com.example.paggingapp.data.remotemediator.SearchPagingSource
import com.example.paggingapp.domain.model.Unsplashdto
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class repo @Inject constructor
    (private val api: UnsplashApiService,
            private val db: Unsplashdb) {
    @OptIn(ExperimentalPagingApi::class)
    fun getAllImages(): Flow<PagingData<Unsplashdto>>{
        return Pager(
            config = PagingConfig(pageSize = 10, initialLoadSize = 20)
            , remoteMediator = RemoteMediatoor(api,db)
            , pagingSourceFactory = { db.getunsplashimagedao().getImages() }
        ).flow

    }
    fun searchImages(query: String): Flow<PagingData<Unsplashdto>>{
        return Pager(
            pagingSourceFactory = { SearchPagingSource(api,query) },
            config = PagingConfig(10),
        ).flow

    }


}