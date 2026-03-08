FROM eclipse-temurin:17-jdk-jammy

# Set the working directory inside the container
WORKDIR /app

# Copy the JAR file into the container
COPY target/CodingameService-0.0.1-SNAPSHOT.jar CodingameService-0.0.1-SNAPSHOT.jar

EXPOSE 9056

# Run the application
ENTRYPOINT ["java", "-jar", "CodingameService-0.0.1-SNAPSHOT.jar"]

