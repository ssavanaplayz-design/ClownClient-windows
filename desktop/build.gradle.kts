plugins {
    kotlin("jvm")
    id("org.jetbrains.kotlin.plugin.compose")
    id("org.jetbrains.compose")
}
kotlin { jvmToolchain(17) }
dependencies {
    implementation(project(":core"))
    implementation(compose.desktop.currentOs)
    implementation(compose.material3)
    implementation(compose.materialIconsExtended)
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-swing:1.8.1")
}
compose.desktop {
    application {
        mainClass = "pro.clownclient.desktop.MainKt"
        nativeDistributions {
            targetFormats(org.jetbrains.compose.desktop.application.dsl.TargetFormat.Exe, org.jetbrains.compose.desktop.application.dsl.TargetFormat.Msi)
            packageName = "ClownClient"
            packageVersion = "1.0.0"
            description = "ClownClient Minecraft Java Launcher"
            vendor = "ClownClient"
            windows {
                menuGroup = "ClownClient"
                shortcut = true
                perUserInstall = true
            }
        }
    }
}
