package com.learn.navigationdemo.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel

/*
Run this flow Home -> Movie List -> Movie Detail -> Back
You will see MovieViewModel Created in logs.
When you pop the MovieDetail entry from the back stack, you see MovieViewModel Cleared
That demonstrates that the MovieViewModel is scoped to the MovieDetail NavEntry, not to the entire activity.
 */
class MovieViewModel : ViewModel() {

    init {
        Log.d("MovieVM", "MovieViewModel Created")
    }

    override fun onCleared() {
        super.onCleared()
        Log.d("MovieVM", "MovieViewModel Cleared")
    }
}