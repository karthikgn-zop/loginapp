package com.example.loginapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.loginapp.viewmodel.UserViewModel
import androidx.navigation.compose.rememberNavController



@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview() {
    val viewModel = UserViewModel().apply {
        updateUser("Alex", "22", "Football")
    }

    ProfileScreen(
        navController = rememberNavController(),
        userViewModel = viewModel
    )
}

@Composable
fun ProfileScreen(
    navController: NavController,
    userViewModel: UserViewModel
) {
    val name by userViewModel.name.collectAsState()
    val age by userViewModel.age.collectAsState()
    val sport by userViewModel.sport.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Profile ",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text("Name: $name", fontSize = 18.sp)
        Text("Age: $age", fontSize = 18.sp)
        Text("Favorite Sport: $sport", fontSize = 18.sp)

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = { navController.popBackStack() },
            modifier = Modifier.align(Alignment.Start)
        ) {
            Text("Back")
        }
    }
}
