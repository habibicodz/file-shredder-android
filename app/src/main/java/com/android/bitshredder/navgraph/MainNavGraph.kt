package com.android.bitshredder.navgraph

import kotlinx.serialization.Serializable

@Serializable
sealed class MainNavGraph {
    @Serializable
    data object Main: MainNavGraph()

    @Serializable
    data object Settings: MainNavGraph()

    @Serializable
    data object ShredderProgress: MainNavGraph()

    @Serializable
    data object FileExplorer: MainNavGraph()
}