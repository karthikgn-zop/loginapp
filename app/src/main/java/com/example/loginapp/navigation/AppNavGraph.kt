package com.example.loginapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.loginapp.ui.LoginScreen
import com.example.loginapp.ui.ProfileScreen
import com.example.loginapp.viewmodel.UserViewModel

@Composable
fun AppNavGraph(userViewModel: UserViewModel) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login",
    )
    {
            composable("login") {
                LoginScreen(navController, userViewModel)
            }
            composable("profile") {
                ProfileScreen(navController, userViewModel)
            }
        }


}
