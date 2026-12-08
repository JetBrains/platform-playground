import org.jetbrains.intellij.platform.gradle.extensions.intellijPlatform

rootProject.name = "persistence_serializable_component"

pluginManagement {
    plugins {
        id("org.jetbrains.kotlin.jvm") version "2.5.0"
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
    id("org.jetbrains.intellij.platform.settings") version "2.20.1"
}

dependencyResolutionManagement {
    repositories {
        mavenCentral()
        intellijPlatform {
            defaultRepositories()
        }
    }
}
