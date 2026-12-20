# syntax=docker/dockerfile:1
FROM maven:3.10.3-eclipse-temurin-25 AS build

WORKDIR /workspace
COPY pom.xml mvnw ./
COPY .mvn .mvn
RUN --mount=type=cache,target=/root/.m2 ./mvnw -B dependency:go-offline

COPY src ./src
RUN --mount=type=cache,target=/root/.m2 ./mvnw -B package

FROM eclipse-temurin:25-jre

RUN apt-get update \
    && apt-get install -y --no-install-recommends xvfb libxrender1 libxtst6 libxi6 \
    && rm -rf /var/lib/apt/lists/*

WORKDIR /app
COPY --from=build /workspace/target/pxp0p.jar ./app.jar
VOLUME ["/app/tmp"]
ENTRYPOINT ["sh", "-c", "xvfb-run -a java -jar /app/app.jar"]
