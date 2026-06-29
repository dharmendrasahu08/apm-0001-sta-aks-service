# Step 1: Use an official OpenJDK runtime environment
FROM eclipse-temurin:25-jdk

# Step 2: Set the working directory inside the container
WORKDIR /app

# Step 3: Copy the compiled Spring Boot executable JAR file
COPY target/*.jar app.jar

# Step 4: Expose the standard Spring Boot embedded Tomcat port
EXPOSE 8080

# Step 5: Execute the Java application
ENTRYPOINT ["java", "-jar", "app.jar"]
