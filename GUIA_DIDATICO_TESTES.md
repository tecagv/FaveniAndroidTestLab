# Guia didático dos testes do projeto

### Prof. Dr. Alexandre Garcez Vieira - UNIFaveni

## 1. Teste unitário

Arquivos principais:

- `LoginValidatorTest.kt`
- `ProgressCalculatorTest.kt`

Esses testes validam regras pequenas, rápidas e independentes da interface. Eles não precisam de emulador. São ideais para validar cálculo, validação, formatação e regras de negócio.

## 2. Teste de integração

Arquivos principais:

- `TaskRepositoryIntegrationTest.kt`
- `MainViewModelIntegrationTest.kt`

Esses testes verificam se várias classes colaboram corretamente. O exemplo valida o fluxo entre apresentação, repositório e fonte de dados em memória.

## 3. Teste de interface/UI

Arquivo principal:

- `MainActivityUiTest.kt`

Esse teste abre a tela real do aplicativo e simula ações do usuário. Ele valida se a logomarca aparece, se campos aceitam texto, se botões respondem e se mensagens são exibidas.

## Sugestão de uso em aula

1. Apresente a tela do aplicativo.
2. Mostre a regra `LoginValidator`.
3. Execute `LoginValidatorTest`.
4. Mostre `TaskRepository` e `InMemoryTaskDataSource`.
5. Execute `TaskRepositoryIntegrationTest`.
6. Abra o emulador.
7. Execute `MainActivityUiTest`.
8. Altere propositalmente uma regra e mostre um teste falhando.
9. Corrija a regra e execute os testes novamente.

## Mensagem central para os alunos

Testar não é apenas encontrar erro. Testar é documentar o comportamento esperado do software e criar segurança para evoluir o código sem quebrar funcionalidades já existentes.
