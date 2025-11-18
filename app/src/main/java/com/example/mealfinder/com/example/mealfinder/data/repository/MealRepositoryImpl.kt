package com.example.mealfinder.data.repository

import com.example.mealfinder.data.local.MealDao
import com.example.mealfinder.data.local.MealEntity
import com.example.mealfinder.data.remote.dto.MealApi
import kotlinx.coroutines.flow.Flow

class MealRepositoryImpl(
    private val api: MealApi,
    private val dao: MealDao
) : MealRepository {

    override suspend fun searchAndSaveMeals(query: String): Result<List<MealEntity>> {
        return try {
            val response = api.searchMeals(query)
            val meals = response.meals ?: emptyList()

            val entities = meals.map { dto ->
                MealEntity(
                    idMeal = dto.idMeal,
                    name = dto.name,
                    category = dto.category,
                    area = dto.area,
                    instructions = dto.instructions,
                    thumbnail = dto.thumbnail
                )
            }

            if (entities.isNotEmpty()) {
                dao.insertMeals(entities)
            }

            Result.success(entities)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun getSavedMeals(): Flow<List<MealEntity>> {
        return dao.getAllMeals()
    }
}