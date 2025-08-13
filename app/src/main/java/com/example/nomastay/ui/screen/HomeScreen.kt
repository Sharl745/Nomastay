package com.example.nomastay.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nomastay.R
import com.example.nomastay.ui.components.CategoryRow
import com.example.nomastay.ui.screen.ViewModel.HomeViewModel


@Composable
fun HomeScreen(
    onHotelClick: (Int) -> Unit,
    onCategoryClick: (String) -> Unit,
    onNavigateToProfile: () -> Unit,
    viewModel: HomeViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
) {
    val hotels by viewModel.hotels.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadHotels()
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
    ) {
        item {
            // 🌄 Top Banner
            Image(
                painter = painterResource(id = R.drawable.safari_sunset),
                contentDescription = "Top Banner",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
            )
        }

        item {
            Spacer(modifier = Modifier.height(16.dp))

            // 🗂 Category Row (Safari, Beach, City)
            CategoryRow(onCategoryClick = onCategoryClick)
        }

        item {
            Spacer(modifier = Modifier.height(16.dp))


            Text(
                text = "Top Picks For You",
                fontSize = 20.sp,
                color = Color.White,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))
        }



        item {
            Spacer(modifier = Modifier.height(80.dp)) // space before bottom nav
        }
    }
}


