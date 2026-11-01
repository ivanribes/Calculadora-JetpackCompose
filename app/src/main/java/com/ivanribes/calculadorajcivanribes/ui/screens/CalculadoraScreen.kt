package com.ivanribes.calculadorajcivanribes.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment.Companion.Center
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
fun CalculadoraScreen(onSalir: () -> Unit) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp),
        verticalArrangement = Arrangement.Center
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            BotonControl(
                "H",
                TemaCalculadora.colores.historial,
                Modifier.weight(1f)
            )

            BotonControl(
                "?",
                TemaCalculadora.colores.ayuda,
                Modifier.weight(1f)
            )

            BotonControl(
                "☾",
                MaterialTheme.colorScheme.primary,
                Modifier.weight(1f)
            )

            BotonControl(
                "X",
                TemaCalculadora.colores.salir,
                Modifier.weight(1f),
                onClick = onSalir
            )
        }
        Spacer(modifier = Modifier.size(10.dp))
        PantallaCalculadora("12 x 5", 20.sp, 40.dp)
        Spacer(modifier = Modifier.size(10.dp))
        PantallaCalculadora("195", 32.sp, 75.dp)
        Spacer(modifier = Modifier.size(10.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
                .background(
                    color = MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(12.dp)
                )
                .border(
                    width = 2.dp,
                    color = Color.Black,
                    shape = RoundedCornerShape(12.dp)
                )
                .padding(12.dp),
            contentAlignment = Center

        ) {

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
                CalculadoraScreen({})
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
                CalculadoraScreen({})
            }
        }
    }
}

