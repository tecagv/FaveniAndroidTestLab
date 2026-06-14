package br.edu.faveni.testesandroid.presentation

import br.edu.faveni.testesandroid.data.InMemoryTaskDataSource
import br.edu.faveni.testesandroid.data.TaskRepository
import br.edu.faveni.testesandroid.domain.ProgressCalculator
import br.edu.faveni.testesandroid.validation.LoginValidator

/**
 * Classe de apresentação responsável por coordenar a lógica da tela.
 *
 * Para fins didáticos, esta classe foi escrita sem herdar de Android ViewModel.
 * Isso deixa o código 100% testável em testes unitários locais de JVM, sem precisar
 * iniciar Android, emulador ou Activity. Em um projeto profissional maior, seria
 * comum adaptar esta classe para androidx.lifecycle.ViewModel e usar StateFlow.
 */
class MainViewModel(
    private val taskRepository: TaskRepository = TaskRepository(InMemoryTaskDataSource())
) {

    /**
     * Estado atual da tela.
     *
     * O modificador private set impede que outras classes alterem o estado sem
     * passar pelos métodos públicos. Isso preserva as regras de negócio.
     */
    var uiState: MainUiState = MainUiState(
        tasks = taskRepository.listTasks()
    )
        private set

    /**
     * Atualiza o nome digitado pelo usuário.
     */
    fun onNameChanged(value: String) {
        uiState = uiState.copy(userName = value)
    }

    /**
     * Atualiza a senha digitada pelo usuário.
     */
    fun onPasswordChanged(value: String) {
        uiState = uiState.copy(password = value)
    }

    /**
     * Executa a validação de credenciais usando a regra isolada em LoginValidator.
     *
     * Este método demonstra como a tela se conecta a uma regra de negócio testável.
     */
    fun validateCredentials() {
        val result = LoginValidator.validate(
            name = uiState.userName,
            password = uiState.password
        )

        uiState = uiState.copy(loginMessage = result.message)
    }

    /**
     * Simula a execução de mais uma categoria de teste.
     *
     * A regra usa ProgressCalculator, que possui teste unitário próprio. Aqui a
     * classe de apresentação apenas organiza o fluxo de dados para a interface.
     */
    fun executeNextTest() {
        val nextExecuted = (uiState.executedTests + 1).coerceAtMost(uiState.totalTests)
        val newPercentage = ProgressCalculator.calculatePercentage(
            executed = nextExecuted,
            total = uiState.totalTests
        )

        uiState = uiState.copy(
            executedTests = nextExecuted,
            progressPercentage = newPercentage
        )
    }

    /**
     * Adiciona uma atividade de demonstração ao repositório.
     *
     * Este método é útil para explicar testes de integração: a ação passa pela
     * camada de apresentação, repositório e fonte de dados em memória.
     */
    fun addDemonstrationTask() {
        val nextNumber = uiState.tasks.size + 1
        val task = taskRepository.addTask(
            title = "Atividade $nextNumber: Teste didático executado"
        )

        uiState = uiState.copy(
            tasks = taskRepository.listTasks(),
            lastRepositoryMessage = "Atividade adicionada: ${task.title}"
        )
    }
}
