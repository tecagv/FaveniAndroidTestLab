package br.edu.faveni.testesandroid.data

import br.edu.faveni.testesandroid.domain.StudyTask

/**
 * Fonte de dados em memória usada para demonstração.
 *
 * Ela não grava informações permanentemente. Quando o aplicativo é fechado,
 * os dados voltam ao estado inicial. Essa abordagem é ideal para aulas e testes,
 * porque remove dependências externas e mantém o projeto simples.
 *
 * @param initialTasks Lista inicial usada para popular a tela e os testes.
 */
class InMemoryTaskDataSource(
    initialTasks: List<StudyTask> = listOf(
        StudyTask(
            id = 1,
            title = "Teste unitário: validar regra de negócio",
            completed = true
        ),
        StudyTask(
            id = 2,
            title = "Teste de integração: validar repositório e fonte de dados",
            completed = false
        ),
        StudyTask(
            id = 3,
            title = "Teste de interface: validar interação do usuário",
            completed = false
        )
    )
) : TaskDataSource {

    /**
     * Lista mutável interna. Ela fica encapsulada para impedir alterações diretas
     * feitas por outras classes do projeto.
     */
    private val tasks = initialTasks.toMutableList()

    /**
     * Próximo identificador disponível. O cálculo considera a maior chave já
     * existente para evitar IDs duplicados quando a lista inicial for alterada.
     */
    private var nextId = (tasks.maxOfOrNull { it.id } ?: 0) + 1

    /**
     * Retorna uma cópia da lista.
     *
     * A cópia evita que classes externas modifiquem a coleção original sem passar
     * pelos métodos controlados da fonte de dados.
     */
    override fun getTasks(): List<StudyTask> = tasks.toList()

    /**
     * Cria uma nova atividade em memória.
     *
     * @param title Título da atividade informado pelo repositório.
     * @return Atividade recém-criada com ID automático.
     */
    override fun addTask(title: String): StudyTask {
        val task = StudyTask(
            id = nextId,
            title = title,
            completed = false
        )

        nextId += 1
        tasks.add(task)
        return task
    }
}
