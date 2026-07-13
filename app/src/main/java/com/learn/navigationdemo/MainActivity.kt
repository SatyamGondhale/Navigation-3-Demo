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
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.learn.navigationdemo.navigation.AppNavigation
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
                AppNavigation()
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