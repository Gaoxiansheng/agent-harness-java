FROM eclipse-temurin:17-jre-alpine AS base
WORKDIR /app

FROM maven:3.9-eclipse-temurin-17-alpine AS build
WORKDIR /src
COPY pom.xml .
COPY agent-harness-java-api/pom.xml agent-harness-java-api/
COPY agent-harness-java-app/pom.xml agent-harness-java-app/
COPY agent-harness-java-case/pom.xml agent-harness-java-case/
COPY agent-harness-java-domain/pom.xml agent-harness-java-domain/
COPY agent-harness-java-infrastructure/pom.xml agent-harness-java-infrastructure/
COPY agent-harness-java-trigger/pom.xml agent-harness-java-trigger/
COPY agent-harness-java-types/pom.xml agent-harness-java-types/
COPY plugins/sample-tools-plugin/pom.xml plugins/sample-tools-plugin/
COPY plugins/agent-harness-plugin-archetype/pom.xml plugins/agent-harness-plugin-archetype/
RUN mvn dependency:go-offline -q
COPY . .
RUN mvn package -DskipTests -q

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /src/agent-harness-java-app/target/*.jar app.jar
EXPOSE 8090
ENTRYPOINT ["java", "-jar", "app.jar", "--spring.profiles.active=standalone"]
