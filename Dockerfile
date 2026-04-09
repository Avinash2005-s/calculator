# Stage 1: Build using Maven and Java 17
FROM maven:3.8.7-eclipse-temurin-17 AS build
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests

# Stage 2: Run using a lightweight Java 17 Runtime
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
# Copies the jar file generated in the build stage
COPY --from=build /app/target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
