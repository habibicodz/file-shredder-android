package com.android.bitshredder.navgraph

import kotlinx.serialization.Serializable

@Serializable
sealed class AppNavGraph {
    @Serializable
    data object Splash: AppNavGraph()

    @Serializable
    data object Welcome: AppNavGraph()

    @Serializable
    data object Permission: AppNavGraph()

    @Serializable
    data object Main: AppNavGraph()
}