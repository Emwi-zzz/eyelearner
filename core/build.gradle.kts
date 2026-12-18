import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
//    alias(libs.plugins.androidMultiplatformLibrary)
    alias(libs.plugins.serialization)
}

kotlin {
    iosArm64()
    iosSimulatorArm64()

    jvm()
//
    js {
        browser()
    }

    @OptIn(ExperimentalWasmDsl::class)
    wasmJs {
        browser()
    }


    sourceSets {
        commonMain.dependencies {
            implementation(libs.serialization.json)

            implementation("org.jetbrains.compose.components:components-resources:1.12.1")
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }
}