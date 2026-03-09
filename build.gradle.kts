plugins {
	java
	id("org.springframework.boot") version "4.0.3"
	id("io.spring.dependency-management") version "1.1.7"
}

group = "gml.xzidek"
version = "0.0.1-SNAPSHOT"
description = "Database Application (school)"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(22)
	}
}

repositories {
	mavenCentral()
}

dependencies {
	implementation("org.springframework.boot:spring-boot-starter")
	testImplementation("org.springframework.boot:spring-boot-starter-test")
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")
        implementation("org.springframework:spring-web:7.0.5")
    implementation("org.springframework.boot:spring-boot-starter-web:4.0.3")
runtimeOnly("org.hsqldb:hsqldb:2.7.4")
}

tasks.withType<Test> {
	useJUnitPlatform()
}
