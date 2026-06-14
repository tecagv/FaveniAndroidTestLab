# FaveniAndroidTestLab

### Prof. Dr. Alexandre Garcez Vieira - UNIFaveni

Aplicativo Android didático em **Kotlin + Android Studio + Jetpack Compose** para demonstrar três tipos de teste em desenvolvimento mobile:

1. **Teste unitário**: valida regras pequenas e isoladas, como `LoginValidator` e `ProgressCalculator`.
2. **Teste de integração**: valida a cooperação entre camadas, como `MainViewModel`, `TaskRepository` e `InMemoryTaskDataSource`.
3. **Teste de Interface/UI**: valida elementos visuais e interações reais da tela usando `Compose UI Test`.

## Estrutura principal

```text
FaveniAndroidTestLab/
├── app/
│   ├── src/main/java/br/edu/faveni/testesandroid/
│   │   ├── MainActivity.kt
│   │   ├── data/
│   │   │   ├── InMemoryTaskDataSource.kt
│   │   │   ├── TaskDataSource.kt
│   │   │   └── TaskRepository.kt
│   │   ├── domain/
│   │   │   ├── ProgressCalculator.kt
│   │   │   └── StudyTask.kt
│   │   ├── presentation/
│   │   │   ├── MainUiState.kt
│   │   │   └── MainViewModel.kt
│   │   ├── ui/theme/Theme.kt
│   │   └── validation/
│   │       ├── LoginValidationResult.kt
│   │       └── LoginValidator.kt
│   ├── src/test/java/br/edu/faveni/testesandroid/
│   │   ├── LoginValidatorTest.kt
│   │   ├── ProgressCalculatorTest.kt
│   │   ├── TaskRepositoryIntegrationTest.kt
│   │   └── MainViewModelIntegrationTest.kt
│   └── src/androidTest/java/br/edu/faveni/testesandroid/
│       └── MainActivityUiTest.kt
└── gradle/libs.versions.toml
```

## Como abrir no Android Studio

1. Extraia o arquivo ZIP.
2. Abra o Android Studio.
3. Clique em **File > Open**.
4. Selecione a pasta `FaveniAndroidTestLab`.
5. Aguarde o **Gradle Sync**.
6. Execute o app no emulador ou dispositivo físico.

O projeto usa:

- Kotlin 2.0.21
- Android Gradle Plugin 8.7.3
- compileSdk 35
- Jetpack Compose com Material 3
- JUnit 4 para testes locais
- Compose UI Test para testes de interface

## Como executar os testes

### Pelo Android Studio

- Testes unitários e integração local: clique com o botão direito em `app/src/test` e selecione **Run Tests**.
- Testes de interface/UI: inicie um emulador, clique com o botão direito em `app/src/androidTest` e selecione **Run Tests**.

### Pelo terminal

Caso o Gradle esteja configurado no ambiente:

```bash
gradle testDebugUnitTest
```

Para testes de interface, com emulador aberto:

```bash
gradle connectedDebugAndroidTest
```

## Observação sobre Gradle Wrapper

Este ZIP contém a estrutura completa do projeto Android. O cache de dependências, o Android SDK e o Gradle Wrapper binário não são incluídos. O Android Studio normalmente sincroniza o projeto usando a distribuição Gradle configurada no IDE. Se sua política institucional exigir wrapper, gere-o dentro da pasta do projeto com:

```bash
gradle wrapper
```

## Validação realizada durante a geração

A camada Kotlin pura, formada por `domain`, `data`, `validation` e `presentation`, foi compilada localmente com `kotlinc` e passou em uma verificação funcional simples. Os testes Android instrumentados dependem de Android Studio/SDK/emulador para execução.
