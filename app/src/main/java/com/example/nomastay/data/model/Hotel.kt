package com.example.nomastay.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Hotel(
    val id: Int,
    val name: String,
    val location: String,
    val pricePerNight: String,
    val description: String,
    val imageRes: Int,
    val rating: Double
)