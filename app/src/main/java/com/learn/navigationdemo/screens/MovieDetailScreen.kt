package com.learn.navigationdemo.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun MovieDetailScreen(
    movieId: Int,
    movieName: String,
    onBack: () -> Unit
) {

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Movie Detail",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Movie Id = $movieId & Movie Name = $movieName"
        )

        Button(
            onClick = onBack
        ) {

            Text("Back")

        }

    }

}