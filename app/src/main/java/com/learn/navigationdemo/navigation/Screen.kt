package com.learn.navigationdemo.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

/*
* To restore them after process death or configuration changes, it needs to serialize them
* Home has no arguments do data object is used
* Using concept of typed destinations not String routes
* */
@Serializable
data object HomeScreen : NavKey

@Serializable
data object Profile : NavKey

@Serializable
data class MovieDetail(val movieId: Int, val movieName: String) : NavKey

@Serializable
data object MovieList : NavKey

@Serializable
data class Reviews(
    val movieId: Int, val movieName: String
) : NavKey