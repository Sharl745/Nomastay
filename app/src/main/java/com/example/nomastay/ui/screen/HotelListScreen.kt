package com.example.nomastay.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nomastay.data.model.Hotel
import com.example.nomastay.data.repository.HotelRepository

@Composable
fun HotelListScreen(
    hotels: List<Hotel>,
    hotelRepository: HotelRepository,
    modifier: Modifier = Modifier,
    onHotelClicked: (Hotel) -> Unit = {}
) {
    var hotels by remember { mutableStateOf<List<Hotel>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        try {
            val fetchedHotels = hotelRepository.getAllHotels()
            hotels = fetchedHotels.map {
                it.copy(pricePerNight = "KES ${it.pricePerNight}")
            }
        } catch (e: Exception) {
            errorMessage = "Failed to load hotels."
        } finally {
            isLoading = false
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Available Hotels",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        when {
            isLoading -> {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
            }
            errorMessage != null -> {
                Text(errorMessage ?: "", color = MaterialTheme.colorScheme.error)
            }
            else -> {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    items(hotels) { hotel ->
                        HotelItem(hotel = hotel, onClick = { onHotelClicked(hotel) })
                    }
                }
            }
        }
    }
}

@Composable
fun HotelItem(hotel: Hotel, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(hotel.name, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Text(hotel.location, color = Color.Gray, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(hotel.description, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(hotel.pricePerNight, fontWeight = FontWeight.SemiBold)
        }
    }
}

