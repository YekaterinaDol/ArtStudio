package ru.university.artstudio.ui.bookings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingScreen(
    workshopId: String,
    workshopTitle: String,
    workshopDate: String,
    unitPrice: Int,
    viewModel: BookingsViewModel,
    onBookingSuccess: () -> Unit,
    onBack: () -> Unit
) {
    var userName by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var participantsCount by remember { mutableIntStateOf(1) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val totalPrice = viewModel.calculateTotal(unitPrice, participantsCount)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Запись на мастер-класс") },
                navigationIcon = {
                    OutlinedButton(onClick = onBack, modifier = Modifier.padding(start = 8.dp)) {
                        Text("Назад")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(workshopTitle, style = MaterialTheme.typography.titleMedium)
                    Text("Дата: $workshopDate", style = MaterialTheme.typography.bodyMedium)
                    Text("Цена за участника: $unitPrice ₸", style = MaterialTheme.typography.bodyMedium)
                }
            }

            OutlinedTextField(
                value = userName,
                onValueChange = {
                    userName = it
                    errorMessage = null
                },
                label = { Text("Ваше имя") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = phone,
                onValueChange = {
                    phone = it
                    errorMessage = null
                },
                label = { Text("Телефон") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                modifier = Modifier.fillMaxWidth()
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Количество участников", style = MaterialTheme.typography.bodyLarge)
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = { if (participantsCount > 1) participantsCount-- }
                    ) { Text("-") }
                    Text("$participantsCount", style = MaterialTheme.typography.titleMedium)
                    OutlinedButton(
                        onClick = { participantsCount++ }
                    ) { Text("+") }
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Итого: $totalPrice ₸",
                style = MaterialTheme.typography.titleLarge
            )

            if (errorMessage != null) {
                Text(
                    text = errorMessage!!,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    viewModel.createBooking(
                        workshopId = workshopId,
                        workshopTitle = workshopTitle,
                        workshopDate = workshopDate,
                        unitPrice = unitPrice,
                        userName = userName,
                        phone = phone,
                        participantsCount = participantsCount,
                        onSuccess = onBookingSuccess,
                        onError = { errorMessage = it }
                    )
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Подтвердить запись")
            }
        }
    }
}