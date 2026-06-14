plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    // Namespace é o identificador interno usado pelo Android para gerar a classe R.
    namespace = "br.edu.faveni.testesandroid"
    compileSdk = 35

    defaultConfig {
        applicationId = "br.edu.faveni.testesandroid"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        // Runner usado nos testes instrumentados, incluindo testes de interface/UI.
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            // Para fins didáticos, a minificação fica desativada.
            // Em um app real publicado em loja, seria recomendável avaliar R8/ProGuard.
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        // Java 17 é o padrão recomendado para projetos Android recentes.
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        // Mantém o bytecode Kotlin compatível com Java 17.
        jvmTarget = "17"
    }

    buildFeatures {
        // Habilita Jetpack Compose para construir interfaces declarativas em Kotlin.
        compose = true
    }
}

dependencies {
    // Dependências principais do aplicativo.
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)

    // Dependências para testes unitários locais, executados na JVM do computador.
    testImplementation(libs.junit)

    // Dependências para testes instrumentados e de interface, executados em emulador/dispositivo.
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)

    // Ferramentas de depuração do Compose.
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
}
