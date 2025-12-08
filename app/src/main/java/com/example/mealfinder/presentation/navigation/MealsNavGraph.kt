package com.example.mealfinder.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mealfinder.presentation.saved.SavedMealsScreen
import com.example.mealfinder.presentation.search.SearchScreen

sealed class Screen(val route: String) {
    data object Search : Screen("search")
    data object Saved : Screen("saved")
}

@Composable
fun MealsNavGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Search.route,
        modifier = modifier
    ) {
        composable(Screen.Search.route) {
            SearchScreen(
                onOpenSavedClick = {
                    navController.navigate(Screen.Saved.route)
                }
            )
        }

        composable(Screen.Saved.route) {
            SavedMealsScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}