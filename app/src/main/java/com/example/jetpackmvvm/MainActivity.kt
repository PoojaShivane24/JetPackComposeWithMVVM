package com.example.jetpackmvvm

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.lifecycleScope
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.jetpackmvvm.network.ApiInterface
import com.example.jetpackmvvm.screens.CategoryScreen
import com.example.jetpackmvvm.screens.DetailsScreen
import com.example.jetpackmvvm.ui.theme.JetpackMVVMTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import javax.inject.Inject
import androidx.navigation.compose.composable
import androidx.navigation.navArgument

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @Inject
    lateinit var apiInterface : ApiInterface

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        /*lifecycleScope.launch {
            var response = apiInterface.getCategories()
            Log.e("TAG", "onCreate: response ${response.body()?.distinct().toString()}")
        }*/
        setContent {
            JetpackMVVMTheme {

                Scaffold(
                    topBar = {
                        TopAppBar(title = {
                            Text(text = "Tweets", color = Color.Black)
                        })
                            /*, colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = Color.Black,
                            titleContentColor = Color.White,
                            navigationIconContentColor = Color.White,
                            actionIconContentColor = Color.White))*/
                    }
                ) {
                    Box(modifier = Modifier.padding(it)) {
                        App()
                    }
                }
//                CategoryScreen()
//                DetailsScreen()
                /*Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {

                    }
                }*/
            }
        }
    }
}

@Composable
fun App() {
    val navController = rememberNavController()
    NavHost(navController, startDestination = "category") {
        composable(route = "category") {
            /*CategoryScreen(onClick = {
                navController.navigate("detail/${it}")
            })*/
            CategoryScreen {
                navController.navigate("detail/${it}")
            }
        }
        composable(route = "detail/{category}",
            arguments = listOf(
                navArgument("category") {
                    type = NavType.StringType
                }
            )) {
            DetailsScreen()
        }
    }
}
