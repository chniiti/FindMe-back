FROM eclipse-temurin:17-jdk-jammy

# Set the working directory inside the container
WORKDIR /app

# Copy the JAR file into the container
COPY target/GatewayService-0.0.1-SNAPSHOT.jar GatewayService-0.0.1-SNAPSHOT.jar

EXPOSE 9082

# Run the application
ENTRYPOINT ["java", "-jar", "GatewayService-0.0.1-SNAPSHOT.jar"]
