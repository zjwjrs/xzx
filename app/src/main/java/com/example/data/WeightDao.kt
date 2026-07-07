package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface WeightDao {
    @Query("SELECT * FROM weight_records ORDER BY date DESC")
    fun getAllRecords(): Flow<List<WeightRecord>>

    @Query("SELECT * FROM weight_records WHERE date = :date LIMIT 1")
    suspend fun getRecordByDate(date: String): WeightRecord?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRecord(record: WeightRecord)

    @Query("DELETE FROM weight_records WHERE date = :date")
    suspend fun deleteRecordByDate(date: String)

    // User Settings queries
    @Query("SELECT * FROM user_settings")
    fun getAllSettings(): Flow<List<UserSetting>>

    @Query("SELECT * FROM user_settings WHERE `key` = :key LIMIT 1")
    suspend fun getSettingByKey(key: String): UserSetting?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSetting(setting: UserSetting)
}
