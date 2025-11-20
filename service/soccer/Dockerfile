FROM eclipse-temurin:21-jdk-alpine
VOLUME /tmp
COPY ./service/soccer/build/libs/soccer-*.jar soccer-service.jar
ENTRYPOINT ["java", "-jar", "/soccer-service.jar"]

