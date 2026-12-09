package com.example.orderingapp.presentation.common.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.orderingapp.R

@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
fun DetailsScreenTopBar(){

            TopAppBar(
            title = {
                Text(
                    "Details",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold
                )},
            actions = {
                Icon(
                    painter = painterResource(R.drawable.ic_favorite),
                    contentDescription = "Add items to your favourites",
                    modifier = Modifier.padding(end = 12.dp)
                )
            },
                navigationIcon = {
                    Icon(
                        painter = painterResource(R.drawable.arrow_back),
                        contentDescription = "back navigation arrow",
                        modifier = Modifier.padding(start = 12.dp)

                    )
                }
            )
}