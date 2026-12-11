package com.example.orderingapp.presentation.screens.welcomescreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.orderingapp.R
import com.example.orderingapp.presentation.navigation.Routes
import com.example.orderingapp.presentation.theme.subtitleColor

@Composable
fun WelcomeScreen (
    navController: NavController
) {

    Box(
        modifier = Modifier.fillMaxSize()
    ){
        Image(
            painter = painterResource(R.drawable.coffee),
            contentDescription = "Welcome image"
        )

        Column(
            modifier = Modifier.fillMaxSize().padding(vertical = 50.dp, horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Bottom
        ){
            Text(text = "Fall in Love with Coffee in Blissful Delight!",
                color = Color.Black,
                fontWeight = FontWeight.Bold,
                fontSize = 28.sp,
                textAlign = TextAlign.Center
                )

            Spacer(modifier = Modifier.height(16.dp))

            Text(text = "Welcome to our cozy coffee corner, Fall in Love with Coffee in Blissful Delight...",
                color = Color.DarkGray,
                fontSize = 18.sp,
                textAlign = TextAlign.Center

            )

            Spacer(modifier = Modifier.height(40.dp))

            Button(
                onClick = {navController.navigate(Routes.HomeScreen)},
                modifier = Modifier.fillMaxWidth().height(40.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = subtitleColor,
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = "Get Started",
                    fontSize = 18.sp
                )
            }
        }
    }
}
