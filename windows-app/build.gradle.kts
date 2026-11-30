plugins {
    kotlin("jvm") version "1.8.22"
    application
}

repositories { mavenCentral() }

dependencies { implementation(project(":core-common")) }

application { mainClass.set("peakride.windows.MainKt") }

tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().configureEach { kotlinOptions { jvmTarget = "17" } }
tasks.withType<JavaCompile>().configureEach { sourceCompatibility = "17"; targetCompatibility = "17" }