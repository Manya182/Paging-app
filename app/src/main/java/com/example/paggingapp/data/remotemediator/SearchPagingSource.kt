package com.example.paggingapp.data.remotemediator

import android.util.Log
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.paggingapp.data.remote.UnsplashApiService
import com.example.paggingapp.domain.model.Unsplashdto
import javax.inject.Inject

class SearchPagingSource
    (private val api: UnsplashApiService,val keyword: String): PagingSource<Int, Unsplashdto>() {
    override fun getRefreshKey(state: PagingState<Int, Unsplashdto>): Int? {
        return state.anchorPosition?.let {
            state.closestPageToPosition(it)?.prevKey?.plus(1)?:state.closestPageToPosition(it)?.nextKey?.minus(1)

        }

    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Unsplashdto> {
        var curpage=params.key?:1
       return try {

            val res=api.searchImages(keyword,curpage)
           Log.d("howudoin",res.results.size.toString())
            val nxtpage=res.results.isEmpty()

            LoadResult.Page(data = res.results,
                prevKey = if(curpage==1) null else curpage-1,
                nextKey = if (nxtpage) null else curpage+1)
        }
     catch (e: Exception){
         LoadResult.Error(e)
     }

    }


}