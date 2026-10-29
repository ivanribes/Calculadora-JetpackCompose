package com.ivanribes.calculadorajcivanribes.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

data class ColoresCalculadora(
    val historial: Color,
    val ayuda: Color,
    val salir: Color
)

private val ColoresClaros = ColoresCalculadora(
    historial = HistorialClaro,
    ayuda = AyudaClaro,
    salir = SalirClaro
)

private val ColoresOscuros = ColoresCalculadora(
    historial = HistorialOscuro,
    ayuda = AyudaOscuro,
    salir = SalirOscuro
)

private val LocalColoresCalculadora = staticCompositionLocalOf {
    ColoresClaros
}

object TemaCalculadora {
    val colores: ColoresCalculadora
    @Composable
    @ReadOnlyComposable
    get() = LocalColoresCalculadora.current
}
private val DarkColorScheme = darkColorScheme(
    primary = PantallaOscura,
    onPrimary = Color.White,
    background = FondoOscuro,
    surface = TecladoOscuro,
    onBackground = Color.White,
    secondary = TextoSecundarioOscuro
)

private val LightColorScheme = lightColorScheme(
    primary = PantallaClara,
    onPrimary = Color(0xFF130B0B),
    background = FondoClaro,
    surface = TecladoClaro,
    onBackground = Color.White,
    secondary = TextoSecundarioClaro
)

    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */


@Composable
fun CalculadoraJCIvanRibesTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }
    val coloresCalculadora = if (darkTheme) ColoresOscuros else ColoresClaros

    CompositionLocalProvider(
        LocalColoresCalculadora provides coloresCalculadora
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}