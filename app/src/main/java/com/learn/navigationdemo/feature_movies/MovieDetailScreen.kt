package com.learn.navigationdemo.feature_movies

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.learn.navigationdemo.viewmodel.MovieViewModel

@Composable
fun MovieDetailScreen(
    movieId: Int,
    movieName: String,
    onReviews: () -> Unit,
    onBack: () -> Unit
) {

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        val movieViewModel: MovieViewModel = viewModel()
        // Used rememberSaveable - just to preserve value and restore after configuration changes
        var isFavorite by rememberSaveable {
            mutableStateOf(false)
        }

        var notes by rememberSaveable {
            mutableStateOf("")
        }

        Text(
            text = "Movie Detail",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Movie Id = $movieId & Movie Name = $movieName"
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            if (isFavorite)
                "Favorite"
            else
                "Not Favorite"
        )

        Button(
            onClick = {
                isFavorite = !isFavorite
            }
        ) {
            Text("Toggle Favorite")
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = notes,
            onValueChange = {
                notes = it
            },
            label = {
                Text("Notes")
            }
        )

        Button(
            onClick = onBack
        ) {
            Text("Back")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onReviews
        ) {
            Text("Reviews")
        }
    }

}