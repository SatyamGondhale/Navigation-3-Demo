package com.learn.navigationdemo.feature_movies

import androidx.compose.animation.ExitTransition
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.togetherWith
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.metadata
import androidx.navigation3.ui.NavDisplay
import com.learn.navigationdemo.navigation.MovieDetail
import com.learn.navigationdemo.navigation.MovieList
import com.learn.navigationdemo.navigation.Reviews

fun EntryProviderScope<NavKey>.movieEntries(
    backStack: NavBackStack<NavKey>
) {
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
}