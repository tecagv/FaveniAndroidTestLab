package br.edu.faveni.testesandroid.data

import br.edu.faveni.testesandroid.domain.StudyTask

/**
 * Repositório de atividades didáticas.
 *
 * O repositório funciona como uma camada intermediária entre a tela e a fonte de
 * dados. Ele centraliza regras simples de acesso, validação e preparação dos dados.
 * Esse desenho facilita testes de integração, pois permite validar a cooperação
 * entre Repository + DataSource sem depender da interface gráfica.
 */
class TaskRepository(
    private val dataSource: TaskDataSource
) {

    /**
     * Lista todas as atividades conhecidas pela fonte de dados.
     */
    fun listTasks(): List<StudyTask> = dataSource.getTasks()

    /**
     * Adiciona uma nova atividade após validar o título.
     *
     * A validação impede que a camada de dados receba uma atividade vazia.
     * Esse tipo de regra é comum em repositórios de aplicativos reais.
     *
     * @throws IllegalArgumentException quando o título fica vazio após trim().
     */
    fun addTask(title: String): StudyTask {
        val sanitizedTitle = title.trim()
        require(sanitizedTitle.isNotEmpty()) {
            "O título da atividade não pode ficar vazio."
        }

        return dataSource.addTask(sanitizedTitle)
    }
}
