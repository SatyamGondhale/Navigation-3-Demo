package com.learn.navigationdemo.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.learn.navigationdemo.navigation.scenes.MyMasterDetailSceneStrategy
import com.learn.navigationdemo.navigation.scenes.MySinglePaneSceneStrategy
import com.learn.navigationdemo.navigation.scenes.PaddingSceneDecoratorStrategy
import com.learn.navigationdemo.screens.HomeScreen
import com.learn.navigationdemo.screens.MovieDetailScreen
import com.learn.navigationdemo.screens.MovieListScreen
import com.learn.navigationdemo.screens.ProfileScreen
import com.learn.navigationdemo.screens.ReviewScreen

@Composable
fun AppNavigation() {

    // Use this for Single Pane
    /* val myStrategy = remember {
         MySinglePaneSceneStrategy<NavKey>()
     }*/

    // use this for Master Detail type
    val myStrategy = remember {
        MyMasterDetailSceneStrategy<NavKey>()
    }


    // Heart of Navigation3, creates BackStack
    val backStack = rememberNavBackStack(HomeScreen)
    // Similar like NavHost from Navigation Component - renders current state of UI

    NavDisplay(
        /* We have given the backstack list to the NavDisplay.
        Whenever the list changes, NavDisplay automaticaly updates UI */
        backStack = backStack,
        sceneStrategies = listOf(myStrategy),
        sceneDecoratorStrategies = listOf(remember { PaddingSceneDecoratorStrategy() }),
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
            entry<HomeScreen> {
                HomeScreen(
                    onNavigateToProfile = {
                        backStack.add(Profile)
                    },
                    onNavigateToMovieList = {
                        backStack.add(MovieList)
                    })
            }
            entry<Profile> {
                ProfileScreen(onBack = { backStack.removeLastOrNull() })
            }
            entry<MovieDetail> { key ->
                MovieDetailScreen(
                    movieId = key.movieId,
                    movieName = key.movieName,
                    onBack = { backStack.removeLastOrNull() },
                    onReviews = { backStack.add(Reviews(key.movieId, key.movieName)) })
            }
            entry<MovieList> {
                MovieListScreen(onMovieClick = { movieId, movieName ->
                    backStack.add(
                        MovieDetail(movieId, movieName)
                    )
                }, onBack = { backStack.removeLastOrNull() })
            }
            entry<Reviews> { key ->
                ReviewScreen(
                    movieId = key.movieId,
                    review = "Superhit Movie !!!",
                    onBack = { backStack.removeLastOrNull() })
            }
        })
}