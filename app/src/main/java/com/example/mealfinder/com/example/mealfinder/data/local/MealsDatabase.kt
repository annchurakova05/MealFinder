package com.example.mealfinder.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [MealEntity::class],
    version = 1,
    exportSchema = false
)
abstract class MealsDatabase : RoomDatabase() {
    abstract fun mealDao(): MealDao
}