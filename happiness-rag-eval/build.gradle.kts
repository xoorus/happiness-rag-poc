plugins {
    kotlin("jvm") version "2.4.21"
    application
    id("org.jlleitschuh.gradle.ktlint") version "15.0.1"
}

group = "com.demo.rag"
version = "0.0.1-SNAPSHOT"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("tools.jackson.module:jackson-module-kotlin:3.1.8")
    implementation("tools.jackson.dataformat:jackson-dataformat-yaml:3.1.8")
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
    testLogging {
        events("passed", "skipped", "failed")
        exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL
    }
}

application {
    mainClass = "com.demo.rag.happiness.eval.MainKt"
}

tasks.named<JavaExec>("run") {
    // Relative paths (data/…) resolve from the project folder, whatever directory Gradle is launched from
    workingDir = projectDir
}
