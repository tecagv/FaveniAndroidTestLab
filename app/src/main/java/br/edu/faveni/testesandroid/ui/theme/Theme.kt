package br.edu.faveni.testesandroid.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/**
 * Tema visual do aplicativo.
 *
 * O projeto usa Material 3, biblioteca oficial do Android para interfaces modernas.
 * As cores abaixo foram escolhidas para combinar com a identidade visual presente
 * na logomarca enviada: verde institucional e dourado.
 */
private val FaveniLightColorScheme = lightColorScheme(
    primary = Color(0xFF2F7447),
    secondary = Color(0xFFB08E42),
    background = Color(0xFFF7F8F5),
    surface = Color(0xFFFFFFFF),
    onPrimary = Color(0xFFFFFFFF),
    onSecondary = Color(0xFFFFFFFF),
    onBackground = Color(0xFF1D1B20),
    onSurface = Color(0xFF1D1B20)
)

/**
 * Aplica o tema ao conteúdo do aplicativo.
 *
 * Todas as telas filhas recebem automaticamente as cores, tipografia e formas do
 * MaterialTheme, evitando repetição e mantendo padronização visual.
 */
@Composable
fun FaveniTestLabTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = FaveniLightColorScheme,
        typography = MaterialTheme.typography,
        content = content
    )
}
