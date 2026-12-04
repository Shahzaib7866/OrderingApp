package com.example.orderingapp.presentation.common.components

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.orderingapp.R


@Preview
@Composable
fun SearchBar(){

    var searchText by remember { mutableStateOf("") }

    Row(){

        TextField(
            value = "",
            onValueChange = { }
        )

        IconButton(
            onClick = {}
        ){
//            Icon(
//                painter = painterResource(R.drawable.regular_outline_filter),
//                contentDescription = "Filter"
//            )

        }

    }

}