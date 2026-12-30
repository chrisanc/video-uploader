FROM eclipse-temurin:21-jdk-alpine AS build
COPY . .
RUN ./gradlew clean build -x test

FROM eclipse-temurin:21-jre-alpine
COPY --from=build build/libs/demo-0.0.1-SNAPSHOT.jar /app.jar
COPY --from=build scripts/base.sh .
COPY --from=build scripts/docker-entrypoint.sh /docker-entrypoint.sh
RUN chmod +x /docker-entrypoint.sh
ENTRYPOINT ["/docker-entrypoint.sh"]