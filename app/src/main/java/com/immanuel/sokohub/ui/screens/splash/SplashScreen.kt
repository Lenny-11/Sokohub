package com.immanuel.sokohub.ui.screens.splash

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import com.immanuel.sokohub.R
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.immanuel.sokohub.navigation.ROUT_ON
import com.immanuel.sokohub.ui.screens.home.HomeScreen
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


@SuppressLint("CoroutineCreationDuringComposition")
@Composable
fun SplashScreen(navController:NavController) {

    val coroutinescope = rememberCoroutineScope()
    coroutinescope.launch {

        delay(timeMillis=2000)
        navController.navigate(route = ROUT_ON)
    }

    Column(
        modifier = Modifier
          //  .background(neworange)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
            // Add your splash screen content here, such as a logo or loading indicator
            Text(text = "Welcome to SokoHub!")
            Text(text = "Loading...")
            Image(
                painter = painterResource(R.drawable.sokohub),
                contentDescription = "SokoHub Logo"
            
            )
            
            

    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    val navController = null
    SplashScreen(navController = rememberNavController())
}

