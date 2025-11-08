package com.example.roomapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.roomapp.ui.screens.ChatScreen
import com.example.roomapp.ui.screens.SplashScreen
import kotlinx.serialization.Serializable

@Composable
fun NavGraph(){
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = SplashScreenModel
    ){
        composable <SplashScreenModel>{
            SplashScreen(navController)
        }
        composable <ChatScreenModel>{
            ChatScreen()
        }
    }
}

@Serializable
object ChatScreenModel

@Serializable
object SplashScreenModel