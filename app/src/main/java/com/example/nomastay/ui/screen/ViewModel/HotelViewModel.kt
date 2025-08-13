package com.example.nomastay.ui.screen.ViewModel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nomastay.data.repository.HotelRepository
import com.example.nomastay.ui.screen.HotelData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HotelViewModel(
    private val repository: HotelRepository = HotelRepository()
) : ViewModel() {

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    private val _success = MutableStateFlow(false)
    val success: StateFlow<Boolean> = _success

    fun insertHotel(hotelData: HotelData) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            _success.value = false

            val userId = repository.getCurrentUserId()
            if (userId == null) {
                _errorMessage.value = "User not logged in"
                _isLoading.value = false
                return@launch
            }

            val result = repository.insertHotel(hotelData, userId)
            _isLoading.value = false

            if (result) {
                _success.value = true
            } else {
                _errorMessage.value = "Failed to save hotel. Try again."
            }
        }
    }
}


