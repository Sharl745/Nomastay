package com.example.nomastay.data.model

data class Booking(
        val id: Int? = null,
        val userId: String,
        val hotelId: Int,
        val checkIn: String,
        val checkOut: String,
        val guests: Int,
        val fullName: String,
        val phoneNumber: String?,
        val email: String
    )

