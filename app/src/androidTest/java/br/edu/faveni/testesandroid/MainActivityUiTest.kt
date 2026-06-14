package br.edu.faveni.testesandroid

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextInput
import org.junit.Rule
import org.junit.Test

/**
 * Testes de interface de usuário com Jetpack Compose.
 *
 * Este tipo de teste executa em um emulador ou dispositivo físico. Ele valida se
 * elementos visuais aparecem e se a interação do usuário produz os resultados
 * esperados. Por isso, é mais lento que teste unitário, mas muito útil para fluxos
 * críticos da tela.
 */
class MainActivityUiTest {

    /**
     * Regra do Compose que inicia a MainActivity antes de cada teste.
     */
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun deveExibirLogoETituloPrincipal() {
        composeRule
            .onNodeWithContentDescription("Logomarca Faveni")
            .assertIsDisplayed()

        composeRule
            .onNodeWithText("Laboratório de Testes em Android com Kotlin")
            .assertIsDisplayed()
    }

    @Test
    fun deveExibirMensagemDeErroQuandoSenhaForCurta() {
        composeRule.onNodeWithTag("nameInput").performTextInput("Aluno")
        composeRule.onNodeWithTag("passwordInput").performTextInput("123")
        composeRule.onNodeWithTag("validateButton").performClick()

        composeRule
            .onNodeWithText("Informe uma senha com pelo menos 6 caracteres.")
            .assertIsDisplayed()
    }

    @Test
    fun deveAtualizarProgressoAteCemPorCento() {
        composeRule.onNodeWithTag("runNextTestButton").performClick()
        composeRule.onNodeWithTag("runNextTestButton").performClick()
        composeRule.onNodeWithTag("runNextTestButton").performClick()

        composeRule
            .onNodeWithTag("progressText")
            .assertTextContains("100%")
    }

    @Test
    fun deveAdicionarAtividadeNaLista() {
        composeRule
            .onNodeWithTag("addTaskButton")
            .performScrollTo()
            .performClick()

        composeRule
            .onNodeWithText("• Atividade 4: Teste didático executado")
            .assertIsDisplayed()
    }
}
