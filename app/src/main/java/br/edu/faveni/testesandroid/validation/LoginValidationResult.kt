package br.edu.faveni.testesandroid.validation

/**
 * Resultado da validação de credenciais digitadas pelo aluno.
 *
 * Separar o resultado em uma classe própria torna a regra mais clara e facilita
 * a escrita de testes. Em vez de retornar apenas true/false, o aplicativo também
 * informa ao usuário o motivo da validação falhar.
 *
 * @property isValid true quando as credenciais passam pelas regras definidas.
 * @property message Mensagem didática que será exibida na interface.
 */
data class LoginValidationResult(
    val isValid: Boolean,
    val message: String
)
