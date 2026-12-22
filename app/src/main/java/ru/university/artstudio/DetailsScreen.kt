package ru.university.artstudio

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DetailsScreen(workshop: Workshop, onBook: () -> Unit) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(workshop.title, style = MaterialTheme.typography.headlineMedium)
        Text("Направление: ${workshop.category}")
        Text("Когда: ${workshop.date}")
        Text("Длительность: ${workshop.duration}")
        Text("Мастер: ${workshop.master}")
        Text("Материалы: ${workshop.materials}")
        Text("Цена: ${workshop.price} ₸", style = MaterialTheme.typography.titleLarge)
        Button(onClick = onBook, modifier = Modifier.fillMaxWidth()) {
            Text("Записаться")
        }
    }
}