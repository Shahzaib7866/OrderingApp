package com.example.orderingapp.presentation.common.components

import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import com.example.orderingapp.R
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.LightingColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.orderingapp.presentation.theme.subtitleColor
import com.example.orderingapp.presentation.theme.titleColor

@Preview
@Composable
fun MyBottomNavBar() {
    var selectedIndex by remember { mutableIntStateOf(0) }

    val navItems = listOf(
        NavItem("Home", R.drawable.ic_home),
        NavItem("Favorite", R.drawable.ic_favorite),
        NavItem("Cart", R.drawable.ic_cart),
        NavItem("Profile", R.drawable.ic_profile)
    )

    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        navItems.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = selectedIndex == index,
                onClick = { selectedIndex = index },
                icon = {
                    Icon(
                        painter = painterResource(id = item.icon),
                        contentDescription = item.title
                    )
                },
                label = { Text(text = item.title) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = subtitleColor,
                    selectedTextColor = subtitleColor,
                    unselectedIconColor = Color.DarkGray,
                    unselectedTextColor = Color.DarkGray,
                    indicatorColor = subtitleColor.copy(alpha = 0.2f)
                )
            )
        }
    }
}

data class NavItem(
    val title: String,
    val icon: Int
)