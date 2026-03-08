FROM eclipse-temurin:17-jdk-jammy

# Set the working directory inside the container
WORKDIR /app

# Copy the JAR file into the container
COPY target/DiscoveryService-0.0.1-SNAPSHOT.jar DiscoveryService-0.0.1-SNAPSHOT.jar

EXPOSE 8761

# Run the application
ENTRYPOINT ["java", "-jar", "DiscoveryService-0.0.1-SNAPSHOT.jar"]
