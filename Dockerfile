FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -B dependency:go-offline
COPY src ./src
RUN mvn -B package

FROM eclipse-temurin:21-jre-alpine AS runtime
LABEL com.azure.containerizationassist.createdby="containerization-assist"
WORKDIR /app
COPY --from=build /app/target/base-microservice.jar /app/app.jar
COPY config.yml /app/config.yml
RUN adduser -D -u 10001 appuser
USER appuser
EXPOSE 8080
HEALTHCHECK --interval=30s --timeout=3s --start-period=20s --retries=3 CMD wget --spider -q http://127.0.0.1:8081/healthcheck || exit 1
CMD ["java", "-jar", "/app/app.jar", "server", "/app/config.yml"]