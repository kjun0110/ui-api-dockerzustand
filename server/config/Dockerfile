FROM eclipse-temurin:21-jdk-alpine
VOLUME /tmp
COPY ./server/config/build/libs/config-*.jar config-server.jar
ENTRYPOINT ["java", "-jar", "/config-server.jar"]