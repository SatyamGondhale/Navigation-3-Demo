package com.learn.navigationdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.learn.navigationdemo.navigation.HomeScreen
import com.learn.navigationdemo.navigation.MovieDetail
import com.learn.navigationdemo.navigation.Profile
import com.learn.navigationdemo.screens.HomeScreen
import com.learn.navigationdemo.screens.MovieDetailScreen
import com.learn.navigationdemo.screens.ProfileScreen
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
                    onBack = {
                        backStack.removeLastOrNull()
                    },
                    /* entryProvider helps what should be displayed on the screen.
                    Means, when HomeScreen is on top display HomeScreen.
                    * */
                    entryProvider = entryProvider {
                        entry<HomeScreen> {
                            HomeScreen(
                                onNavigateToProfile = {
                                    backStack.add(Profile)
                                },
                                onNavigateToMovie = {
                                    backStack.add(MovieDetail(movieId = 101, movieName = "Mission Impossible"))
                                })
                        }
                        entry<Profile> {
                            ProfileScreen(onBack = { backStack.removeLastOrNull() })
                        }
                        entry<MovieDetail> { key ->
                            MovieDetailScreen(movieId = key.movieId, movieName = key.movieName, onBack = { backStack.removeLastOrNull() })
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