package com.learn.navigationdemo.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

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

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onReviews
        ) {
            Text("Reviews")
        }
    }

}