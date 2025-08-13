package com.example.nomastay.data.repository

import com.example.nomastay.data.model.Booking
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.storage.Storage

class BookingRepository {

    private val supabase = createSupabaseClient(
        supabaseUrl = "https://gbdcllubxjoalwsousfc.supabase.co",
        supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImdiZGNsbHVieGpvYWx3c291c2ZjIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NTQ4MjgwMTMsImV4cCI6MjA3MDQwNDAxM30.6V3dsBNBvxn7F4r_B-t2tXPktq3tUS--6UO9PXHzvqY"
    ) {
        install(Auth)
        install(Postgrest)
        install(Storage)
    }

    suspend fun insertBooking(booking: Booking,userId: String): Boolean {
        val response = supabase
            .from("bookings")
            .insert(
                mapOf(
                    "user_id" to booking.userId,
                    "hotel_id" to booking.hotelId,
                    "check_in" to booking.checkIn,
                    "check_out" to booking.checkOut,
                    "guests" to booking.guests,
                    "full_name" to booking.fullName,
                    "phone_number" to booking.phoneNumber,
                    "email" to booking.email
                )
            )


        return response.data !=null
    }

      fun getCurrentUserId(): String?{
          val session = supabase.auth.currentSessionOrNull()
         return session?.user?.id
    }
}

