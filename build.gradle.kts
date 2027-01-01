plugins {
	java
	id("org.springframework.boot") version "4.2.1"
	id("io.spring.dependency-management") version "1.1.7"
}

group = "com.example"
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
	//H2
	implementation("org.springframework.boot:spring-boot-h2console")
	//Spring Data JPA
	implementation("org.springframework.boot:spring-boot-starter-data-jpa")
	//Validation
	implementation("org.springframework.boot:spring-boot-starter-validation")
	//security
	implementation("org.springframework.boot:spring-boot-starter-security")
	//Argon2
	implementation("org.bouncycastle:bcprov-jdk18on:1.82")


	implementation("org.springframework.boot:spring-boot-starter-webmvc")
	compileOnly("org.projectlombok:lombok")
	annotationProcessor("org.projectlombok:lombok")
	testImplementation("org.springframework.boot:spring-boot-starter-webmvc-test")
	testCompileOnly("org.projectlombok:lombok")
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")
	testAnnotationProcessor("org.projectlombok:lombok")
}

tasks.withType<Test> {
	useJUnitPlatform()
}
