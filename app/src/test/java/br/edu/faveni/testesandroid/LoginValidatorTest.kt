package br.edu.faveni.testesandroid

import br.edu.faveni.testesandroid.validation.LoginValidator
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Testes unitários da classe LoginValidator.
 *
 * Teste unitário verifica uma unidade pequena de código, normalmente uma função,
 * classe ou regra de negócio. Ele deve ser rápido, independente de interface e
 * capaz de apontar exatamente onde a regra falhou.
 */
class LoginValidatorTest {

    @Test
    fun `deve rejeitar nome vazio`() {
        val result = LoginValidator.validate(
            name = "   ",
            password = "123456"
        )

        assertFalse(result.isValid)
        assertEquals("Informe o nome do aluno.", result.message)
    }

    @Test
    fun `deve rejeitar senha com menos de seis caracteres`() {
        val result = LoginValidator.validate(
            name = "Maria",
            password = "123"
        )

        assertFalse(result.isValid)
        assertEquals("Informe uma senha com pelo menos 6 caracteres.", result.message)
    }

    @Test
    fun `deve aceitar nome e senha validos`() {
        val result = LoginValidator.validate(
            name = "João",
            password = "123456"
        )

        assertTrue(result.isValid)
        assertEquals(
            "Credenciais válidas para o laboratório de testes.",
            result.message
        )
    }
}
