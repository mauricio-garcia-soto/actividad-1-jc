        package com.example.actividad1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import com.example.actividad1.ui.theme.Actividad1Theme
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.BottomAppBar
import androidx.navigation.NavController

        class Actividad2 : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Actividad1Theme {


            }
        }
    }
}

@Composable
fun GreetingRow(modifier: Modifier = Modifier, navController: NavController) {
    Row(
        modifier = modifier.fillMaxSize()
            .background(colorResource(R.color.azul)),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    )
    {
        LazyColumn(
            modifier = modifier,
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        )
        {

            item { Text(stringResource(R.string.nombre_1)) }
            item { Text(stringResource(R.string.nombre_2)) }
            item { Text(stringResource(R.string.nombre_3)) }
            item { Text(stringResource(R.string.nombre_4)) }
            item { Text(stringResource(R.string.nombre_5)) }
            item { Text(stringResource(R.string.nombre_5)) }
            item { Text(stringResource(R.string.nombre_5)) }
            item { Text(stringResource(R.string.nombre_5)) }
            item { Text(stringResource(R.string.nombre_5)) }
            item { Text(stringResource(R.string.nombre_5)) }
            item { Text(stringResource(R.string.nombre_5)) }
            item { Text(stringResource(R.string.nombre_5)) }
            item { Text(stringResource(R.string.nombre_5)) }
            item { Text(stringResource(R.string.nombre_5)) }
            item { Text(stringResource(R.string.nombre_5)) }
            item { Text(stringResource(R.string.nombre_5)) }
            item { Text(stringResource(R.string.nombre_5)) }
            item { Text(stringResource(R.string.nombre_5)) }
            item { Text(stringResource(R.string.nombre_5)) }
            item { Text(stringResource(R.string.nombre_5)) }
            item { Text(stringResource(R.string.nombre_5)) }
            item { Text(stringResource(R.string.nombre_5)) }
            item { Text(stringResource(R.string.nombre_5)) }
            item { Text(stringResource(R.string.nombre_5)) }
            item { Text(stringResource(R.string.nombre_5)) }
            item { Text(stringResource(R.string.nombre_5)) }
            item { Text(stringResource(R.string.nombre_5)) }
            item { Text(stringResource(R.string.nombre_5)) }
            item { Text(stringResource(R.string.nombre_5)) }
            item { Text(stringResource(R.string.nombre_5)) }
            item { Text(stringResource(R.string.nombre_5)) }
            item { Text(stringResource(R.string.nombre_5)) }
            item { Text(stringResource(R.string.nombre_5)) }


            item {
                Image(
                    painter = painterResource(R.drawable.pixnio),
                    contentDescription = "imagen1"
                )
            }


        }


    }
}


@Preview(showBackground = true)
@Composable
fun GreetingRowPreview() {
    Actividad1Theme {

    }
}