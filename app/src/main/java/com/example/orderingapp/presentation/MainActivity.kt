package com.example.orderingapp.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.orderingapp.presentation.navigation.NavGraph
//import com.example.orderingapp.presentation.screens.detailsscreen.DetailsScreen
import com.example.orderingapp.presentation.theme.OrderingAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OrderingAppTheme {
//                HomeScreen()
//                DetailsScreen()

                NavGraph()

            }
        }
    }
}