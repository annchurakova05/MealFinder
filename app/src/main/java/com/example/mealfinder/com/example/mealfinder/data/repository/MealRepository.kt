package com.example.mealfinder.data.repository

import com.example.mealfinder.data.local.MealEntity
import kotlinx.coroutines.flow.Flow

interface MealRepository {

    // Запросить по API и сохранить в базу, вернуть сохранённые сущности
    suspend fun searchAndSaveMeals(query: String): Result<List<MealEntity>>

    // Наблюдать за всеми сохранёнными блюдами
    fun getSavedMeals(): Flow<List<MealEntity>>
}