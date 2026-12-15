package com.example.habittracker.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import com.example.habittracker.model.Habit
import com.example.habittracker.util.buildDb
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlin.coroutines.CoroutineContext

class DashboardViewModel(application: Application) : AndroidViewModel(application), CoroutineScope {

    private val job = Job()
    override val coroutineContext: CoroutineContext
        get() = job + Dispatchers.IO

    val habitsLD = MutableLiveData<List<Habit>>()

    fun refresh() {
        launch {
            val db = buildDb(getApplication())
            habitsLD.postValue(db.habitDao().selectAllHabit())
        }
    }

    fun changeProgress(habitId: Int, delta: Int) {
        launch {
            val dao = buildDb(getApplication()).habitDao()
            if (delta > 0) dao.increaseProgress(habitId) else dao.decreaseProgress(habitId)
            habitsLD.postValue(dao.selectAllHabit())
        }
    }

    override fun onCleared() {
        super.onCleared()
        job.cancel()
    }
}
