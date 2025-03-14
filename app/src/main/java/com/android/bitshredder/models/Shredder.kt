package com.android.bitshredder.models

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
sealed class Shredder {
    @Serializable
    data object FreeSpaceShredder : Shredder()
}

fun Shredder.toJsonString() = Json.encodeToString(Shredder.serializer(), this)

fun String.jsonStringToShredder() =
    Json.decodeFromString<Shredder>(this)