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

data class FormErrors(
    val name: String? = null,
    val description: String? = null,
    val goal: String? = null,
    val unit: String? = null
) {
    val hasError: Boolean
        get() = name != null || description != null || goal != null || unit != null
}

class NewHabitViewModel(application: Application) : AndroidViewModel(application), CoroutineScope {

    private val job = Job()
    override val coroutineContext: CoroutineContext
        get() = job + Dispatchers.IO

    val errorsLD = MutableLiveData(FormErrors())
    val savedLD = MutableLiveData<Boolean>(false)

    fun createHabit(name: String, description: String, goalText: String, unit: String, iconKey: String) {
        val goal = goalText.trim().toIntOrNull()
        val errors = FormErrors(
            name = if (name.isBlank()) "Habit name is required" else null,
            description = if (description.isBlank()) "Description is required" else null,
            goal = when {
                goalText.isBlank() -> "Goal is required"
                goal == null || goal <= 0 -> "Goal must be a number greater than 0"
                else -> null
            },
            unit = if (unit.isBlank()) "Unit is required" else null
        )
        errorsLD.value = errors
        if (errors.hasError || goal == null) return

        launch {
            val habit = Habit(name.trim(), description.trim(), goal, unit.trim(), iconKey, 0)
            buildDb(getApplication()).habitDao().insertAll(habit)
            savedLD.postValue(true)
        }
    }

    override fun onCleared() {
        super.onCleared()
        job.cancel()
    }
}
