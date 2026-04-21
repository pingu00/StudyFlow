package com.phil.studyflow.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.phil.studyflow.model.TaskPriority

@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val courseName: String,
    val dueDate: String,
    val priority: TaskPriority,
    val isCompleted: Boolean = false
)