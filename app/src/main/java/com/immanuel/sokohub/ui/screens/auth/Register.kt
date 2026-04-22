package com.immanuel.sokohub.ui.screens.login

// 🔹 Foundation
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape

// 🔹 Material 3
import androidx.compose.material3.*

// 🔹 Icons
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*

// 🔹 Runtime
import androidx.compose.runtime.*

// 🔹 UI
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// 🔹 Navigation
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

// 🔹 Lifecycle (ViewModel)
import androidx.lifecycle.viewmodel.compose.viewModel

// 🔹 Preview
import androidx.compose.ui.tooling.preview.Preview

// 🔹 Project imports
import com.immanuel.sokohub.data.AuthViewModel
import com.immanuel.sokohub.navigation.ROUT_REGISTER
import com.immanuel.sokohub.ui.theme.blu


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Register (navController: NavController) {

    val primaryColor = Color(0xFFFFC107)

    var selectedIndex by remember { mutableStateOf(0) }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val authViewModel: AuthViewModel = viewModel()

    Scaffold(

        // 🔝 Top Bar
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "SokoHub",
                        fontSize = 22.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = primaryColor,
                    titleContentColor = Color.Black
                )
            )
        },

        // 🔻 Bottom Bar
        bottomBar = {
            NavigationBar(containerColor = Color.White) {

                NavigationBarItem(
                    icon = { Icon(Icons.Filled.Home, contentDescription = "Home") },
                    label = { Text("Home") },
                    selected = selectedIndex == 0,
                    onClick = { selectedIndex = 0 }
                )

                NavigationBarItem(
                    icon = { Icon(Icons.Filled.Favorite, contentDescription = "Favorites") },
                    label = { Text("Favorites") },
                    selected = selectedIndex == 1,
                    onClick = { selectedIndex = 1 }
                )

                NavigationBarItem(
                    icon = { Icon(Icons.Filled.Person, contentDescription = "Profile") },
                    label = { Text("Profile") },
                    selected = selectedIndex == 2,
                    onClick = { selectedIndex = 2 }
                )
            }
        },

        // ➕ Floating Action Button
        floatingActionButton = {
            FloatingActionButton(
                onClick = { },
                containerColor = primaryColor
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Add Item", tint = Color.Black)
            }
        }

    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
                .fillMaxSize()
        ) {

            // 👋 Header
            Text(
                text = "Welcome Back 👋",
                fontSize = 24.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Login to continue",
                fontSize = 16.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(20.dp))

            // 🧾 Login Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(6.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {

                    Text(
                        text = "Login",
                        fontSize = 20.sp
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // 📧 Email Field
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text("Email") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // 🔒 Password Field
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("Password") },
                        visualTransformation = PasswordVisualTransformation(),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // 🔑 Login Button
                    Button(
                        onClick = {
                            authViewModel.login(email, password)
                        },
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = blu),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Login",
                            color = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // 🔁 Navigate to Register
                    TextButton(
                        onClick = {
                            navController.navigate(ROUT_REGISTER)
                        }
                    ) {
                        Text("Don't have an account? Register")
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    Register(navController = rememberNavController())
}