package com.example.nomastay.data.repository

import com.example.nomastay.data.model.Hotel


interface HotelService {
    suspend fun getAllHotels():List<Hotel>
    suspend fun getHotel(id:Int):Hotel?

}