package com.example.nomastay.ui.screen

import com.example.nomastay.R
import com.example.nomastay.data.model.Hotel

val sampleHotels = listOf(
    Hotel(
        id = 1,
        name = "Savannah Resort",
        location = "Nairobi, Kenya",
        description = "Experience the ultimate relaxation with breathtaking views of Nairobi National Park.",
        rating = 4.5,
        pricePerNight = "120",
        imageRes = R.drawable.hotel_1
    ),
    Hotel(
        id = 2,
        name = "Beachside Paradise",
        location = "Mombasa, Kenya",
        description = "Enjoy sun, sand, and sea at our luxury beachfront hotel.",
        rating = 4.8,
        pricePerNight = "150",
        imageRes = R.drawable.hotel_2
    ),
    Hotel(
        id = 3,
        name = "Mountain Escape",
        location = "Kisumu, Kenya",
        description = "A serene retreat in the hills with amazing hiking trails.",
        rating = 4.2,
        pricePerNight = "90",
        imageRes = R.drawable.hotel_3
    )
)
