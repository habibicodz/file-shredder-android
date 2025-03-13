package com.android.bitshredder.navhosts

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.android.bitshredder.navgraph.AppNavGraph
import com.android.bitshredder.screens.app.PermissionScreen
import com.android.bitshredder.screens.app.SplashScreen
import com.android.bitshredder.screens.app.WelcomeScreen
import com.android.bitshredder.utils.PreferenceUtil

@Composable
fun AppNavHost(
    navController: NavHostController,
    startDestination: AppNavGraph = AppNavGraph.Splash,
    onResetGraph: (() -> Unit)? = null,
    onGrant: (() -> Unit)? = null
) {
    val context: Context = LocalContext.current

    NavHost(
        navController = navController,
        startDestination = startDestination,
    ) {
        composable<AppNavGraph.Splash> {
            SplashScreen()
        }

        composable<AppNavGraph.Welcome> {
            WelcomeScreen {
                PreferenceUtil.finishWelcome(context.applicationContext)
                onResetGraph?.invoke()
            }
        }

        composable<AppNavGraph.Permission> {
            PermissionScreen(
                onGrant = onGrant,
                onContinue = onResetGraph
            )
        }

        composable<AppNavGraph.Main> {
            MainNavHost()
        }
    }
}