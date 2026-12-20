# ---------- Stage 1: build ----------
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app

# Copy the pom alone first to cache the dependencies
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Then the source code
COPY src ./src
RUN mvn package -DskipTests -B

# ---------- Stage 2: runtime ----------
FROM eclipse-temurin:17-jre
WORKDIR /app

# Non-root user
RUN useradd --system --no-create-home appuser
USER appuser

COPY --from=build /app/target/*.jar app.jar

EXPOSE 8204
ENTRYPOINT ["java", "-jar", "app.jar"]