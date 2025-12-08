package com.example.mealfinder.presentation.saved

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mealfinder.data.local.MealEntity
import com.example.mealfinder.data.repository.MealRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SavedMealsUiState(
    val meals: List<MealEntity> = emptyList()
)

@HiltViewModel
class SavedMealsViewModel @Inject constructor(
    private val repository: MealRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SavedMealsUiState())
    val uiState: StateFlow<SavedMealsUiState> = _uiState.asStateFlow()

    init {
        observeSavedMeals()
    }

    private fun observeSavedMeals() {
        viewModelScope.launch {
            repository.getSavedMeals().collectLatest { list ->
                _uiState.value = SavedMealsUiState(meals = list)
            }
        }
    }
}