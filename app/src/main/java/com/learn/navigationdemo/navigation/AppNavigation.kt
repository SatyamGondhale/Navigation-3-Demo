package com.learn.navigationdemo.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.learn.navigationdemo.feature_home.homeEntries
import com.learn.navigationdemo.feature_movies.movieEntries
import com.learn.navigationdemo.feature_profile.profileEntries

@Composable
fun AppNavigation() {

    // Heart of Navigation3, creates BackStack
    val backStack = rememberNavBackStack(HomeScreen)
    // Similar like NavHost from Navigation Component - renders current state of UI

    NavDisplay(
        /* We have given the backstack list to the NavDisplay.
        Whenever the list changes, NavDisplay automaticaly updates UI */
        backStack = backStack,
        // Global Animations
        transitionSpec = {
            slideInHorizontally(
                initialOffsetX = { it },
                animationSpec = tween(400)
            ) togetherWith
                    slideOutHorizontally(
                        targetOffsetX = { -it },
                        animationSpec = tween(400)
                    )
        },
        popTransitionSpec = {
            slideInHorizontally(
                initialOffsetX = { -it },
                animationSpec = tween(400)
            ) togetherWith
                    slideOutHorizontally(
                        targetOffsetX = { it },
                        animationSpec = tween(400)
                    )

        },
        predictivePopTransitionSpec = {
            slideInHorizontally(
                initialOffsetX = { -it },
                animationSpec = tween(400)
            ) togetherWith
                    slideOutHorizontally(
                        targetOffsetX = { it },
                        animationSpec = tween(400)
                    )

        },
        onBack = {
            backStack.removeLastOrNull()
        },
        /* Navigation internally creates like this NavEntry(Home), NavEntry(MovieList) etc
        Each entry has its own lifecycle & state & decorators wrap each of these entries individually.
        If we have VM we need VMStoreOwner that will store this VM.
        rememberViewModelStoreNavEntryDecorator - This creates StoreOwner for each NavEntry & expose it through LocalViewModelStoreOwner
        rememberSaveableStateHolderNavEntryDecorator - This creates SaveableStateHolder for each NavEntry & ensure that calls to rememberSaveable within the content work properly and that state can be saved
        Observe Notes in MovieDetailScreen with & without this decorator
         */
        entryDecorators = listOf(
            rememberViewModelStoreNavEntryDecorator(),
            rememberSaveableStateHolderNavEntryDecorator()
        ),
        /* entryProvider helps what should be displayed on the screen.
        Means, when HomeScreen is on top display HomeScreen.
        * */
        entryProvider = entryProvider {
            homeEntries(backStack)
            movieEntries(backStack)
            profileEntries(backStack)

        })
}