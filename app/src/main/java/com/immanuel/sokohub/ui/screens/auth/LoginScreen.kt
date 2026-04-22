package com.immanuel.sokohub.ui.screens.auth

// 🔹 Foundation
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions

// 🔹 Material Icons
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock

// 🔹 Material 3
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton

// 🔹 Runtime
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

// 🔹 UI
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Black
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// 🔹 Navigation
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

// 🔹 Project Imports
import com.immanuel.sokohub.R
import com.immanuel.sokohub.navigation.ROUT_REGISTER


@Composable
fun LoginScreen(navController: NavController) {

    val primaryColor = Color(0xFF5E35B1) // ✅ New color

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .paint(
                painter = painterResource(R.drawable.background),
                contentScale = ContentScale.FillBounds
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {

        Image(
            painter = painterResource(R.drawable.product),
            contentDescription = "App Logo",
            modifier = Modifier.size(180.dp),
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Welcome Back",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Black
        )

        Spacer(modifier = Modifier.height(20.dp))

        // 📧 Email
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            modifier = Modifier.width(320.dp),
            leadingIcon = { Icon(Icons.Default.Email, contentDescription = "Email") },
            label = { Text("Email Address") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = primaryColor,
                focusedBorderColor = Black,
                unfocusedLeadingIconColor = primaryColor,
                focusedLabelColor = primaryColor
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        // 🔒 Password
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            modifier = Modifier.width(320.dp),
            leadingIcon = { Icon(Icons.Default.Lock, contentDescription = "Password") },
            label = { Text("Password") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            visualTransformation = PasswordVisualTransformation(),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = primaryColor,
                focusedBorderColor = Black,
                unfocusedLeadingIconColor = primaryColor,
                focusedLabelColor = primaryColor
            )
        )

        Spacer(modifier = Modifier.height(20.dp))

        // 🔘 Button
        Button(
            onClick = { },
            colors = ButtonDefaults.buttonColors(primaryColor),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.width(200.dp)
        ) {
            Text("Login", color = Color.White)
        }

        Spacer(modifier = Modifier.height(12.dp))

        TextButton(onClick = { navController.navigate(ROUT_REGISTER) }) {
            Text(
                text = "Don't have an account? Register",
                fontSize = 14.sp
            )
        }
    }
}


// 🔍 Preview
@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    LoginScreen(rememberNavController())
}