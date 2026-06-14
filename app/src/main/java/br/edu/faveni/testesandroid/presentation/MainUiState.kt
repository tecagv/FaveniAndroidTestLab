package br.edu.faveni.testesandroid.presentation

import br.edu.faveni.testesandroid.domain.StudyTask

/**
 * Estado completo da tela principal.
 *
 * Em interfaces declarativas, como Jetpack Compose, a tela deve ser uma função do
 * estado. Isso significa que, quando o estado muda, a interface pode ser redesenhada
 * de forma previsível. Aqui concentramos tudo o que a Activity precisa exibir.
 */
data class MainUiState(
    val userName: String = "",
    val password: String = "",
    val loginMessage: String = "Preencha os campos para validar a regra de login.",
    val executedTests: Int = 0,
    val totalTests: Int = 3,
    val progressPercentage: Int = 0,
    val tasks: List<StudyTask> = emptyList(),
    val lastRepositoryMessage: String = "Nenhuma atividade nova adicionada."
)
