import org.openapitools.generator.gradle.plugin.tasks.GenerateTask

plugins {
    id("org.springframework.boot")
    id("io.spring.dependency-management")
    id("org.openapi.generator") version "7.10.0"
}

version = "1.0.0"
description = "Provides HTTP queries for persisted requests"

dependencies {
    add("implementation", "org.springdoc:springdoc-openapi-starter-webmvc-ui:3.2.1")
}

val openApiGeneratedDir = layout.buildDirectory.dir("generated/openapi").get().asFile.path
tasks.named<GenerateTask>("openApiGenerate") {
    generatorName.set("spring")
    inputSpec.set(layout.projectDirectory.file("src/main/resources/static/openapi.yaml").asFile.absolutePath)
    outputDir.set(openApiGeneratedDir)
    apiPackage.set("com.gabriaum.btgpactual.adapter.in.web.generated.api")
    modelPackage.set("com.gabriaum.btgpactual.adapter.in.web.generated.model")
    configOptions.set(
        mapOf(
            "interfaceOnly" to "true",
            "skipDefaultInterface" to "true",
            "useSpringBoot3" to "true",
            "useTags" to "true",
            "documentationProvider" to "none",
            "openApiNullable" to "false",
            "dateLibrary" to "java8"
        )
    )
}

sourceSets {
    main {
        java {
            srcDir("$openApiGeneratedDir/src/main/java")
        }
    }
}

tasks {
    compileJava {
        dependsOn("openApiGenerate")
    }

    bootJar {
        archiveFileName.set("order-api.jar")
    }
}

val exportDockerJar by tasks.registering(Copy::class) {
    dependsOn(tasks.bootJar)
    from(tasks.bootJar.flatMap { it.archiveFile })
    into(projectDir)
}

tasks.build {
    finalizedBy(exportDockerJar)
}