package com.example.nomastay.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nomastay.data.model.Hotel
import com.example.nomastay.data.repository.HotelRepository

@Composable
fun HotelDetailsScreen(
    hotel: Hotel,
    hotelRepository: HotelRepository= HotelRepository(),
    onBookNowClicked: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Hotel Image
        Image(
            painter = painterResource(id = hotel.imageRes),
            contentDescription = hotel.name,
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Hotel Name
        Text(
            text = hotel.name,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        // Location
        Text(
            text = hotel.location,
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Description
        Text(
            text = hotel.description,
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurface
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Rating
        Text(
            text = "Rating: ${hotel.rating}",
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.primary
        )

        // Price per night
        Text(
            text = "Price: ${hotel.pricePerNight} per night",
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.secondary
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Book Now Button
        Button(
            onClick = onBookNowClicked,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Book Now")
        }
    }
}
