package br.edu.faveni.testesandroid.domain

/**
 * Representa uma atividade didática exibida no aplicativo.
 *
 * Esta classe foi deixada propositalmente simples para facilitar os testes unitários.
 * Em um aplicativo real, um modelo semelhante poderia vir de um banco de dados,
 * de uma API REST ou de outro serviço de persistência.
 *
 * @property id Identificador único da atividade.
 * @property title Texto apresentado ao usuário.
 * @property completed Informa se a atividade já foi concluída.
 */
data class StudyTask(
    val id: Int,
    val title: String,
    val completed: Boolean
)
