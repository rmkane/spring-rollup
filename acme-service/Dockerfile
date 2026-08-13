# syntax=docker/dockerfile:1

FROM maven:3.9-eclipse-temurin-21-alpine AS development
WORKDIR /app
COPY pom.xml formatter.xml ./
COPY src ./src
EXPOSE 8080
CMD ["mvn", "-B", "spring-boot:run"]

FROM maven:3.9-eclipse-temurin-21-alpine AS build
WORKDIR /app
COPY pom.xml formatter.xml ./
COPY src ./src
RUN --mount=type=cache,target=/root/.m2 \
    mvn -B -DskipTests package

FROM eclipse-temurin:21-jre-alpine AS production
WORKDIR /app
RUN addgroup -S app && adduser -S app -G app
COPY --from=build /app/target/acme-dashboard-service-*.jar app.jar
USER app
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
