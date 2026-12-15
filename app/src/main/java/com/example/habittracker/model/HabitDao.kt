package com.example.habittracker.model

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface HabitDao {
    @Insert
    fun insertAll(vararg habit: Habit)

    @Query("SELECT * FROM habit ORDER BY uuid ASC")
    fun selectAllHabit(): List<Habit>

    @Query("SELECT * FROM habit WHERE uuid = :id")
    fun selectHabit(id: Int): Habit

    @Query("UPDATE habit SET progress = progress + 1 WHERE uuid = :id AND progress < goal")
    fun increaseProgress(id: Int)

    @Query("UPDATE habit SET progress = progress - 1 WHERE uuid = :id AND progress > 0")
    fun decreaseProgress(id: Int)

    @Query("UPDATE habit SET name = :name, description = :description, goal = :goal, unit = :unit, icon_key = :iconKey WHERE uuid = :id")
    fun update(name: String, description: String, goal: Int, unit: String, iconKey: String, id: Int)

    @Query("UPDATE habit SET progress = goal WHERE uuid = :id AND progress > goal")
    fun fixProgress(id: Int)
}
