package br.edu.faveni.testesandroid

import br.edu.faveni.testesandroid.domain.ProgressCalculator
import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Testes unitários do cálculo de progresso.
 *
 * O objetivo é validar casos normais e casos de borda. Casos de borda são entradas
 * extremas ou inesperadas que poderiam quebrar a aplicação se não fossem tratadas.
 */
class ProgressCalculatorTest {

    @Test
    fun `deve calcular percentual corretamente`() {
        val progress = ProgressCalculator.calculatePercentage(
            executed = 2,
            total = 4
        )

        assertEquals(50, progress)
    }

    @Test
    fun `deve retornar zero quando total for zero`() {
        val progress = ProgressCalculator.calculatePercentage(
            executed = 1,
            total = 0
        )

        assertEquals(0, progress)
    }

    @Test
    fun `deve limitar percentual em cem quando executado for maior que total`() {
        val progress = ProgressCalculator.calculatePercentage(
            executed = 10,
            total = 3
        )

        assertEquals(100, progress)
    }
}
