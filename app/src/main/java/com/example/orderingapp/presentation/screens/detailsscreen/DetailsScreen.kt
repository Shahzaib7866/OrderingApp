package com.example.orderingapp.presentation.screens.detailsscreen

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.orderingapp.R
import com.example.orderingapp.domain.model.Product
import com.example.orderingapp.presentation.common.components.DetailsScreenTopBar

@Preview(showBackground = true)
@Composable

fun DetailsScreen(){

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

    Scaffold(
        topBar = { DetailsScreenTopBar() },
        bottomBar = {DSBottomBar()}
    ) {}

}