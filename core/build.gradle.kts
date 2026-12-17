plugins {
    alias(androidx.plugins.library.multi.platform)
    kotlin("multiplatform")
    kotlin("plugin.serialization")
    id("tz.co.asoft.library")
}

description = "A kotlin multiplatform library to detect the current running platform"

kotlin {
    if (Targeting.ANDROID) android {
        namespace = "tz.co.asoft.habitat.core"
        minSdk = 25
        compileSdk { version = release(androidx.versions.compile.sdk.get().toInt()) }
    }
    if (Targeting.JVM) jvm { library() }
    if (Targeting.JS) js(IR) { library() }
    if (Targeting.WASM) wasmJs { library() }
    if (Targeting.WASM) wasmWasi { library() }
    if (Targeting.OSX) osxTargets() else listOf()
    if (Targeting.NDK) ndkTargets() else listOf()
    if (Targeting.LINUX) linuxTargets() else listOf()
    if (Targeting.MINGW) mingwTargets() else listOf()

    sourceSets {
        commonMain.dependencies {
            api(kotlinx.serialization.core)
        }

        commonTest.dependencies {
            implementation(kotlinx.serialization.json)
            implementation(libs.kommander.core)
        }

        if (Targeting.JS) jsMain.dependencies {
            implementation(npm("platform", npm.versions.platform.get()))
        }

        if (Targeting.WASM) wasmJsMain.dependencies {
            implementation(npm("platform", npm.versions.platform.get()))
        }

        if (Targeting.JVM) jvmTest.dependencies {
            implementation(kotlin("test-junit5"))
        }

        if (Targeting.ANDROID) androidUnitTest.dependencies {
            implementation(kotlin("test-junit5"))
        }
    }
}