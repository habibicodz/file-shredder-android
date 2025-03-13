package com.habibicodz.fileshredder

import android.app.ComponentCaller
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.ViewModelProvider
import com.habibicodz.fileshredder.navgraph.app.AppNavGraph
import com.habibicodz.fileshredder.screens.app.MainScreen
import com.habibicodz.fileshredder.screens.app.PermissionScreen
import com.habibicodz.fileshredder.screens.app.SplashScreen
import com.habibicodz.fileshredder.screens.app.WelcomeScreen
import com.habibicodz.fileshredder.ui.theme.BackgroundColor
import com.habibicodz.fileshredder.viewmodels.AppViewModel

class MainActivity : ComponentActivity() {
    private lateinit var windowInsetsControllerCompat: WindowInsetsControllerCompat
    private lateinit var appViewModel: AppViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        appViewModel = ViewModelProvider(this)[AppViewModel::class.java]

        enableEdgeToEdge()
        window.statusBarColor = BackgroundColor.toArgb()
        window.navigationBarColor = Color.Black.toArgb()
        windowInsetsControllerCompat = WindowInsetsControllerCompat(window, window.decorView)
        windowInsetsControllerCompat.isAppearanceLightStatusBars = true
        windowInsetsControllerCompat.isAppearanceLightNavigationBars = false
        setContent {
            val appNavGraph by appViewModel.appNavGraph.collectAsState()

            when (appNavGraph) {
                is AppNavGraph.Splash -> {
                    SplashScreen()
                }

                is AppNavGraph.Permission -> {
                    PermissionScreen(
                        onGrant = {
                            grantStoragePermission()
                        }
                    )
                }

                is AppNavGraph.Welcome -> {
                    WelcomeScreen(
                        onContinue = {
                            appViewModel.finishWelcome()
                        }
                    )
                }

                is AppNavGraph.Main -> {
                    MainScreen(

                    )
                }
            }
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

    override fun onResume() {
        super.onResume()
        appViewModel.checkStoragePermission()
    }

    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?,
        caller: ComponentCaller
    ) {
        super.onActivityResult(requestCode, resultCode, data, caller)
        if (requestCode == STORAGE_PERMISSION_REQUEST_CODE) {
            appViewModel.checkStoragePermission()
        }
    }

    companion object {
        const val STORAGE_PERMISSION_REQUEST_CODE = 0xFF1234
    }
}