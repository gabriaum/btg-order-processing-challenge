plugins {
    id("org.springframework.boot")
    id("io.spring.dependency-management")
}

version = "1.0.0"
description = "Consume messages from the queue, validate, calculate values, and persist orders."

dependencies {
    implementation("org.springframework.amqp:spring-rabbit")
    implementation("org.springframework.boot:spring-boot-starter-amqp")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    implementation("com.fasterxml.jackson.core:jackson-databind")
}

tasks {
    bootJar {
        archiveFileName.set("order-consumer.jar")
    }
}

val exportDockerJar = tasks.register<Copy>("exportDockerJar") {
    dependsOn(tasks.bootJar)
    from(tasks.bootJar.flatMap { it.archiveFile })
    into(projectDir)
}

tasks.named("build") {
    finalizedBy(exportDockerJar)
}