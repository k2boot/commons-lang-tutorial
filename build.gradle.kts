plugins {
    application
}

repositories {
    mavenCentral()
}

group = "com.k2boot"
version = "1.0"

dependencies {
    testImplementation(libs.junit.jupiter)

    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    implementation(libs.commons.lang3)
    implementation("org.pantsbuild:jarjar:1.7.2")
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

application {
    mainClass = "org.example.App"
}

tasks.named<Test>("test") {
    useJUnitPlatform()
}
