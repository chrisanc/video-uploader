FROM eclipse-temurin:21-jdk-alpine
COPY . .
ENTRYPOINT ["./gradlew", "bootRun"]