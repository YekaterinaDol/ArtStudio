package ru.university.artstudio

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun CatalogScreen(
    onOpen: (Int) -> Unit,
    viewModel: CatalogViewModel = viewModel()
) {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Мастер-классы", style = MaterialTheme.typography.headlineMedium)

        Row(
            Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            categories.forEach { item ->
                FilterChip(
                    selected = viewModel.category == item,
                    onClick = { viewModel.selectCategory(item) },
                    label = { Text(item) }
                )
            }
        }

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(viewModel.visibleWorkshops) { workshop ->
                Card(
                    onClick = { onOpen(workshop.id) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text(workshop.title, style = MaterialTheme.typography.titleMedium)
                        Text("${workshop.category} · ${workshop.date}")
                        Text("${workshop.price} ₸")
                    }
                }
            }
        }
    }
}