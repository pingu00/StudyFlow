package com.phil.studyflow.data.local

import androidx.room.TypeConverter
import com.phil.studyflow.model.TaskPriority

class Converters {

    @TypeConverter
    fun fromTaskPriority(priority: TaskPriority): String {
        return priority.name
    }

    @TypeConverter
    fun toTaskPriority(value: String): TaskPriority {
        return TaskPriority.valueOf(value)
    }
}