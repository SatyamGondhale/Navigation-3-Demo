package com.learn.navigationdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.metadata
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.learn.navigationdemo.navigation.HomeScreen
import com.learn.navigationdemo.navigation.MovieDetail
import com.learn.navigationdemo.navigation.MovieList
import com.learn.navigationdemo.navigation.Profile
import com.learn.navigationdemo.navigation.Reviews
import com.learn.navigationdemo.screens.HomeScreen
import com.learn.navigationdemo.screens.MovieDetailScreen
import com.learn.navigationdemo.screens.MovieListScreen
import com.learn.navigationdemo.screens.ProfileScreen
import com.learn.navigationdemo.screens.ReviewScreen
import com.learn.navigationdemo.ui.theme.Navigation3DemoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Navigation3DemoTheme {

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
                        entry<Reviews>(
                            // Override animation for Reviews
                            metadata = metadata {
                                put(NavDisplay.TransitionKey) {
                                    slideInVertically() togetherWith
                                            ExitTransition.KeepUntilTransitionsFinished
                                }
                            }
                        ) { key ->
                            ReviewScreen(
                                movieId = key.movieId,
                                review = "Superhit Movie !!!",
                                onBack = { backStack.removeLastOrNull() })
                        }
                    })
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Navigation3DemoTheme {
        Greeting("Android")
    }
}