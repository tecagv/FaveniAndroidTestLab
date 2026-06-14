// Arquivo de configuração principal do Gradle.
// Ele informa ao Android Studio quais módulos fazem parte do projeto.
pluginManagement {
    repositories {
        // Repositório oficial usado pelo Android Gradle Plugin.
        google()
        // Repositório central para bibliotecas Java/Kotlin.
        mavenCentral()
        // Repositório dos plugins do Gradle.
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    // Evita que cada módulo declare repositórios próprios de forma desorganizada.
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "FaveniAndroidTestLab"
include(":app")
