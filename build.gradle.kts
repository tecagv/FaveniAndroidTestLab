// Build script do projeto raiz.
// Aqui ficam apenas os plugins disponíveis para os módulos.
// A aplicação real está configurada em app/build.gradle.kts.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
}
