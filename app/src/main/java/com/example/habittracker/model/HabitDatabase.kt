package com.example.habittracker.model

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = arrayOf(Habit::class, User::class), version = 1, exportSchema = false)
abstract class HabitDatabase : RoomDatabase() {
    abstract fun habitDao(): HabitDao
    abstract fun userDao(): UserDao
}
