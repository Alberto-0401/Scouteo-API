FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
COPY scouteo-api-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar", "--spring.profiles.active=prod"]
