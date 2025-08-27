package com.example.paggingapp.data.local.Dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.paggingapp.domain.model.Unsplashdto
import kotlinx.coroutines.flow.Flow

@Dao
interface UnsplashImageDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addimages(images:List<Unsplashdto>)
    @Query("SELECT * FROM unsplashimagetable ")
     fun getImages(): PagingSource<Int, Unsplashdto>
    @Query("DELETE FROM unsplashimagetable")
    suspend fun delallimages()

}
