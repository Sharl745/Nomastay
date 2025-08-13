package com.example.nomastay.data.repository

import com.example.nomastay.data.model.Hotel
import com.example.nomastay.ui.screen.HotelData
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.result.PostgrestResult
import io.github.jan.supabase.storage.Storage


class HotelRepository : HotelService {

    private val supabase = createSupabaseClient(
        supabaseUrl = "https://gbdcllubxjoalwsousfc.supabase.co",
        supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImdiZGNsbHVieGpvYWx3c291c2ZjIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NTQ4MjgwMTMsImV4cCI6MjA3MDQwNDAxM30.6V3dsBNBvxn7F4r_B-t2tXPktq3tUS--6UO9PXHzvqY"
    ) {
        install(Auth)
        install(Postgrest)
        install(Storage)
    }

    override suspend fun getAllHotels(): List<Hotel> {
        return supabase
            .from("hotels")
            .select()
            .decodeList<Hotel>()
    }


    override suspend fun getHotel(id: Int): Hotel? {
        return supabase
            .from("hotels")
            .select {
                filter { eq("id", id) }
            }

            .decodeSingleOrNull<Hotel>()


    }

    suspend fun insertHotel(hotelData: HotelData, userId: String): Boolean {
        val response = supabase
            .from("hotels")
            .insert(
                mapOf(
                    "name" to hotelData.name,
                    "location" to hotelData.location,
                    "price" to hotelData.price,
                    "description" to hotelData.description,
                    "user_id" to userId
                )
            )


        return response.data != null

    }

    fun getCurrentUserId(): String?{
        val session = supabase.auth.currentSessionOrNull()
        return session?.user?.id
    }


}






