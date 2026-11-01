package com.ivanribes.calculadorajcivanribes.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ivanribes.calculadorajcivanribes.ui.theme.CalculadoraJCIvanRibesTheme

@Composable
fun PantallaCalculadora(texto: String, tamanioTexto: TextUnit, altura: Dp) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(altura)
            .background(
                color = MaterialTheme.colorScheme.primary,
                shape = RoundedCornerShape(12.dp)
            )
            .border(
                width = 2.dp,
                color = Color.Black,
                shape = RoundedCornerShape(12.dp)
            )
            .padding(8.dp),
        contentAlignment = Alignment.CenterEnd
    ) {
        Text(
            text = texto,
            fontSize = tamanioTexto,
            color = MaterialTheme.colorScheme.onPrimary,
            maxLines = 1
        )
    }
}

@Preview
@Composable
fun PantallaPre() {
    CalculadoraJCIvanRibesTheme(darkTheme = false) {
        PantallaCalculadora("-", 30.sp, 75.dp)
    }
}

@Preview
@Composable
fun PantallaPreDark() {
    CalculadoraJCIvanRibesTheme(darkTheme = true) {
        PantallaCalculadora("-", 30.sp, 75.dp)
    }
}