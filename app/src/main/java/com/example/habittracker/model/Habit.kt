package com.example.habittracker.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Habit(
    @ColumnInfo(name = "name") var name: String,
    @ColumnInfo(name = "description") var description: String,
    @ColumnInfo(name = "goal") var goal: Int,
    @ColumnInfo(name = "unit") var unit: String,
    @ColumnInfo(name = "icon_key") var iconKey: String,
    @ColumnInfo(name = "progress") var progress: Int
) {
    @PrimaryKey(autoGenerate = true)
    var uuid: Int = 0

    val completed: Boolean
        get() = progress >= goal

    val statusText: String
        get() = if (completed) "Completed" else "In Progress"

    val progressText: String
        get() = "$progress / $goal $unit"
}
