FROM eclipse-temurin:21-jdk-alpine
VOLUME /tmp
COPY ./server/discovery/build/libs/discovery-*.jar discovery-server.jar
ENTRYPOINT ["java", "-jar", "/discovery-server.jar"]

