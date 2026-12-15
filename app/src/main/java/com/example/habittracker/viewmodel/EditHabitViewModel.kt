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

class EditHabitViewModel(application: Application) : AndroidViewModel(application), CoroutineScope {

    private val job = Job()
    override val coroutineContext: CoroutineContext
        get() = job + Dispatchers.IO

    val habitLD = MutableLiveData<Habit>()
    val savedLD = MutableLiveData<Boolean>(false)

    fun fetch(uuid: Int) {
        launch {
            habitLD.postValue(buildDb(getApplication()).habitDao().selectHabit(uuid))
        }
    }

    fun update(name: String, description: String, goal: Int, unit: String, iconKey: String, uuid: Int) {
        launch {
            val dao = buildDb(getApplication()).habitDao()
            dao.update(name, description, goal, unit, iconKey, uuid)
            dao.fixProgress(uuid)
            savedLD.postValue(true)
        }
    }

    override fun onCleared() {
        super.onCleared()
        job.cancel()
    }
}
