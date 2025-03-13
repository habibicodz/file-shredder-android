package com.habibicodz.fileshredder.navgraph.app

sealed class AppNavGraph {
    data object Splash: AppNavGraph()
    data object Welcome: AppNavGraph()
    data object Permission: AppNavGraph()
    data object Main: AppNavGraph()
}