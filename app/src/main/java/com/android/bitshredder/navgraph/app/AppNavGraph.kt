package com.android.bitshredder.navgraph.app

sealed class AppNavGraph {
    data object Splash: AppNavGraph()
    data object Welcome: AppNavGraph()
    data object Permission: AppNavGraph()
    data object Main: AppNavGraph()
}