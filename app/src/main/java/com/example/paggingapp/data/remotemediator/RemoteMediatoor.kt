package com.example.paggingapp.data.remotemediator

import android.util.Log
import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import androidx.room.withTransaction
import com.example.paggingapp.data.local.Dao.RemoteKeyDao
import com.example.paggingapp.data.local.Dao.UnsplashImageDao
import com.example.paggingapp.data.local.database.Unsplashdb
import com.example.paggingapp.data.remote.UnsplashApiService
import com.example.paggingapp.domain.model.RemoteKeys
import com.example.paggingapp.domain.model.Unsplashdto
import javax.inject.Inject

@OptIn(ExperimentalPagingApi::class)
class RemoteMediatoor (private val unsplashapi: UnsplashApiService,
                                          private val unsplashdb: Unsplashdb): RemoteMediator<Int, Unsplashdto>()

{ val unsplashImageDao= unsplashdb.getunsplashimagedao()
    val remoteKeyDao=unsplashdb.getremotekeydao()
    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, Unsplashdto>
    ): MediatorResult {
return try {


    val currentPage = when (loadType) {
        LoadType.REFRESH -> {
            val rkey = getClosestpositionitem(state)
            rkey?.prevPage?.plus(1) ?: 1

        }

        LoadType.PREPEND -> {
            val rkey = getfirstitemkey(state)
            rkey?.prevPage ?: return MediatorResult.Success(endOfPaginationReached = rkey!=null)
        }

        LoadType.APPEND -> {
            val rkey = getLastitemkey(state)
            rkey?.nxtPage ?: return MediatorResult.Success(endOfPaginationReached = rkey!=null)
        }
    }
    val response = unsplashapi.getAlImages(currentPage, 10)
    Log.d("Resss",response.size.toString())

    var endofpagination = response.isEmpty()
    unsplashdb.withTransaction {
        if (loadType == LoadType.REFRESH) {
            unsplashImageDao.delallimages()
            remoteKeyDao.delAllkeys()
        }
        unsplashImageDao.addimages(response)
        var keys = response.map { el ->

            RemoteKeys(
                el.id,
                if (currentPage - 1 == 0) null else currentPage - 1,
                if (endofpagination) null else currentPage + 1
            )

        }
        remoteKeyDao.addKeys(keys)

    }
    MediatorResult.Success(endofpagination)
}
catch (e: Exception){
    MediatorResult.Error(e)

}

    }

    private suspend fun getLastitemkey(state: PagingState<Int, Unsplashdto>) : RemoteKeys?{
        return state.lastItemOrNull()?.let {
            item->
            remoteKeyDao.getRemoteKey(item.id)
        }

    }

    private suspend fun getfirstitemkey(state: PagingState<Int, Unsplashdto>) : RemoteKeys?{
        return state.firstItemOrNull()?.let {
            item->
            remoteKeyDao.getRemoteKey(item.id)
        }
    }

    private suspend fun getClosestpositionitem(state: PagingState<Int, Unsplashdto>) : RemoteKeys?{
        return state.anchorPosition?.let {
            state.closestItemToPosition(it)?.id?.let {
                id->
                remoteKeyDao.getRemoteKey(id)
            }
        }
    }

}