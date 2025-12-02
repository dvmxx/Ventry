# Use a minimal JRE base image for the final stage
FROM gradle:8.5.0-jdk21-jammy AS builder

#Set the working directory

WORKDIR /app

# Install Node.js and NPM for Tailwind CSS build

RUN apt-get update && apt-get install -y nodejs npm && npm install -g npm@latest

# Copy source files

COPY . .

# Build  CSS and Java
RUN npm install
RUN npm run build

# Grant execute permission for the Gradle wrapper
RUN chmod +x ./gradlew
RUN ./gradlew bootJar

# Create final image
FROM eclipse-temurin:21-jre-jammy

ENV JAR_FILE_NAME app.jar

WORKDIR /opt/app

COPY --from=builder /app/build/libs/*.jar ${JAR_FILE_NAME}

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "${JAR_FILE_NAME}"]