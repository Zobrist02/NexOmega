# Build stage
FROM maven:3.9.16-eclipse-temurin-21 AS build

WORKDIR /app

# Copy Maven project configuration
COPY pom.xml .

# Download dependencies
RUN mvn dependency:go-offline

# Copy application source
COPY src ./src

# Build application
RUN mvn clean package -DskipTests


# Runtime stage
FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]