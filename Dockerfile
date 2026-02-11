# Use official OpenJDK runtime as a parent image
FROM eclipse-temurin:21-jdk-jammy as builder

# Set working directory
WORKDIR /internshipFinder

# Copy Gradle files first to leverage Docker cache
COPY gradlew .
COPY gradle gradle
COPY build.gradle .
COPY settings.gradle .
COPY src src

# Make gradlew executable
RUN chmod +x gradlew

# Build the application
RUN ./gradlew clean build -x test

# Runtime stage
FROM eclipse-temurin:21-jre-jammy

WORKDIR /internshipFinder

# Copy the built JAR from the builder stage
COPY --from=builder /internshipFinder/build/libs/*.jar app.jar

# Expose the port your app runs on
EXPOSE 8080

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]