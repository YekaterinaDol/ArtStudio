package ru.university.artstudio

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class CatalogViewModel : ViewModel() {
    var category by mutableStateOf("Все")
        private set

    val visibleWorkshops: List<Workshop>
        get() = filterWorkshops(workshops, category)

    fun selectCategory(value: String) {
        category = value
    }
}