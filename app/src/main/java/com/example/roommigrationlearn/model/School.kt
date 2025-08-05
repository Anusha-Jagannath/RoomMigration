package com.example.roommigrationlearn.model

import androidx.room.Entity


@Entity(tableName = "school")
data class School(val id: Int, val name: String)