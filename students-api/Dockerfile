
# Stage 1: Build the Spring Boot application
FROM eclipse-temurin:25-jdk AS build

WORKDIR /app

# Copy Maven wrapper and project files
COPY .mvn/ .mvn/
COPY mvnw pom.xml ./

# Copy source code
COPY src/ src/

# Build the application
RUN chmod +x mvnw && ./mvnw -B clean package -DskipTests

# Stage 2: Run the application
FROM eclipse-temurin:25-jre

WORKDIR /app

# Create a non-root user
RUN useradd --system --uid 10001 appuser

# Copy the generated JAR
COPY --from=build /app/target/*.jar app.jar

# Run as non-root user
USER appuser

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
