package com.example.paggingapp.data.local.Dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.paggingapp.domain.model.RemoteKeys

@Dao
interface RemoteKeyDao {
    @Query("DELETE FROM unsplashremotekeytable")
     suspend fun delAllkeys()
    @Query("SELECT * FROM unsplashremotekeytable WHERE id= :id")
    suspend fun getRemoteKey(id: String): RemoteKeys
@Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addKeys(remotekey: List<RemoteKeys>)

}