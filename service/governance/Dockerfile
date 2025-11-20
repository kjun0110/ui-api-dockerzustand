FROM eclipse-temurin:21-jdk-alpine
VOLUME /tmp
COPY ./service/governance/build/libs/governance-*.jar governance-service.jar
ENTRYPOINT ["java", "-jar", "/governance-service.jar"]

