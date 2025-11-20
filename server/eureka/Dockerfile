FROM eclipse-temurin:21-jdk-alpine
VOLUME /tmp
COPY ./server/eureka/build/libs/eureka-*.jar eureka-server.jar
ENTRYPOINT ["java", "-jar", "/eureka-server.jar"]

