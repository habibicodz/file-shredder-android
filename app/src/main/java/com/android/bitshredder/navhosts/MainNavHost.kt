package com.android.bitshredder.navhosts

import android.app.Activity
import android.content.Context
import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.android.bitshredder.models.Shredder
import com.android.bitshredder.models.toJsonString
import com.android.bitshredder.navgraph.MainNavGraph
import com.android.bitshredder.screens.main.MainScreen
import com.android.bitshredder.screens.main.SettingsScreen
import com.android.bitshredder.screens.main.ShredderProgressScreen
import com.android.bitshredder.ui.animations.navEnterTransition
import com.android.bitshredder.ui.animations.navExitTransition
import com.android.bitshredder.utils.SettingsUtil
import com.android.bitshredder.viewmodels.AppViewModel
import com.android.bitshredder.viewmodels.MainViewModel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@Composable
fun MainNavHost(
    appViewModel: AppViewModel
) {
    val context: Context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val activity: Activity? = context as? Activity?
    val navController = rememberNavController()
    val mainViewModel: MainViewModel = viewModel()
    val lifecycleOwner = LocalLifecycleOwner.current
    val formattedAvailableSpace by mainViewModel.formatedAvailableSpace.collectAsStateWithLifecycle()
    val formattedTotalSpace by mainViewModel.formatedTotalSpace.collectAsStateWithLifecycle()
    val freeSpaceProgress by mainViewModel.freeSpaceProgress.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        activity?.let {
            if (SettingsUtil.canAskPostNotificationPermission(it) && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                it.requestPermissions(
                    arrayOf(android.Manifest.permission.POST_NOTIFICATIONS),
                    SettingsUtil.NOTIFICATION_PERMISSION_CODE
                )
            }
        }

        coroutineScope.launch {
            launch {
                appViewModel.isShredderServiceRunning.collectLatest { isRunning ->
                    val isShredProgressShow =
                        navController.currentBackStackEntry?.destination?.hasRoute(
                            MainNavGraph.ShredderProgress::class
                        ) == true

                    if (isRunning && !isShredProgressShow
                    ) {
                        navController.navigate(
                            MainNavGraph.ShredderProgress
                        )
                    } else if (!isRunning && isShredProgressShow
                    ) {
                        navController.popBackStack()
                    }
                }
            }
        }

        lifecycleOwner.lifecycle.currentStateFlow.collect { lifecycleState ->
            when (lifecycleState) {
                Lifecycle.State.RESUMED -> {
                    mainViewModel.updateStorageInfo()
                }

                else -> {

                }
            }
        }
    }

    NavHost(
        navController = navController,
        startDestination = MainNavGraph.Main,
        enterTransition = { navEnterTransition() },
        popEnterTransition = { navEnterTransition() },
        exitTransition = { navExitTransition() },
        popExitTransition = { navExitTransition() }
    ) {
        composable<MainNavGraph.Main> {
            MainScreen(
                formatedAvailableSpace = formattedAvailableSpace,
                formattedTotalSpace = formattedTotalSpace,
                freeSpaceProgress = freeSpaceProgress,
                onStartShredFreeSpace = {
                    appViewModel.startShredding(
                        Bundle().also {
                            it.putString("shredder_object", Shredder.FreeSpaceShredder.toJsonString())
                        }
                    )
                },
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

        composable<MainNavGraph.ShredderProgress> {
            ShredderProgressScreen(
                onCloseConfirmed = {
                    appViewModel.stopShredding()
                }
            )
        }
    }
}