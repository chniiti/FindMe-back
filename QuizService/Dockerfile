FROM eclipse-temurin:17-jdk-jammy

# Set the working directory inside the container
WORKDIR /app

# Copy the JAR file into the container
COPY target/QuizService-0.0.1-SNAPSHOT.jar QuizService-0.0.1-SNAPSHOT.jar

EXPOSE 9074

# Run the application
ENTRYPOINT ["java", "-jar", "QuizService-0.0.1-SNAPSHOT.jar"]
