FROM eclipse-temurin:21-jdk-alpine
VOLUME /tmp
COPY ./service/common/build/libs/common-*.jar common-service.jar
ENTRYPOINT ["java", "-jar", "/common-service.jar"]

