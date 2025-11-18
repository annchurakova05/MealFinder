package com.example.mealfinder.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "meals")
data class MealEntity(
    @PrimaryKey val idMeal: String,
    val name: String?,
    val category: String?,
    val area: String?,
    val instructions: String?,
    val thumbnail: String?
)