# Use a specific OpenJDK 1.8 image
FROM openjdk:8u111-jdk-alpine

# Set a working directory
WORKDIR /app

# Create a volume for temporary files (used by Spring Boot)
VOLUME /tmp

# Copy the JAR into the container and rename it
COPY target/Gocery-0.0.1-SNAPSHOT.jar grocery.jar

# Expose the port your app runs on
EXPOSE 9501

# Run the application
ENTRYPOINT ["java", "-jar", "grocery.jar"]
