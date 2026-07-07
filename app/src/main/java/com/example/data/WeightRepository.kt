package com.example.data

import kotlinx.coroutines.flow.Flow

class WeightRepository(private val weightDao: WeightDao) {
    val allRecords: Flow<List<WeightRecord>> = weightDao.getAllRecords()
    val allSettings: Flow<List<UserSetting>> = weightDao.getAllSettings()

    suspend fun insertRecord(record: WeightRecord) {
        weightDao.insertRecord(record)
    }

    suspend fun deleteRecordByDate(date: String) {
        weightDao.deleteRecordByDate(date)
    }

    suspend fun getRecordByDate(date: String): WeightRecord? {
        return weightDao.getRecordByDate(date)
    }

    suspend fun saveSetting(key: String, value: String) {
        weightDao.insertSetting(UserSetting(key, value))
    }

    suspend fun getSettingByKey(key: String): String? {
        return weightDao.getSettingByKey(key)?.value
    }
}
