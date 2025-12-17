FROM gradle:8.4-jdk21 AS builder
WORKDIR /app
COPY . .
RUN gradle build --no-daemon

FROM registry.access.redhat.com/ubi9/openjdk-21:latest
WORKDIR /app
COPY --from=builder /app/build/libs/WeatherAppService-1.0.0.jar WeatherAppService-1.0.0.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "WeatherAppService-1.0.0.jar"]