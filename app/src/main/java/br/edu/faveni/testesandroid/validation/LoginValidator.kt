package br.edu.faveni.testesandroid.validation

/**
 * Validador de credenciais utilizado pelo aplicativo de demonstração.
 *
 * Este objeto concentra regras de negócio independentes da interface. Isso é
 * importante porque a interface pode mudar, mas a regra deve continuar testável
 * e reaproveitável. Por esse motivo, esta classe é coberta por testes unitários.
 */
object LoginValidator {

    /**
     * Valida o nome e a senha informados pelo usuário.
     *
     * Regras aplicadas no exemplo:
     * 1. O nome não pode ficar vazio.
     * 2. A senha precisa ter pelo menos 6 caracteres.
     * 3. Ao passar pelas regras, o login é considerado válido para fins didáticos.
     *
     * @param name Nome digitado pelo aluno.
     * @param password Senha digitada pelo aluno.
     * @return LoginValidationResult com status e mensagem de retorno.
     */
    fun validate(name: String, password: String): LoginValidationResult {
        val trimmedName = name.trim()

        return when {
            trimmedName.isEmpty() -> LoginValidationResult(
                isValid = false,
                message = "Informe o nome do aluno."
            )

            password.length < 6 -> LoginValidationResult(
                isValid = false,
                message = "Informe uma senha com pelo menos 6 caracteres."
            )

            else -> LoginValidationResult(
                isValid = true,
                message = "Credenciais válidas para o laboratório de testes."
            )
        }
    }
}
