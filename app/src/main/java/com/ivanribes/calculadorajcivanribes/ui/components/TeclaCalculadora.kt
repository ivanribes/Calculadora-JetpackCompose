package com.ivanribes.calculadorajcivanribes.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ivanribes.calculadorajcivanribes.ui.theme.CalculadoraJCIvanRibesTheme

@Composable
fun TecladoCalculadora(onTeclaPulsada: (String) -> Unit) {

    val teclas = listOf(
        "←", "AC", "%", "÷",
        "7", "8", "9", "×",
        "4", "5", "6", "−",
        "1", "2", "3", "+",
        ".", "0", "↵", "="
    )

    LazyVerticalGrid(
        GridCells.Fixed(4),
        modifier = Modifier.wrapContentSize(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(teclas) {
            Button(onClick = { onTeclaPulsada(it)},
                modifier = Modifier.fillMaxSize().border(width = 2.dp, color = Color.Black, shape = CircleShape).aspectRatio(1f),
                shape = CircleShape
            ) {
                Text(text = it,
                    fontSize = 20.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(0.dp),
                    maxLines = 1)
            }
        }
    }
}

@Preview
@Composable
fun TeclaPreview() {
    CalculadoraJCIvanRibesTheme(darkTheme = false) {
        TecladoCalculadora {}
    }
}

@Preview
@Composable
fun TeclaPreviewDark() {
    CalculadoraJCIvanRibesTheme(darkTheme = true) {
        TecladoCalculadora {}
    }
}