package com.learn.navigationdemo.feature_profile

import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import com.learn.navigationdemo.navigation.Profile

fun EntryProviderScope<NavKey>.profileEntries(
    backStack: NavBackStack<NavKey>
) {
    entry<Profile> {
        ProfileScreen(onBack = { backStack.removeLastOrNull() })
    }
}