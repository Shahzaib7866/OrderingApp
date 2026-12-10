package com.example.orderingapp.presentation.navigation

import kotlinx.serialization.Serializable

sealed class Routes {

    @Serializable
    object WelcomeScreen : Routes()

    @Serializable
    data object HomeScreen : Routes()

    //jb humy aik screen se dosri screen pr just navigate huna ho tu singleton object ko use krty hain
    //or jb humy pechli screen ka data agli screen pr le jana ho tu data class bnaty hain
    @Serializable
    data class DetailsScreen(val productId: String) : Routes()
}