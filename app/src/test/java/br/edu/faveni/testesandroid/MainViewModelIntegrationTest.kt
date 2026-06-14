package br.edu.faveni.testesandroid

import br.edu.faveni.testesandroid.data.InMemoryTaskDataSource
import br.edu.faveni.testesandroid.data.TaskRepository
import br.edu.faveni.testesandroid.presentation.MainViewModel
import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Teste de integração da camada de apresentação.
 *
 * Este teste valida o fluxo entre MainViewModel, LoginValidator, ProgressCalculator,
 * TaskRepository e InMemoryTaskDataSource. Ele continua sendo executado na JVM local,
 * porque as classes foram desenhadas sem dependência direta de Android.
 */
class MainViewModelIntegrationTest {

    @Test
    fun `deve validar credenciais e atualizar mensagem da tela`() {
        val viewModel = MainViewModel()

        viewModel.onNameChanged("Aluno Faveni")
        viewModel.onPasswordChanged("123456")
        viewModel.validateCredentials()

        assertEquals(
            "Credenciais válidas para o laboratório de testes.",
            viewModel.uiState.loginMessage
        )
    }

    @Test
    fun `deve executar tres categorias de teste e chegar a cem por cento`() {
        val viewModel = MainViewModel()

        viewModel.executeNextTest()
        viewModel.executeNextTest()
        viewModel.executeNextTest()

        assertEquals(3, viewModel.uiState.executedTests)
        assertEquals(100, viewModel.uiState.progressPercentage)
    }

    @Test
    fun `deve adicionar atividade pelo fluxo controller repositorio datasource`() {
        val repository = TaskRepository(InMemoryTaskDataSource(initialTasks = emptyList()))
        val viewModel = MainViewModel(taskRepository = repository)

        viewModel.addDemonstrationTask()

        assertEquals(1, viewModel.uiState.tasks.size)
        assertEquals(
            "Atividade 1: Teste didático executado",
            viewModel.uiState.tasks.first().title
        )
    }
}
