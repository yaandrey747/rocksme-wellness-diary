plugins {
    kotlin("multiplatform") version "2.3.20"
    id("org.jetbrains.kotlin.plugin.compose") version "2.3.20"
    id("org.jetbrains.compose") version "1.11.1"
}
kotlin {
    jvm("desktop")
    sourceSets {
        commonMain.dependencies { implementation("org.jetbrains.compose.runtime:runtime:1.11.1"); implementation("org.jetbrains.compose.foundation:foundation:1.11.1"); implementation("org.jetbrains.compose.material3:material3:1.11.0-alpha07") }
        commonTest.dependencies { implementation(kotlin("test")) }
        val desktopMain by getting { dependencies { implementation(compose.desktop.currentOs) } }
    }
}
compose.desktop { application { mainClass = "portfolio.MainKt" } }
