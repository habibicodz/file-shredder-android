package com.android.bitshredder.navhosts

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.android.bitshredder.navgraph.MainNavGraph
import com.android.bitshredder.screens.main.MainScreen
import com.android.bitshredder.screens.main.SettingsScreen

@Composable
fun MainNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = MainNavGraph.Main
    ) {
        composable<MainNavGraph.Main> {
            MainScreen(
                onSettingsClicked = {
                    navController.navigate(MainNavGraph.Settings)
                }
            )
        }

        composable<MainNavGraph.Settings> {
            SettingsScreen(
                onBackClicked = {
                    navController.popBackStack()
                }
            )
        }
    }
}