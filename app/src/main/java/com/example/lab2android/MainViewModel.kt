package com.example.lab2android

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {

    private val repository = FavoritesRepository()

    var profileMessage by mutableStateOf("Ласкаво просимо до салону краси!")
        private set

    var favoritesMessage by mutableStateOf("Ваш список послуг порожній")
        private set

    var settingsMessage by mutableStateOf("Початкові налаштування салону")
        private set

    var mixedList by mutableStateOf<List<ListItem>>(emptyList())
        private set

    init {
        mixedList = repository.getMixedList()
    }

    fun updateProfile() {
        profileMessage = "Інформацію оновлено!"
    }

    fun updateFavorites() {
        favoritesMessage = "Додано нову послугу або майстра!"
    }

    fun updateSettings() {
        settingsMessage = "Налаштування салону збережено!"
    }
}
