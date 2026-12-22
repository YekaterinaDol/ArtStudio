package ru.university.artstudio

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    Box(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        Image(
            painter = painterResource(R.drawable.studio_bg),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            alpha = 0.25f
        )
        Scaffold(
            containerColor = Color.Transparent,
            contentColor = MaterialTheme.colorScheme.onSurface,
            bottomBar = {
                NavigationBar {
                    listOf(
                        Triple("catalog", "Каталог", "🎨"),
                        Triple("bookings", "Мои записи", "📅"),
                        Triple("works", "Мои работы", "📷")
                    ).forEach { (route, title, icon) ->
                        NavigationBarItem(
                            selected = currentRoute == route,
                            onClick = {
                                navController.navigate(route) {
                                    popUpTo("catalog")
                                    launchSingleTop = true
                                }
                            },
                            icon = { Text(icon) },
                            label = { Text(title) }
                        )
                    }
                }
            }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = "catalog",
                modifier = Modifier.padding(innerPadding)
            ) {
                composable("catalog") {
                    CatalogScreen(onOpen = { id -> navController.navigate("details/$id") })
                }
                composable("details/{id}") { entry ->
                    val id = entry.arguments?.getString("id")?.toIntOrNull()
                    val workshop = workshops.find { it.id == id }
                    if (workshop != null) {
                        DetailsScreen(workshop, onBook = { navController.navigate("booking/$id") })
                    }
                }
                composable("booking/{id}") { Text("Форма записи: часть 3", Modifier.padding(16.dp)) }
                composable("bookings") { Text("Мои записи: часть 3", Modifier.padding(16.dp)) }
                composable("works") { Text("Мои работы: часть 4", Modifier.padding(16.dp)) }
            }
        }
    }
}