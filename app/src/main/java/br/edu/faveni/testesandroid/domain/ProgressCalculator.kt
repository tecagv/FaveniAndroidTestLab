package br.edu.faveni.testesandroid.domain

/**
 * Classe utilitária responsável por calcular o progresso de execução dos testes.
 *
 * Como a regra não depende de Android, banco de dados ou interface gráfica, ela é
 * um ótimo exemplo de código adequado para teste unitário local. Testes unitários
 * devem priorizar funções puras e regras de negócio pequenas, rápidas e previsíveis.
 */
object ProgressCalculator {

    /**
     * Calcula um percentual inteiro entre 0 e 100.
     *
     * A função protege o aplicativo contra entradas inválidas:
     * - total menor ou igual a zero retorna 0;
     * - quantidade executada negativa é tratada como 0;
     * - quantidade executada maior que o total é limitada ao próprio total.
     *
     * @param executed Quantidade de testes já executados.
     * @param total Quantidade total de testes previstos.
     * @return Percentual de progresso, sempre limitado entre 0 e 100.
     */
    fun calculatePercentage(executed: Int, total: Int): Int {
        if (total <= 0) return 0

        val safeExecuted = executed.coerceIn(minimumValue = 0, maximumValue = total)
        return (safeExecuted * 100) / total
    }
}
