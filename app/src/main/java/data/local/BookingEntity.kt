package ru.university.artstudio.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bookings")
data class BookingEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val workshopId: String,
    val workshopTitle: String,
    val workshopDate: String,
    val unitPrice: Int,
    val userName: String,
    val phone: String,
    val participantsCount: Int,
    val totalPrice: Int,
    val createdAt: Long = System.currentTimeMillis()
)