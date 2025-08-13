package com.example.nomastay.ui.screen

import android.app.DatePickerDialog
import android.util.Patterns
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import com.example.nomastay.data.model.Booking
import com.example.nomastay.ui.screen.ViewModel.BookingViewModel
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun BookingScreen(
    hotelId : Int,
    viewModel: BookingViewModel= BookingViewModel(),
    onBookingSuccess: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    var checkIn by remember { mutableStateOf("") }
    var checkOut by remember { mutableStateOf("") }
    var guests by remember { mutableStateOf("") }
    var fullName by remember { mutableStateOf("") }
    var phoneNumber by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    val isLoading by viewModel.isLoading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()
    val success by viewModel.success.collectAsState()

    val calendar = Calendar.getInstance()

    val checkInDatePicker = DatePickerDialog(
        context,
        { _, year, month, dayOfMonth ->
            checkIn = "%02d/%02d/%04d".format(dayOfMonth, month + 1, year)
        },
        calendar.get(Calendar.YEAR),
        calendar.get(Calendar.MONTH),
        calendar.get(Calendar.DAY_OF_MONTH)
    )

    val checkOutDatePicker = DatePickerDialog(
        context,
        { _, year, month, dayOfMonth ->
            checkOut = "%02d/%02d/%04d".format(dayOfMonth, month + 1, year)
        },
        calendar.get(Calendar.YEAR),
        calendar.get(Calendar.MONTH),
        calendar.get(Calendar.DAY_OF_MONTH)
    )

    fun isValidEmail(email: String) =
        Patterns.EMAIL_ADDRESS.matcher(email).matches()

    fun isValidGuests(guests: String) =
        guests.toIntOrNull()?.let { it > 0 } ?: false

    fun areDatesValid(checkIn: String, checkOut: String): Boolean {
        if (checkIn.isBlank() || checkOut.isBlank()) return false
        val format = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        return try {
            val inDate = format.parse(checkIn)
            val outDate = format.parse(checkOut)
            outDate?.after(inDate) == true
        } catch (e: Exception) {
            false
        }
    }

    val isFormValid = checkIn.isNotBlank()
            && checkOut.isNotBlank()
            && areDatesValid(checkIn, checkOut)
            && isValidGuests(guests)
            && fullName.isNotBlank()
            && isValidEmail(email)

    // React to success state to clear form and notify parent
    LaunchedEffect(success) {
        if (success) {
            checkIn = ""
            checkOut = ""
            guests = ""
            fullName = ""
            phoneNumber = ""
            email = ""
            onBookingSuccess()
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Book Your Stay 🏨",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = checkIn,
            onValueChange = {},
            label = { Text("Check-In Date") },
            modifier = Modifier
                .fillMaxWidth()
                .clickable { checkInDatePicker.show() },
            readOnly = true,
            trailingIcon = {
                Icon(Icons.Default.DateRange, contentDescription = "Select Check-In Date")
            },
            isError = checkIn.isNotBlank() && !areDatesValid(checkIn, checkOut)
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = checkOut,
            onValueChange = {},
            label = { Text("Check-Out Date") },
            modifier = Modifier
                .fillMaxWidth()
                .clickable { checkOutDatePicker.show() },
            readOnly = true,
            trailingIcon = {
                Icon(Icons.Default.DateRange, contentDescription = "Select Check-Out Date")
            },
            isError = checkOut.isNotBlank() && !areDatesValid(checkIn, checkOut)
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = guests,
            onValueChange = { guests = it },
            label = { Text("Number of Guests") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth(),
            isError = guests.isNotBlank() && !isValidGuests(guests)
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = fullName,
            onValueChange = { fullName = it },
            label = { Text("Full Name") },
            modifier = Modifier.fillMaxWidth(),
            isError = fullName.isBlank()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = phoneNumber,
            onValueChange = { phoneNumber = it },
            label = { Text("Phone Number") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email Address") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth(),
            isError = email.isNotBlank() && !isValidEmail(email)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                coroutineScope.launch {
                    viewModel.insertBooking(
                        Booking(
                            checkIn = checkIn,
                            checkOut = checkOut,
                            guests = guests.toIntOrNull() ?: 0,
                            fullName = fullName.trim(),
                            phoneNumber = phoneNumber.trim(),
                            email = email.trim(),
                            userId = "",
                            hotelId = hotelId,

                        )
                    )
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00BFA5)),
            enabled = isFormValid && !isLoading
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    color = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            } else {
                Text("Confirm Booking", fontSize = 16.sp, color = Color.White)
            }
        }

        if (errorMessage != null) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = errorMessage ?: "",
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}

