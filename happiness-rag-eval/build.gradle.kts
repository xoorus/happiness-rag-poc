plugins {
	kotlin("jvm") version "2.4.21"
	application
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

application {
	mainClass = "com.demo.rag.happiness.eval.MainKt"
}

tasks.named<JavaExec>("run") {
	// Relative paths (data/…) resolve from the project folder, whatever directory Gradle is launched from
	workingDir = projectDir
}
