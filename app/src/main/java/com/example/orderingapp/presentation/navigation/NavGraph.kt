package com.example.orderingapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.orderingapp.presentation.screens.home.HomeScreen
import com.example.orderingapp.presentation.screens.welcomescreen.WelcomeScreen
import com.example.orderingapp .presentation.navigation.Routes

@Composable
fun NavGraph(){
    val navCont = rememberNavController()

    NavHost(navController = navCont, startDestination = Routes.WelcomeScreen ){

        composable<Routes.WelcomeScreen> {
            WelcomeScreen(navCont)
        }

        composable<Routes.HomeScreen> {
            HomeScreen(navCont)
        }

        //es mein humara case thora different ho jata hai kyun k es
        // mein humy aik parameter b chahiye
        composable<Routes.DetailsScreen> {
            backStackEntry ->
            val args = backStackEntry.toRoute<Routes.DetailsScreen>()
            Routes.DetailsScreen(productId = args.productId)
        }

//        composable<Routes.WelcomeScreen> {
//            WelcomeScreen(navCont)
//        }
    }
}