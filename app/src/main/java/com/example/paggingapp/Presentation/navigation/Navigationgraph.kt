package com.example.paggingapp.Presentation.navigation

import SearchScreen
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.paggingapp.Presentation.Home.HomeScreen
@Composable
fun NavigationGraph(){
    var navcuntroler= rememberNavController()
    NavHost(navcuntroler, startDestination = Routess.Home){
        composable<Routess.Home> {
            HomeScreen(navcuntroler)
        }
        composable<Routess.Search> {
            SearchScreen(navcuntroler)

        }
    }
}