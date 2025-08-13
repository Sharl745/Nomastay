package com.example.nomastay.ui.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.NavType
import com.example.nomastay.data.model.Hotel
import com.example.nomastay.data.repository.HotelRepository
import com.example.nomastay.ui.screen.*

@Composable
fun Navigation(navController: NavHostController, innerPadding: PaddingValues) {
    NavHost(
        navController = navController,
        startDestination = "onboarding1"
    ) {
        composable("onboarding1") {
            OnBoardingScreen1(
                onSkipClicked = { navController.navigate("login") },
                onContinueClicked = { navController.navigate("onboarding2") }
            )
        }

        composable("onboarding2") {
            OnboardingScreen2(
                onSkipClicked = { navController.navigate("register") },
                onContinueClicked = { navController.navigate("register") }
            )
        }

        composable("register") {
            RegisterScreen(
                onRegisterClicked = { navController.navigate("login") },
                onLoginClicked = { navController.navigate("login") }
            )
        }

        composable("login") {
            LoginScreen(
                onSignUpClicked = { navController.navigate("home") },
                onSignInClicked = { navController.navigate("home") },
                onGuestClicked = { navController.navigate("home") },
                onGoogleClicked = {}
            )
        }

        composable("home") {
            HomeScreen(
                onCategoryClick = { navController.navigate("hotels") },
                onNavigateToProfile = { navController.navigate("profile") },
                onHotelClick = { hotelId ->
                    navController.navigate("hotel_details/$hotelId")
                }
            )
        }

        composable(
            "hotel_details/{hotelId}",
            arguments = listOf(navArgument("hotelId") { type = NavType.IntType })
        ) { backStackEntry ->
            val hotelId = backStackEntry.arguments?.getInt("hotelId") ?: 0
            val hotel = sampleHotels.find { it.id == hotelId }

            hotel?.let {
                HotelDetailsScreen(
                    hotel = it,
                    onBookNowClicked = {
                        navController.navigate("booking/${it.id}")
                    }
                )
            } ?: run {
                Text("Hotel not found")
            }
        }

        composable("hotels") {
            HotelListScreen(
                hotels = sampleHotels,
                hotelRepository = HotelRepository(),
                onHotelClicked = { selectedHotel ->
                    navController.currentBackStackEntry?.savedStateHandle?.
                    set("hotel",selectedHotel)
                    navController.navigate("hotelDetails/${selectedHotel.id}")
                }
            )
        }

        composable(
            "booking/{hotelId}",
            arguments = listOf(navArgument("hotelId") { type = NavType.IntType })
        ) { backStackEntry ->
            val hotelId = backStackEntry.arguments?.getInt("hotelId") ?: 0
            val hotel = sampleHotels.find { it.id == hotelId }

            hotel?.let {
                BookingScreen(
                    hotelId = hotelId,
                    onBookingSuccess = { navController.navigate("home") }
                )
            } ?: run {
                Text("Hotel not found for booking")
            }
        }

        composable("profile") {
            ProfileScreen(
                onEditProfile = { navController.navigate("edit_profile") },
                onMyBookings = { navController.navigate("bookings") },
                onLogout = { navController.navigate("login") }
            )
        }
    }
}
