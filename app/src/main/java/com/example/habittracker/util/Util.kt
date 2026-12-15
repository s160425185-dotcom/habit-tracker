package com.example.habittracker.util

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.habittracker.model.HabitDatabase

val DB_NAME = "habittrackerdb"

fun buildDb(context: Context): HabitDatabase {
    val callback = object : RoomDatabase.Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            db.execSQL("INSERT INTO user (username, password) VALUES ('student', '123')")
        }
    }
    return Room.databaseBuilder(context.applicationContext, HabitDatabase::class.java, DB_NAME)
        .addCallback(callback)
        .build()
}
