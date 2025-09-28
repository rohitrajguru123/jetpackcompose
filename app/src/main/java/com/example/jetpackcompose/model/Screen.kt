package com.example.jetpackcompose.model

sealed class Screen(val rout: String) {
    object Splash: Screen("splash")
    object Register: Screen("register")
    object Detials: Screen("detail")
    object FruitList : Screen("fruit_screen")
    object SateRecompositon : Screen("recomposition")

    object PassCheckScreen : Screen("passcheck")

    object TodoListScreen : Screen("todolistscreen")

    object ProductListScreen : Screen("product_list_screen")

    object UserDataListScreen : Screen("user_list_screen")
}