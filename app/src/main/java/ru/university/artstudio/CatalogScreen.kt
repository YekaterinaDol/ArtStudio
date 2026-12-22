package ru.university.artstudio

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun CatalogScreen(
    onOpen: (Int) -> Unit,
    viewModel: CatalogViewModel = viewModel()
) {
    Column(Modifier.fillMaxSize().padding(all = 16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Мастер-классы", style = MaterialTheme.typography.headlineMedium)
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "+7 777 000 00 00",
                    style = MaterialTheme.typography.labelSmall
                )
                Text(
                    text = "studio@artstudio.kz",
                    style = MaterialTheme.typography.labelSmall
                )
            }
        }

        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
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