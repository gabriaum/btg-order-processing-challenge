FROM eclipse-temurin:21-jdk AS build
ARG MODULE
WORKDIR /workspace

COPY gradlew settings.gradle.kts build.gradle.kts ./
COPY gradle gradle
COPY order-api/build.gradle.kts order-api/
COPY order-consumer/build.gradle.kts order-consumer/

RUN sed -i 's/\r$//' gradlew && chmod +x gradlew \
    && ./gradlew --no-daemon :${MODULE}:dependencies > /dev/null

COPY order-api/src order-api/src
COPY order-consumer/src order-consumer/src
RUN ./gradlew --no-daemon :${MODULE}:bootJar -x test \
    && cp "$(ls ${MODULE}/build/libs/*.jar | grep -v plain)" /workspace/app.jar

FROM eclipse-temurin:21-jre
WORKDIR /app

RUN useradd --system --no-create-home spring
USER spring

COPY --from=build /workspace/app.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]