package com.learn.navigationdemo.feature_movies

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
fun ReviewScreen(
    movieId: Int,
    review: String,
    onBack: () -> Unit
) {

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Reviews",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Reviews for movie $movieId is $review"
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onBack
        ) {
            Text("Back")
        }
    }
}