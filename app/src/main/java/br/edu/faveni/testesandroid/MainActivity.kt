package br.edu.faveni.testesandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.edu.faveni.testesandroid.domain.StudyTask
import br.edu.faveni.testesandroid.presentation.MainUiState
import br.edu.faveni.testesandroid.presentation.MainViewModel
import br.edu.faveni.testesandroid.ui.theme.FaveniTestLabTheme

/**
 * Activity principal do aplicativo.
 *
 * Em Android, uma Activity representa uma tela ou ponto de entrada visual. Aqui
 * usamos Jetpack Compose, portanto a interface é criada por funções @Composable,
 * e não por XML tradicional.
 */
class MainActivity : ComponentActivity() {

    /**
     * Método chamado pelo Android quando a Activity é criada.
     *
     * setContent substitui setContentView e permite declarar a tela diretamente
     * em Kotlin com Compose.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            FaveniTestLabTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    FaveniTestLabApp()
                }
            }
        }
    }
}

/**
 * Tela principal do laboratório de testes.
 *
 * A função recebe um MainViewModel com valor padrão. Esse desenho permite usar a
 * mesma tela em produção, preview e testes, trocando a dependência se necessário.
 */
@Composable
fun FaveniTestLabApp(
    controller: MainViewModel = remember { MainViewModel() }
) {
    /**
     * Estado observado pela interface.
     *
     * O MainViewModel deste projeto é propositalmente independente do Android.
     * Por isso, após cada ação, copiamos o estado atualizado para uma variável
     * mutableStateOf, fazendo o Compose redesenhar a tela.
     */
    var uiState by remember { mutableStateOf(controller.uiState) }

    /**
     * Função local usada para sincronizar a interface com o estado do controller.
     */
    fun refreshState() {
        uiState = controller.uiState
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        HeaderSection()
        LoginValidationCard(
            uiState = uiState,
            onNameChange = { value ->
                controller.onNameChanged(value)
                refreshState()
            },
            onPasswordChange = { value ->
                controller.onPasswordChanged(value)
                refreshState()
            },
            onValidateClick = {
                controller.validateCredentials()
                refreshState()
            }
        )
        TestProgressCard(
            uiState = uiState,
            onExecuteNextTest = {
                controller.executeNextTest()
                refreshState()
            }
        )
        RepositoryCard(
            uiState = uiState,
            onAddTaskClick = {
                controller.addDemonstrationTask()
                refreshState()
            }
        )
    }
}

/**
 * Cabeçalho da tela com a logomarca enviada pelo usuário.
 *
 * A descrição de conteúdo é importante para acessibilidade e também é usada no
 * teste de interface para verificar se a marca aparece corretamente na tela.
 */
@Composable
private fun HeaderSection() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.logo_faveni),
                contentDescription = "Logomarca Faveni",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(86.dp)
                    .testTag("faveniLogo"),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Laboratório de Testes em Android com Kotlin",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Exemplo didático: teste unitário, integração e interface/UI",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

/**
 * Card responsável por demonstrar uma regra adequada para teste unitário.
 *
 * O usuário digita nome e senha. Ao clicar em validar, a tela chama LoginValidator
 * por meio do MainViewModel. Essa separação permite testar a regra sem abrir tela.
 */
@Composable
private fun LoginValidationCard(
    uiState: MainUiState,
    onNameChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onValidateClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            SectionTitle(
                title = "1. Teste unitário: validação de credenciais",
                subtitle = "A regra de login é isolada e testada sem depender da tela."
            )

            OutlinedTextField(
                value = uiState.userName,
                onValueChange = onNameChange,
                label = { Text("Nome do aluno") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("nameInput")
            )

            OutlinedTextField(
                value = uiState.password,
                onValueChange = onPasswordChange,
                label = { Text("Senha didática") },
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("passwordInput")
            )

            Button(
                onClick = onValidateClick,
                modifier = Modifier.testTag("validateButton")
            ) {
                Text("Validar credenciais")
            }

            Text(
                text = uiState.loginMessage,
                modifier = Modifier.testTag("loginMessage"),
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

/**
 * Card que demonstra cálculo de progresso.
 *
 * O cálculo percentual é feito por ProgressCalculator, classe pura testada em JVM.
 * A interface apenas dispara a ação e exibe o resultado.
 */
@Composable
private fun TestProgressCard(
    uiState: MainUiState,
    onExecuteNextTest: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            SectionTitle(
                title = "2. Teste de regra: progresso dos testes",
                subtitle = "A cada clique, o app simula a execução de uma categoria de teste."
            )

            Text(
                text = "Executados: ${uiState.executedTests} de ${uiState.totalTests}",
                style = MaterialTheme.typography.bodyMedium
            )

            LinearProgressIndicator(
                progress = { uiState.progressPercentage / 100f },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .testTag("progressIndicator")
            )

            Row(verticalAlignment = Alignment.CenterVertically) {
                Button(
                    onClick = onExecuteNextTest,
                    modifier = Modifier.testTag("runNextTestButton")
                ) {
                    Text("Executar próximo teste")
                }

                Spacer(modifier = Modifier.width(12.dp))

                Text(
                    text = "Progresso dos testes: ${uiState.progressPercentage}%",
                    modifier = Modifier.testTag("progressText"),
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

/**
 * Card que demonstra integração entre apresentação, repositório e fonte de dados.
 *
 * O teste de integração incluído no projeto valida se as camadas colaboram de forma
 * correta para listar e adicionar atividades.
 */
@Composable
private fun RepositoryCard(
    uiState: MainUiState,
    onAddTaskClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            SectionTitle(
                title = "3. Teste de integração: repositório em memória",
                subtitle = "A tela aciona o controller, que usa Repository + DataSource."
            )

            uiState.tasks.forEach { task ->
                TaskItem(task = task)
            }

            Button(
                onClick = onAddTaskClick,
                modifier = Modifier.testTag("addTaskButton")
            ) {
                Text("Adicionar atividade")
            }

            Text(
                text = uiState.lastRepositoryMessage,
                modifier = Modifier.testTag("repositoryMessage"),
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

/**
 * Componente reutilizável para títulos de seções.
 */
@Composable
private fun SectionTitle(title: String, subtitle: String) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodySmall
        )
    }
}

/**
 * Exibe uma atividade individual.
 *
 * O prefixo muda conforme o status, permitindo ao aluno perceber que a interface
 * é apenas uma representação visual de dados vindos do estado.
 */
@Composable
private fun TaskItem(task: StudyTask) {
    val status = if (task.completed) "✓" else "•"
    Text(
        text = "$status ${task.title}",
        style = MaterialTheme.typography.bodyMedium
    )
}

/**
 * Preview usado pelo Android Studio para visualizar a tela sem instalar o app.
 */
@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun FaveniTestLabPreview() {
    FaveniTestLabTheme {
        FaveniTestLabApp()
    }
}
