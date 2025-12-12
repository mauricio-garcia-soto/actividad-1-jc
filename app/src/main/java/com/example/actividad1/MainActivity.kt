package com.example.actividad1

import android.content.Intent
import android.os.Bundle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.BottomAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.actividad1.ui.theme.Actividad1Theme
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBar
import androidx.navigation.NavController


        class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Actividad1Theme {
                val navController = rememberNavController()

                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = { Text("App fea ", color = Color.White) },
                            navigationIcon = {
                                IconButton(onClick = { navController.popBackStack() }) {
                                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                                }
                            },
                            actions = {
                                IconButton(onClick = { }) {
                                    Icon(Icons.Filled.Menu, contentDescription = "Menu")
                                }
                            },
                            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Blue)
                        )
                    },
                    bottomBar = {
                        BottomAppBar {
                            IconButton(onClick = { navController.navigate("MainActivity") }) {
                                Icon(Icons.Filled.Home, contentDescription = "Casa")
                            }
                            IconButton(onClick = { navController.navigate("Pantalla2") }) {
                                Icon(Icons.Filled.Face, contentDescription = "Cara")
                            }
                            IconButton(onClick = { navController.navigate("PantallaMusica") }) {
                                Icon(painterResource(R.drawable.outline_audio_file_24), contentDescription = "Musica")
                            }
                        }
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "MainActivity",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("MainActivity") { Greeting(navController=navController) }
                        composable("Pantalla2") { GreetingRow(navController=navController) }
                        composable("PantallaMusica") { PantallaMusica(navController) }
                    }
                }
            }
        }
    }
        }







@Composable
fun Greeting(modifier: Modifier = Modifier, navController: NavController) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colorResource(R.color.rojo))
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        repeat(30) {
            Text(
                text = stringResource(R.string.nombre_1),
                color = Color.White
            )
        }


        Image(
            painter = painterResource(R.drawable.pixnio),
            contentDescription = "imagen1"
        )

    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Actividad1Theme {

    }
}