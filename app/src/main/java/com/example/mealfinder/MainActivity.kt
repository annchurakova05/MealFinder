package com.example.mealfinder

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import dagger.hilt.android.AndroidEntryPoint
import com.example.mealfinder.presentation.navigation.MealsNavGraph
import com.example.mealfinder.ui.theme.MealFinderTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MealFinderTheme {
                Surface(
                    color = MaterialTheme.colorScheme.background
                ) {
                    MealsNavGraph(modifier = Modifier)
                }
            }
        }
    }
}