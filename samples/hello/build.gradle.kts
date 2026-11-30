plugins {
    alias(libs.plugins.android.application)
}

val javaVersion: Int = providers.gradleProperty("anmera.javaVersion").get().toInt()

android {
    namespace = "io.github.dashygo097.anmera.samples.hello"
    compileSdk = providers.gradleProperty("anmera.compileSdk").get().toInt()

    defaultConfig {
        applicationId = "io.github.dashygo097.anmera.samples.hello"
        minSdk = providers.gradleProperty("anmera.minSdk").get().toInt()
        targetSdk = providers.gradleProperty("anmera.targetSdk").get().toInt()
        versionCode = providers.gradleProperty("anmera.appVersionCode").get().toInt()
        versionName = providers.gradleProperty("anmera.appVersionName").get()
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
}

dependencies {
    implementation(project(":anmera"))

    testImplementation(libs.junit.jupiter)
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}
