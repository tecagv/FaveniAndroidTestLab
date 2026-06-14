package br.edu.faveni.testesandroid.data

import br.edu.faveni.testesandroid.domain.StudyTask

/**
 * Contrato de acesso aos dados das atividades.
 *
 * A interface permite trocar a implementação concreta sem alterar o repositório.
 * Em aula, isso ajuda a explicar inversão de dependência e testabilidade.
 * Uma implementação pode ser em memória, Room, Retrofit, Firebase, Supabase etc.
 */
interface TaskDataSource {

    /**
     * Retorna a lista atual de atividades.
     */
    fun getTasks(): List<StudyTask>

    /**
     * Adiciona uma nova atividade e devolve o objeto criado.
     */
    fun addTask(title: String): StudyTask
}
