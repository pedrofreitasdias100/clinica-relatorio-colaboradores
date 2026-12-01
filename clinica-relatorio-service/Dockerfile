FROM eclipse-temurin:21-jdk AS build
WORKDIR /workspace
COPY gradlew settings.gradle build.gradle ./
COPY gradle ./gradle
COPY src ./src
RUN --mount=type=cache,id=clinica-gradle,target=/root/.gradle,sharing=locked sed -i 's/\r$//' gradlew && chmod +x gradlew && ./gradlew test bootJar --no-daemon --max-workers=2 -Dorg.gradle.jvmargs=-Xmx512m

FROM eclipse-temurin:21-jre
RUN apt-get update && apt-get install -y --no-install-recommends curl && rm -rf /var/lib/apt/lists/* \
    && groupadd --system clinica && useradd --system --gid clinica clinica
WORKDIR /app
COPY --from=build --chown=clinica:clinica /workspace/build/libs/app.jar /app/app.jar
RUN mkdir /app/data && chown clinica:clinica /app/data
USER clinica
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
