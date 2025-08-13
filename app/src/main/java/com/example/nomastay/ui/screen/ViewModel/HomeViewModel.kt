package com.example.nomastay.ui.screen.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nomastay.data.model.Hotel
import com.example.nomastay.data.repository.HotelRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {

    private val repository = HotelRepository()

    private val _hotels = MutableStateFlow<List<Hotel>>(emptyList())
    val hotels: StateFlow<List<Hotel>> = _hotels

    fun loadHotels() {
        viewModelScope.launch {
            try {
                _hotels.value = repository.getAllHotels()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}

