FROM gradle:jdk21-corretto AS build

# Set the working directory
WORKDIR /app

# Copy the build tools
COPY gradlew .
COPY gradle ./gradle
COPY build.gradle .
COPY settings.gradle .

# Copy the source code of our application
COPY src ./src

# Just in case the file is not executable
RUN chmod +x gradlew

# Build the application
RUN ./gradlew clean build -x test

ARG JAR_FILE=/app/build/libs/*.jar

# Stage 2
FROM amazoncorretto:21-alpine AS runtime

WORKDIR /app

COPY --from=build ${JAR_FILE} app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
