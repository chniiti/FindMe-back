FROM eclipse-temurin:17-jdk-jammy

# Set the working directory inside the container
WORKDIR /app

# Copy the JAR file into the container
COPY target/User_service-0.0.1-SNAPSHOT.jar User_service-0.0.1-SNAPSHOT.jar

EXPOSE 9068

# Run the application
ENTRYPOINT ["java", "-jar", "User_service-0.0.1-SNAPSHOT.jar"]
