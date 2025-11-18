package com.example.mealfinder.data.remote.dto

import retrofit2.http.GET
import retrofit2.http.Query

interface MealApi {

    // https://www.themealdb.com/api/json/v1/1/search.php?s=Arrabiata
    @GET("search.php")
    suspend fun searchMeals(
        @Query("s") query: String
    ): MealsResponseDto
}