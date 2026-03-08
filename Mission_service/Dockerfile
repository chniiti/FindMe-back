FROM eclipse-temurin:17-jdk-jammy

# Set the working directory inside the container
WORKDIR /app

# Copy the JAR file into the container
COPY target/Mission_service-0.0.1-SNAPSHOT.jar Mission_service-0.0.1-SNAPSHOT.jar

EXPOSE 9055

# Run the application
ENTRYPOINT ["java", "-jar", "Mission_service-0.0.1-SNAPSHOT.jar"]
