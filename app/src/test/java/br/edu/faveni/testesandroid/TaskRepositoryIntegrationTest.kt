package br.edu.faveni.testesandroid

import br.edu.faveni.testesandroid.data.InMemoryTaskDataSource
import br.edu.faveni.testesandroid.data.TaskRepository
import br.edu.faveni.testesandroid.domain.StudyTask
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertThrows
import org.junit.Test

/**
 * Teste de integração entre TaskRepository e InMemoryTaskDataSource.
 *
 * Diferente do teste unitário, este teste valida a cooperação entre duas camadas:
 * o repositório aplica regra de validação e a fonte de dados armazena a atividade.
 */
class TaskRepositoryIntegrationTest {

    @Test
    fun `deve adicionar atividade usando repositorio e fonte de dados`() {
        val dataSource = InMemoryTaskDataSource(initialTasks = emptyList())
        val repository = TaskRepository(dataSource)

        val createdTask = repository.addTask("Preparar teste de integração")
        val allTasks = repository.listTasks()

        assertEquals(1, createdTask.id)
        assertEquals("Preparar teste de integração", createdTask.title)
        assertFalse(createdTask.completed)
        assertEquals(listOf(createdTask), allTasks)
    }

    @Test
    fun `deve preservar atividades iniciais e gerar proximo id corretamente`() {
        val dataSource = InMemoryTaskDataSource(
            initialTasks = listOf(
                StudyTask(id = 10, title = "Atividade existente", completed = true)
            )
        )
        val repository = TaskRepository(dataSource)

        val createdTask = repository.addTask("Nova atividade")

        assertEquals(11, createdTask.id)
        assertEquals(2, repository.listTasks().size)
    }

    @Test
    fun `deve impedir atividade com titulo vazio`() {
        val repository = TaskRepository(InMemoryTaskDataSource(initialTasks = emptyList()))

        assertThrows(IllegalArgumentException::class.java) {
            repository.addTask("   ")
        }
    }
}
