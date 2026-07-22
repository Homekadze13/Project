package com.example.project.ui.theme.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.project.data.AppDatabase
import com.example.project.data.FilmRepository
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.project.ui.theme.EditorScreen
import com.example.project.ui.theme.MonthScreen
import com.example.project.ui.theme.ScheduleListScreen
import com.example.project.veiwModel.filmviewModel



@Composable
fun AppNavGraf(modifier: Modifier) {
    val navController = rememberNavController()
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route
    val context = LocalContext.current
    val repository = remember { FilmRepository(AppDatabase.getInstance(context).FilmDao()) }
    val viewModel: filmviewModel = viewModel(
        factory = viewModelFactory {
            initializer { filmviewModel(repository) }
        }
    )

    Scaffold(
        bottomBar = {
            if (currentRoute == "list" || currentRoute == "month") {
                NavigationBar {
                    NavigationBarItem(
                        selected = currentRoute == "list",
                        onClick = { navController.navigate("list")},
                        icon = { Icon(Icons.Default.List, contentDescription = null)},
                        label = {Text("Список")}
                    )
                    NavigationBarItem(
                        selected = currentRoute == "month",
                        onClick = { navController.navigate("month")},
                        icon = { Icon(Icons.Default.DateRange, contentDescription = null)},
                        label = {Text("Месяц")}
                    )
                }

            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "list",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("list") { ScheduleListScreen(navController, viewModel) }
            composable("month") { MonthScreen(navController) }
            composable(
                "editor?FilmId={FilmId}",
                arguments = listOf(
                    navArgument("FilmId") {
                        type = NavType.LongType
                        defaultValue = -1L
                    }
                )
            ) {
                    backStackEntry ->
                val FilmId = backStackEntry.arguments?.getLong("FilmId") ?: -1L
                EditorScreen(FilmId = FilmId, navController = navController, viewModel = viewModel)
            }
        }
    }
}

