package com.example.nomastay

import android.net.http.HttpResponseCache.install
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.lifecycleScope
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.nomastay.data.model.BottomNavBarItem
import com.example.nomastay.ui.components.BottomNavigationBar
import com.example.nomastay.ui.navigation.Navigation
import com.example.nomastay.ui.theme.NomaStayTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


class MainActivity : ComponentActivity() {



    override fun onCreate(savedInstanceState: Bundle?) {
        val splashscreen = installSplashScreen()
        var keepSplash = true

        super.onCreate(savedInstanceState)


        // Keep splash screen for 3 seconds
        splashscreen.setKeepOnScreenCondition { keepSplash }
        lifecycleScope.launch {
            delay(3000)
            keepSplash = false
        }




        enableEdgeToEdge()
        setContent {
            NomaStayTheme  {
                val navController = rememberNavController()
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                var selectedIndex by rememberSaveable { mutableIntStateOf(0) }

                val bottomNavItems = listOf(
                    BottomNavBarItem("home", Icons.Default.Home),
                    BottomNavBarItem("hotels", Icons.Default.LocationOn),
                    BottomNavBarItem("profile", Icons.Default.Person)
                )

                Scaffold(
                    bottomBar = {
                        if (currentRoute in listOf("home", "hotels", "profile")) {
                            BottomNavigationBar(
                                items = bottomNavItems,
                                selectedItemIndex = selectedIndex,
                                onItemClick = { index ->
                                    selectedIndex = index
                                    navController.navigate(bottomNavItems[index].route)
                                }
                            )
                        }
                    }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        Navigation(navController = navController, innerPadding = innerPadding)
                    }
                }
            }
        }
    }
}

