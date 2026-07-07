package com.example.data

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Calendar

class WeightViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: WeightRepository

    init {
        val database = WeightDatabase.getDatabase(application)
        repository = WeightRepository(database.weightDao())
        
        // Initialize default target weight if not present
        viewModelScope.launch {
            if (repository.getSettingByKey("target_weight") == null) {
                repository.saveSetting("target_weight", "50.0")
            }
            if (repository.getSettingByKey("nickname") == null) {
                repository.saveSetting("nickname", "陈静琳")
            }
        }
    }

    val records: StateFlow<List<WeightRecord>> = repository.allRecords
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val settings: StateFlow<List<UserSetting>> = repository.allSettings
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Current viewed calendar month
    private val _currentYear = MutableStateFlow(Calendar.getInstance().get(Calendar.YEAR))
    val currentYear = _currentYear.asStateFlow()

    private val _currentMonth = MutableStateFlow(Calendar.getInstance().get(Calendar.MONTH)) // 0-based, e.g. July = 6
    val currentMonth = _currentMonth.asStateFlow()

    // Selected date string for detailed overview / expand view
    private val _selectedRecordDate = MutableStateFlow<String?>(null)
    val selectedRecordDate = _selectedRecordDate.asStateFlow()

    fun selectDate(date: String) {
        _selectedRecordDate.value = date
    }

    fun clearSelectedDate() {
        _selectedRecordDate.value = null
    }

    fun nextMonth() {
        if (_currentMonth.value == 11) {
            _currentMonth.value = 0
            _currentYear.value += 1
        } else {
            _currentMonth.value += 1
        }
    }

    fun prevMonth() {
        if (_currentMonth.value == 0) {
            _currentMonth.value = 11
            _currentYear.value -= 1
        } else {
            _currentMonth.value -= 1
        }
    }

    fun selectToday() {
        val today = Calendar.getInstance()
        _currentYear.value = today.get(Calendar.YEAR)
        _currentMonth.value = today.get(Calendar.MONTH)
    }

    // Database operations
    fun saveWeight(date: String, weight: Float, mood: String, note: String) {
        viewModelScope.launch {
            repository.insertRecord(
                WeightRecord(
                    date = date,
                    weight = weight,
                    mood = mood,
                    note = note,
                    timestamp = System.currentTimeMillis()
                )
            )
        }
    }

    fun deleteWeight(date: String) {
        viewModelScope.launch {
            repository.deleteRecordByDate(date)
        }
    }

    fun saveTargetWeight(target: Float) {
        viewModelScope.launch {
            repository.saveSetting("target_weight", target.toString())
        }
    }

    fun saveNickname(nickname: String) {
        viewModelScope.launch {
            repository.saveSetting("nickname", nickname)
        }
    }
}
