package com.android.bitshredder.navhosts

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.android.bitshredder.navgraph.AppNavGraph
import com.android.bitshredder.screens.app.PermissionScreen
import com.android.bitshredder.screens.app.SplashScreen
import com.android.bitshredder.screens.app.WelcomeScreen
import com.android.bitshredder.ui.animations.navEnterTransition
import com.android.bitshredder.ui.animations.navExitTransition
import com.android.bitshredder.ui.theme.BackgroundColor
import com.android.bitshredder.utils.PreferenceUtil
import com.android.bitshredder.viewmodels.AppViewModel

@Composable
fun AppNavHost(
    appViewModel: AppViewModel,
    navController: NavHostController,
    startDestination: AppNavGraph = AppNavGraph.Splash,
    onResetGraph: (() -> Unit)? = null,
    onGrant: (() -> Unit)? = null
) {
    val context: Context = LocalContext.current

    NavHost(
        modifier = Modifier.background(BackgroundColor),
        navController = navController,
        startDestination = startDestination,
        enterTransition = { navEnterTransition() },
        popEnterTransition = { navEnterTransition() },
        exitTransition = { navExitTransition() },
        popExitTransition = { navExitTransition() }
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
            MainNavHost(
                appViewModel = appViewModel
            )
        }
    }
}