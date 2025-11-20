FROM eclipse-temurin:21-jdk-alpine
VOLUME /tmp
COPY ./service/user/build/libs/user-*.jar user-service.jar
ENTRYPOINT ["java", "-jar", "/user-service.jar"]

