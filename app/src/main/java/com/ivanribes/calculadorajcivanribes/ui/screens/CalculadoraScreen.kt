package com.ivanribes.calculadorajcivanribes.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ivanribes.calculadorajcivanribes.ui.components.BotonControl
import com.ivanribes.calculadorajcivanribes.ui.components.PantallaCalculadora
import com.ivanribes.calculadorajcivanribes.ui.components.TecladoCalculadora
import com.ivanribes.calculadorajcivanribes.ui.theme.CalculadoraJCIvanRibesTheme
import com.ivanribes.calculadorajcivanribes.ui.theme.TemaCalculadora

@Composable
fun CalculadoraScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            BotonControl("H", TemaCalculadora.colores.historial)
            BotonControl("?", TemaCalculadora.colores.ayuda)
            BotonControl("X", TemaCalculadora.colores.salir)
        }
        PantallaCalculadora("12 x 5", 20.sp)
        PantallaCalculadora("195", 32.sp)
        Box( modifier = Modifier
            .fillMaxWidth()
            .weight(1f)
            .background(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(12.dp)
            )
            .border(
                width = 2.dp,
                color = Color.Black,
                shape = RoundedCornerShape(12.dp)
            )
            .padding(12.dp)) {

            TecladoCalculadora(onTeclaPulsada = { print(it) })
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun CalculadoraScreenPre() {
    CalculadoraJCIvanRibesTheme(darkTheme = false) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.background
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                CalculadoraScreen()
            }
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun CalculadoraScreenPreDark() {
    CalculadoraJCIvanRibesTheme(darkTheme = true) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.background
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                CalculadoraScreen()
            }
        }
    }
}

