package com.learn.navigationdemo.feature_home

import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import com.learn.navigationdemo.navigation.HomeScreen
import com.learn.navigationdemo.navigation.MovieList
import com.learn.navigationdemo.navigation.Profile

fun EntryProviderScope<NavKey>.homeEntries(
    backStack: NavBackStack<NavKey>
) {
    entry<HomeScreen> {
        HomeScreen(
            onNavigateToProfile = {
                backStack.add(Profile)
            },
            onNavigateToMovieList = {
                backStack.add(MovieList)
            })
    }
}