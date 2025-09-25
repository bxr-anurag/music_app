package com.example.mymusicapp

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.mymusicapp.ui.theme.AccountView
import com.example.mymusicapp.ui.theme.BrowseScreen
import com.example.mymusicapp.ui.theme.Home
import com.example.mymusicapp.ui.theme.Library
import com.example.mymusicapp.ui.theme.Subscription

@Composable
fun Navigation(navController: NavController, viewModel: MainViewModel, pd: PaddingValues) {
    NavHost(
        navController = navController as NavHostController,
        startDestination = Screen.DrawerScreen.Account.route, modifier = Modifier.padding(pd)
    ) {

        composable(Screen.BottomScreen.Home.bRoute) {
            Home()
        }
        composable(Screen.BottomScreen.Browse.bRoute) {
            BrowseScreen()
        }
        composable(Screen.BottomScreen.Library.bRoute) {
            Library()
        }


        composable(Screen.DrawerScreen.Account.route) {
            // Optional: Show a screen or dialog directly
            AccountView() // Or a blank screen
        }
        composable(Screen.DrawerScreen.Subscription.route) {
            Subscription()
        }

    }
}