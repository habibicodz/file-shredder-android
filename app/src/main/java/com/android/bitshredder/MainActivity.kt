package com.android.bitshredder

import android.app.ComponentCaller
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.graphics.toArgb
import androidx.core.splashscreen.SplashScreen
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.rememberNavController
import com.android.bitshredder.navgraph.AppNavGraph
import com.android.bitshredder.navhosts.AppNavHost
import com.android.bitshredder.ui.theme.BackgroundColor
import com.android.bitshredder.utils.PreferenceUtil
import com.android.bitshredder.utils.SettingsUtil
import com.android.bitshredder.viewmodels.AppViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    private lateinit var windowInsetsControllerCompat: WindowInsetsControllerCompat
    private lateinit var appViewModel: AppViewModel
    private lateinit var splashScreen: SplashScreen
    private var showSplashScreen = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        splashScreen = installSplashScreen()
        splashScreen.setKeepOnScreenCondition {
            return@setKeepOnScreenCondition showSplashScreen
        }

        appViewModel = ViewModelProvider(this)[AppViewModel::class.java]
        window.statusBarColor = BackgroundColor.toArgb()
        window.navigationBarColor = BackgroundColor.toArgb()
        windowInsetsControllerCompat = WindowInsetsControllerCompat(window, window.decorView)
        windowInsetsControllerCompat.isAppearanceLightStatusBars = true
        windowInsetsControllerCompat.isAppearanceLightNavigationBars = true
        setContent {
            val appNavController = rememberNavController()
            val coroutineScope = rememberCoroutineScope()

            LaunchedEffect(true) {
                coroutineScope.launch {
                    appNavController.navigate(getInitialScreen())
                    delay(500)
                    showSplashScreen = false
                }
            }

            AppNavHost(
                navController = appNavController,
                startDestination = AppNavGraph.Splash,
                onGrant = {
                    grantStoragePermission()
                },
                onResetGraph = {
                    appNavController.navigate(getInitialScreen()) {
                        popUpTo(appNavController.graph.id) {
                            inclusive = true
                        }
                    }
                }
            )
        }
    }

    private fun getInitialScreen(): AppNavGraph {
        return if (!PreferenceUtil.isWelcomeFinished(applicationContext)) {
            AppNavGraph.Welcome
        } else if (!SettingsUtil.isStorageGranted(applicationContext)) {
            AppNavGraph.Permission
        } else {
            AppNavGraph.Main
        }
    }

    private fun grantStoragePermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            val intent = Intent(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION)
            startActivityForResult(
                intent,
                STORAGE_PERMISSION_REQUEST_CODE
            )
        } else {
            requestPermissions(
                arrayOf(
                    android.Manifest.permission.WRITE_EXTERNAL_STORAGE
                ),
                STORAGE_PERMISSION_REQUEST_CODE
            )
        }
    }

    companion object {
        const val STORAGE_PERMISSION_REQUEST_CODE = 0xFF1234
    }
}