package ru.university.artstudio.ui.bookings

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import ru.university.artstudio.data.local.AppDatabase
import ru.university.artstudio.data.local.BookingEntity

class BookingsViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.getInstance(application).bookingDao()

    val bookings: StateFlow<List<BookingEntity>> = dao.observeBookings()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    fun calculateTotal(unitPrice: Int, participantsCount: Int): Int {
        return unitPrice * participantsCount.coerceAtLeast(0)
    }

    fun validateInput(userName: String, phone: String, participantsCount: Int): String? {
        val digitsOnly = phone.filter { it.isDigit() }
        return when {
            userName.isBlank() -> "Введите имя"
            digitsOnly.length < 10 -> "Введите корректный номер телефона"
            participantsCount <= 0 -> "Количество участников должно быть больше 0"
            else -> null
        }
    }

    fun createBooking(
        workshopId: String,
        workshopTitle: String,
        workshopDate: String,
        unitPrice: Int,
        userName: String,
        phone: String,
        participantsCount: Int,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        val error = validateInput(userName, phone, participantsCount)
        if (error != null) {
            onError(error)
            return
        }

        val total = calculateTotal(unitPrice, participantsCount)
        viewModelScope.launch {
            dao.insert(
                BookingEntity(
                    workshopId = workshopId,
                    workshopTitle = workshopTitle,
                    workshopDate = workshopDate,
                    unitPrice = unitPrice,
                    userName = userName.trim(),
                    phone = phone.trim(),
                    participantsCount = participantsCount,
                    totalPrice = total
                )
            )
            onSuccess()
        }
    }

    fun cancelBooking(id: Long) {
        viewModelScope.launch {
            dao.deleteById(id)
        }
    }
}