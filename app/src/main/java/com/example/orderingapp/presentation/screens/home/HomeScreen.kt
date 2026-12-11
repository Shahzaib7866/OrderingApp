package com.example.orderingapp.presentation.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.orderingapp.R
import com.example.orderingapp.domain.model.Product
import com.example.orderingapp.presentation.common.components.MyBottomNavBar
import com.example.orderingapp.presentation.common.components.SearchBar

@Composable
fun HomeScreen(
    navController: NavController
) {
    val location = "Islamabad, Pakistan"

    Scaffold(
        bottomBar = { MyBottomNavBar() }
    ) { innerPadding ->

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.25f)
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(
                                Color(0xFF303030),
                                Color(0xFF1F1F1F),
                                Color(0xFF121212)
                            )
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 16.dp)
                    .padding(innerPadding)
            ) {

               Column(
                   modifier = Modifier
                       .padding(horizontal = 10.dp)
               ) {
                   Text(
                       text = "Location",
                       color = Color.Gray,
                       fontSize = 14.sp
                   )

                   Spacer(modifier = Modifier.height(4.dp))

                   Row(
                       verticalAlignment = Alignment.CenterVertically
                   ) {
                       Text(
                           text = location,
                           color = Color.White,
                           fontWeight = FontWeight.SemiBold,
                           fontSize = 16.sp
                       )
                       Icon(
                           painter = painterResource(id = R.drawable.ic_arrow_drop_down),
                           contentDescription = "Change location",
                           tint = Color.White
                       )
                   }

                   Spacer(modifier = Modifier.height(40.dp))

                   SearchBar()
               }

                Spacer(modifier = Modifier.height(40.dp))

                HomeScreenCategories()

                //displaying products
                val products = listOf(
                    Product(id = 1, name = "Espresso", description = "nfrjfnru ufeofjoeijf ifoejoej ufjoerijfo", price = 2.4, imageRes = R.drawable.espresso),
                    Product(id = 2, name = "Americano", description = "nfrjfnru ufeofjoeijf ifoejoej ufjoerijfo", price = 2.4, imageRes = R.drawable.americano),
                    Product(id = 3, name = "Cappuccino", description = "nfrjfnru ufeofjoeijf ifoejoej ufjoerijfo", price = 1.5, imageRes = R.drawable.cappuccino),
                    Product(id = 4, name = "Affogato", description = "nfrjfnru ufeofjoeijf ifoejoej ufjoerijfo", price = 2.4, imageRes = R.drawable.affogato),
                    Product(id = 5, name = "Mocha", description = "nfrjfnru ufeofjoeijf ifoejoej ufjoerijfo", price = 3.8, imageRes = R.drawable.mocha),
                    Product(id = 6, name = "Latte", description = "nfrjfnru ufeofjoeijf ifoejoej ufjoerijfo", price = 3.0, imageRes = R.drawable.latte),
                    Product(id = 7, name = "Macchiato", description = "nfrjfnru ufeofjoeijf ifoejoej ufjoerijfo", price = 2.4, imageRes = R.drawable.macchiato),
                    Product(id = 8, name = "Espresso", description = "nfrjfnru ufeofjoeijf ifoejoej ufjoerijfo", price = 2.5, imageRes = R.drawable.espresso)
                    )

                ProductsGrid(products = products)

            }
        }
    }