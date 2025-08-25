plugins {
	kotlin("jvm") version "1.9.25"
	kotlin("plugin.spring") version "1.9.25"
	id("org.springframework.boot") version "3.5.4"
	id("io.spring.dependency-management") version "1.1.7"

	id("org.openjfx.javafxplugin") version "0.0.13"
	id("com.github.johnrengelman.shadow") version "7.1.2"
	application
}

group = "pe.edu.upeu"
version = "0.0.1-SNAPSHOT"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(17)
	}
}

configurations {
	compileOnly {
		extendsFrom(configurations.annotationProcessor.get())
	}
}

repositories {
	mavenCentral()
}

dependencies {
	implementation("org.springframework.boot:spring-boot-starter")
	implementation("org.jetbrains.kotlin:kotlin-reflect")
	compileOnly("org.projectlombok:lombok")
	annotationProcessor("org.projectlombok:lombok")
	testImplementation("org.springframework.boot:spring-boot-starter-test")
	testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")

	//implementation ("org.springframework.boot:spring-boot-starter-data-jpa")
	//runtimeOnly("com.h2database:h2")

	implementation("org.openjfx:javafx-controls:20")
	implementation("org.openjfx:javafx-fxml:20")
}

javafx {
	version = "20"
	modules = listOf("javafx.controls", "javafx.fxml")
}

kotlin {
	compilerOptions {
		freeCompilerArgs.addAll("-Xjsr305=strict")
	}
}

tasks.withType<Test> {
	useJUnitPlatform()
}

tasks.withType<Jar> {
	manifest {
		attributes["Main-Class"] = "pe.edu.upeu.syspook.SysPooKApplicationKt"
	}
	archiveClassifier.set("all")
	duplicatesStrategy = DuplicatesStrategy.EXCLUDE
	from(configurations.runtimeClasspath.get().map { if (it.isDirectory) it else zipTree(it) })
}
application {
	mainClass.set("pe.edu.upeu.syspook.SysPooKApplicationKt") // Ajusta según tu paquete real
}
