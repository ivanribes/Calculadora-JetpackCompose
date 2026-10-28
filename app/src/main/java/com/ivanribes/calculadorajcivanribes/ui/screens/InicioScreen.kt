package com.ivanribes.calculadorajcivanribes.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivanribes.calculadorajcivanribes.R


@Composable
fun InicioScreen() {

    Column(modifier = Modifier.fillMaxSize().padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = "CALCULADORA")
        Text(text = "Una herramienta simple para tus cálculos diarios.")
        Image(painter = painterResource(R.drawable.logo),
            contentDescription = "Logo")
        Button(onClick = {}) {
            Text(text = "EMPEZAR -> ")
        }
        Text(text = "Creado por Ivan Ribés")
    }

}

@Preview(showBackground = true,
    showSystemUi = true,
    device = "id:pixel_9a")
@Composable
fun InicioScreenPre() {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            InicioScreen()
        }
    }
}