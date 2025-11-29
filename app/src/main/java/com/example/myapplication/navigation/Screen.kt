package com.example.myapplication.navigation

sealed class Screen(val route: String) {
    object TimeTest : Screen("time_test")
}
