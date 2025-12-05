# Stage 1 Node image to build tailwind
FROM node:18-alpine AS npm_deps

WORKDIR /app

# Copy node dependencies
COPY package*.json ./
COPY tailwind.config.js ./
COPY postcss.config.js ./

# Install dependencies
RUN npm install

# Stage 2 Build gradle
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

ENV JAR_FILE=/app/build/libs/*.jar

# Stage 3 Runtime
FROM amazoncorretto:21-alpine AS runtime

WORKDIR /app

COPY --from=build ${JAR_FILE} app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
