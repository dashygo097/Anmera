plugins {
    alias(libs.plugins.android.library)
}

val javaVersion: Int = providers.gradleProperty("anmera.javaVersion").get().toInt()

android {
    namespace = "io.github.dashygo097.anmera"
    compileSdk = providers.gradleProperty("anmera.compileSdk").get().toInt()

    defaultConfig {
        minSdk = providers.gradleProperty("anmera.minSdk").get().toInt()
    }

    compileOptions {
        val compatibility: JavaVersion = JavaVersion.toVersion(javaVersion)
        sourceCompatibility = compatibility
        targetCompatibility = compatibility
    }
}

kotlin {
    jvmToolchain(javaVersion)
}

tasks.withType<Test>().configureEach {
    useJUnitPlatform()

    testLogging {
        events("passed", "skipped", "failed")
    }
}

dependencies {
    testImplementation(libs.junit.jupiter)
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}
