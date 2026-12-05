package com.example.bitwise_assignment

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "todos")
data class TodoEntity(
    @field:PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val detail: String,
    val isCompleted: Boolean = false,
    val date: String = "Today",
    val time: String = "10.00"
)
