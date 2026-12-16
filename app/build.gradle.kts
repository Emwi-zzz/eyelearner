import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl

val apiBaseUrl = providers.gradleProperty("apiBaseUrl")
    .orElse("http://localhost:8080")
val generatedConfigDir = layout.buildDirectory.dir("generated/webConfig")
val generateWebConfig by tasks.registering {
    val url = apiBaseUrl
    val outputDir = generatedConfigDir
    outputs.dir(outputDir)
    inputs.property("apiBaseUrl", url)

    doLast {
        val file = outputDir.get().file("amu/wmi/eyelearner/app/WebConfig.kt").asFile
        file.parentFile.mkdirs()
        file.writeText(
            """
            package amu.wmi.eyelearner.app

            internal const val API_BASE_URL: String = ${url.get().let { "\"${it.replace("\\", "\\\\").replace("\"", "\\\"")}\"" }}

            """.trimIndent()
        )
    }
}

plugins {
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.serialization)
    alias(libs.plugins.koin.compiler)
    alias(libs.plugins.composeHotReload)
}

kotlin {
    @OptIn(ExperimentalWasmDsl::class)

    wasmJs {
        browser{
            commonWebpackConfig {
                outputFileName = "app.js"
                devServer = (devServer ?: org.jetbrains.kotlin.gradle.targets.js.webpack.KotlinWebpackConfig.DevServer()).apply {
                    port = 8081
                }
            }
        }
        binaries.executable()
    }

    sourceSets {
        commonMain.dependencies {
            implementation(project(":core"))
            implementation(libs.compose.runtime)
            implementation(libs.compose.foundation)
            implementation(libs.compose.material3)
            implementation(libs.compose.ui)
            implementation(libs.compose.components.resources)
            implementation(libs.compose.uiToolingPreview)
            implementation(libs.androidx.lifecycle.viewmodelCompose)
            implementation(libs.androidx.lifecycle.runtimeCompose)
            implementation(libs.navigation.compose)

            implementation(libs.kotlinx.coroutines.core)
            implementation(libs.serialization.json)

            implementation(libs.ktor.client.core)
            implementation(libs.ktor.client.contentNegotiation)
            implementation(libs.ktor.client.auth)
            implementation(libs.ktor.serialization.json)

            implementation(libs.koin.core)
            implementation(libs.koin.compose)
            implementation(libs.koin.compose.viewmodel)
            implementation(libs.koin.compose.viewmodel.navigation)

            implementation(libs.coil.compose)
            implementation(libs.coil.network.ktor3)
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
            implementation(libs.kotlinx.coroutines.core)
            implementation(libs.kotlinx.coroutines.test)
            implementation(libs.ktor.client.core)
            implementation(libs.ktor.client.contentNegotiation)
            implementation(libs.ktor.serialization.json)
            implementation(libs.ktor.client.mock)
            implementation(libs.koin.test)
        }
        wasmJsMain.dependencies {
            implementation(libs.ktor.client.js)
        }
        getByName("wasmJsMain").kotlin.srcDir(generateWebConfig)
    }
}

tasks.matching { it.name.startsWith("compile") && it.name.contains("WasmJs") }.configureEach {
    dependsOn(generateWebConfig)
}