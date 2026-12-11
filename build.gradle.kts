import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.`maven-publish`
import org.gradle.kotlin.dsl.signing
import org.gradle.kotlin.dsl.version

buildscript {
    val kotlin_version = "2.1.20"
    repositories {
        mavenCentral()
        google()
        maven { url = uri("https://jitpack.io") }
        gradlePluginPortal()
    }
    dependencies {
        classpath(libs.gradle)
        classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:$kotlin_version")
        classpath(libs.publish.plugin)
        classpath(libs.org.jacoco.core)
        // NOTE: Do not place your application dependencies here; they belong
        // in the individual module build.gradle files

    }
}

plugins {
    id("com.google.devtools.ksp") version "2.3.9" apply false
    id("org.jetbrains.kotlin.plugin.compose") version "2.4.0" apply false // this version matches your Kotlin version
    `maven-publish`
    signing
    id("io.github.gradle-nexus.publish-plugin") version "2.0.0"
}

allprojects {
    apply(plugin = "jacoco")
}

nexusPublishing {
    repositories {
        create("ivyRepository") {
            publicationType.set(io.github.gradlenexus.publishplugin.NexusRepository.PublicationType.IVY)
        }
    }
}
