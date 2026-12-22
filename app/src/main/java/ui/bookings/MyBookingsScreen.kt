package ru.university.artstudio.ui.bookings

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import ru.university.artstudio.data.local.BookingEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyBookingsScreen(
    viewModel: BookingsViewModel
) {
    val bookings by viewModel.bookings.collectAsState()
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Мои записи") })
        }
    ) { padding ->
        if (bookings.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Записей пока нет",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(bookings, key = { it.id }) { booking ->
                    BookingCard(
                        booking = booking,
                        onShare = { shareBookingRequest(context, booking) },
                        onCancel = { viewModel.cancelBooking(booking.id) }
                    )
                }
            }
        }
    }
}

@Composable
private fun BookingCard(
    booking: BookingEntity,
    onShare: () -> Unit,
    onCancel: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(booking.workshopTitle, style = MaterialTheme.typography.titleMedium)
            Text("Дата: ${booking.workshopDate}", style = MaterialTheme.typography.bodyMedium)
            Text("Имя: ${booking.userName}", style = MaterialTheme.typography.bodyMedium)
            Text("Телефон: ${booking.phone}", style = MaterialTheme.typography.bodyMedium)
            Text("Участников: ${booking.participantsCount}", style = MaterialTheme.typography.bodyMedium)
            Text("Итого: ${booking.totalPrice} ₸", style = MaterialTheme.typography.titleSmall)

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = onShare,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Отправить заявку")
                }
                OutlinedButton(
                    onClick = onCancel,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Отменить")
                }
            }
        }
    }
}

private fun shareBookingRequest(context: Context, booking: BookingEntity) {
    val message = buildString {
        appendLine("Заявка на мастер-класс «Арт-студия»")
        appendLine("Мастер-класс: ${booking.workshopTitle}")
        appendLine("Дата: ${booking.workshopDate}")
        appendLine("Имя: ${booking.userName}")
        appendLine("Телефон: ${booking.phone}")
        appendLine("Участников: ${booking.participantsCount}")
        append("Итого: ${booking.totalPrice} ₸")
    }

    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, message)
    }
    context.startActivity(Intent.createChooser(intent, "Отправить заявку"))
}