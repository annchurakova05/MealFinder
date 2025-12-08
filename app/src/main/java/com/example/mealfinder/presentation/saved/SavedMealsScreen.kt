package com.example.mealfinder.presentation.saved

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.mealfinder.data.local.MealEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SavedMealsScreen(
    onBackClick: () -> Unit,
    viewModel: SavedMealsViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Сохранённые блюда") }
            )
        }
    ) { padding ->
        if (state.meals.isEmpty()) {
            Column(
                modifier = Modifier
                    .padding(padding)
                    .padding(16.dp)
                    .fillMaxSize()
            ) {
                Text("Пока нет сохранённых блюд")
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .padding(padding)
                    .padding(16.dp)
                    .fillMaxSize()
            ) {
                items(state.meals) { meal ->
                    SavedMealItem(meal)
                }
            }
        }
    }
}

@Composable
private fun SavedMealItem(meal: MealEntity) {
    Card(
        modifier = Modifier
            .fillMaxSize()
            .padding(vertical = 4.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = meal.name ?: "Без названия", style = MaterialTheme.typography.titleMedium)
            meal.category?.let { Text("Категория: $it") }
            meal.area?.let { Text("Кухня: $it") }
        }
    }
}