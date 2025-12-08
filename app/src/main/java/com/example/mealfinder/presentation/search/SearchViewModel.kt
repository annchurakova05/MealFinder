package com.example.mealfinder.presentation.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mealfinder.data.repository.MealRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val repository: MealRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SearchUiState())
    val uiState: StateFlow<SearchUiState> = _uiState.asStateFlow()

    fun onQueryChange(newQuery: String) {
        _uiState.value = _uiState.value.copy(query = newQuery)
    }

    fun search() {
        val query = _uiState.value.query.trim()
        if (query.isEmpty()) return

        _uiState.value = _uiState.value.copy(
            isLoading = true,
            errorMessage = null
        )

        viewModelScope.launch {
            val result = repository.searchAndSaveMeals(query)
            _uiState.value = result.fold(
                onSuccess = { meals ->
                    _uiState.value.copy(
                        isLoading = false,
                        meals = meals,
                        errorMessage = null
                    )
                },
                onFailure = { e ->
                    _uiState.value.copy(
                        isLoading = false,
                        errorMessage = e.message ?: "Ошибка при загрузке"
                    )
                }
            )
        }
    }
}