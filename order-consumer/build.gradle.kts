plugins {
    id("org.springframework.boot")
    id("io.spring.dependency-management")
}

version = "1.0.0"
description = "Consume messages from the queue, validate, calculate values, and persist orders."

dependencies {
    implementation("org.springframework.amqp:spring-rabbit")
    implementation("org.springframework.boot:spring-boot-starter-amqp")
}