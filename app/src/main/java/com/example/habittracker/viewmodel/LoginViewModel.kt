package com.example.habittracker.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import com.example.habittracker.util.SessionManager
import com.example.habittracker.util.buildDb
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlin.coroutines.CoroutineContext

class LoginViewModel(application: Application) : AndroidViewModel(application), CoroutineScope {

    private val job = Job()
    override val coroutineContext: CoroutineContext
        get() = job + Dispatchers.IO

    val errorLD = MutableLiveData<String?>()
    val successLD = MutableLiveData<Boolean>(false)

    fun isLoggedIn(): Boolean = SessionManager(getApplication()).isLoggedIn()

    fun login(username: String, password: String) {
        launch {
            val user = buildDb(getApplication()).userDao().login(username, password)
            if (user != null) {
                SessionManager(getApplication()).saveLogin(user.username)
                errorLD.postValue(null)
                successLD.postValue(true)
            } else {
                errorLD.postValue("Invalid username or password")
            }
        }
    }

    fun onLoginHandled() {
        successLD.value = false
    }

    override fun onCleared() {
        super.onCleared()
        job.cancel()
    }
}
