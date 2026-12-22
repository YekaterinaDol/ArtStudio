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
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import ru.university.artstudio.ui.bookings.BookingScreen
import ru.university.artstudio.ui.bookings.BookingsViewModel
import ru.university.artstudio.ui.bookings.MyBookingsScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val bookingsViewModel: BookingsViewModel = viewModel()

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
                        DetailsScreen(
                            workshop = workshop,
                            onBook = { navController.navigate("booking/${workshop.id}") }
                        )
                    }
                }

                composable(route = "booking/{id}") { entry ->
                    val id = entry.arguments?.getString("id")?.toIntOrNull()
                    val workshop = workshops.find { it.id == id }
                    if (workshop != null) {
                        BookingScreen(
                            workshopId = workshop.id.toString(),
                            workshopTitle = workshop.title,
                            workshopDate = workshop.date,
                            unitPrice = workshop.price,
                            viewModel = bookingsViewModel,
                            onBookingSuccess = {
                                navController.navigate("bookings") {
                                    popUpTo("catalog")
                                }
                            },
                            onBack = { navController.popBackStack() }
                        )
                    }
                }

                composable("bookings") {
                    MyBookingsScreen(viewModel = bookingsViewModel)
                }
                composable("works") { Text("Мои работы: часть 4", Modifier.padding(16.dp)) }
            }
        }
    }
}