package com.example.mealfinder.presentation.search

import com.example.mealfinder.data.local.MealEntity

data class SearchUiState(
    val query: String = "",
    val isLoading: Boolean = false,
    val meals: List<MealEntity> = emptyList(),
    val errorMessage: String? = null
)