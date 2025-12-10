# Stage 1 Build gradle
FROM gradle:jdk21-corretto AS build

RUN yum install -y nodejs npm && yum clean all

# Set the working directory
WORKDIR /app

# Copy the build tools
COPY gradlew .
COPY gradle ./gradle
COPY build.gradle .
COPY settings.gradle .
COPY package*.json .

# Run npm install
RUN npm install
RUN npm run build

# Copy the source code of our application
COPY src ./src

# Just in case the file is not executable
RUN chmod +x gradlew

# Build the application
RUN ./gradlew clean bootJar -x test

# Stage 2 Runtime
FROM amazoncorretto:21-alpine AS runtime

WORKDIR /app

COPY --from=build /app/build/libs/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
