package com.example.orderingapp.presentation.common.components

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.orderingapp.R

@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
fun DetailsScreenTopBar(){

            TopAppBar(
            title = { Text("Details")},
            actions = {
                Icon(
                    painter = painterResource(R.drawable.ic_favorite),
                    contentDescription = "Add items to your favourites"
                )
            },
                navigationIcon = {
                    Icon(
                        painter = painterResource(R.drawable.arrow_back),
                        contentDescription = "back navigation arrow"
                    )
                }
            )
}