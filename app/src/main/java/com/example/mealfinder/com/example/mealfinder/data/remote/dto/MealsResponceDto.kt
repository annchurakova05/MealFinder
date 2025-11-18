package com.example.mealfinder.data.remote.dto

import com.google.gson.annotations.SerializedName

data class MealsResponseDto(
    @SerializedName("meals") val meals: List<MealDto>?
)