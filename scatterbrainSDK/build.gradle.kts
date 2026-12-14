import org.gradle.internal.extensions.core.extra
import org.gradle.kotlin.dsl.extra
import org.gradle.kotlin.dsl.invoke
import org.gradle.kotlin.dsl.provideDelegate
import org.gradle.kotlin.dsl.version
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    id("com.android.library")
    id("org.jetbrains.dokka") version "2.2.0"
    id("maven-publish")
    id("com.google.devtools.ksp")
    id("signing")
    id("kotlin-parcelize")
    id("org.jetbrains.kotlin.plugin.compose") version "2.4.0"
    id("org.jetbrains.kotlin.plugin.serialization")
}

apply(from = "../scripts/version.gradle.kts")

val projectVersionName: String by extra
val PUBLISH_GROUP_ID: String by extra("net.ballmerlabs.scatterbrainsdk")
val PUBLISH_VERSION: String by extra(projectVersionName)
val PUBLISH_ARTIFACT_ID: String by extra("sdk")

composeCompiler {
    reportsDestination = layout.buildDirectory.dir("compose_compiler")
    metricsDestination = layout.buildDirectory.dir("compose_compiler")
}


android {
    defaultConfig {
        minSdkVersion(26)
        compileSdk = 37
//        versionName = version

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        //consumerProguardFiles "consumer-rules.pro"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }

    buildFeatures {
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.15"
    }

    namespace = "net.ballmerlabs.scatterbrainsdk"
    compileSdk = 37
    buildFeatures {
        aidl = true
    }

//    packagingOptions {
//        exclude = "lib/x86/libsqlite3x.so"
//        exclude "lib/armeabi-v7a/libsqlite3x.so"
//    }
}

apply(from = "../gradle/jacoco.gradle")

dependencies {

    implementation(libs.appcompat)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
    implementation(libs.core.ktx)
    implementation(libs.dagger)
    ksp(libs.dagger.compiler)
    implementation(libs.lifecycle.livedata.ktx)
    implementation(libs.kotlin.stdlib.jdk7)
    implementation(libs.kotlin.stdlib)
    implementation(libs.jetbrains.kotlinx.coroutines.core)
    implementation(libs.kotlinx.collections.immutable)
    implementation(libs.androidx.runtime)
}

repositories {
    mavenCentral()
    google()
    maven { url = uri("https://jitpack.io") }
    gradlePluginPortal()
}

if (rootProject.hasProperty("publishable")) {
    apply(from = "../scripts/publish-module.gradle")
}

