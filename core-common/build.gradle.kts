plugins {
    kotlin("multiplatform") version "1.9.23"
}

repositories {
    google()
    mavenCentral()
}

kotlin {
    jvm()
    android()
    sourceSets {
        val commonMain by getting {
            dependencies {
                // shared dependencies
            }
        }
        val androidMain by getting {
            dependencies {
                // Android-specific dependencies
            }
        }
        val desktopMain by getting {
            dependencies {
                // Desktop-specific dependencies
            }
        }
    }
}