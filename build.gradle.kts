plugins {
    java
    application
    id("org.springframework.boot") version "3.1.3"
    id("io.spring.dependency-management") version "1.1.3"
}
dependencies {
    testImplementation(platform("org.junit:junit-bom:5.11.3"))
    testImplementation(platform("io.cucumber:cucumber-bom:7.20.1"))

    testImplementation("io.cucumber:cucumber-java")
    testImplementation("io.cucumber:cucumber-junit-platform-engine")
    testImplementation("org.junit.platform:junit-platform-suite")
    testImplementation("org.junit.jupiter:junit-jupiter")
    testImplementation("io.cucumber:cucumber-spring:7.20.1")

    implementation("org.springframework:spring-context:6.1.14")
    implementation("org.springframework:spring-beans:6.1.14")
    implementation("org.springframework:spring-core:6.1.14")

    implementation("org.springframework.boot:spring-boot-starter:3.1.3")
    implementation("org.springframework.boot:spring-boot-starter-test:3.1.3")
    implementation("org.springframework.boot:spring-boot-starter-web:3.1.3")

}

repositories {
    mavenLocal()
    mavenCentral()
}

tasks.withType<Test> {
    useJUnitPlatform()
    // Work around. Gradle does not include enough information to disambiguate
    // between different examples and scenarios.
    systemProperty("cucumber.junit-platform.naming-strategy", "long")
}
