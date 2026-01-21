# Stage 1: Build the JAR
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# Stage 2: Run the JARFROM eclipse-temurin:21-jdk
FROM eclipse-temurin:21-jdk
WORKDIR /app

# Copy JAR from build stage
COPY --from=build /app/target/*.jar app.jar

# Expose your app port
EXPOSE 8081

# Volume for logs
VOLUME /app/logs

# Run the application
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
	