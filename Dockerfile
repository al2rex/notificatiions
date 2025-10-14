FROM eclipse-temurin:21-jdk
#FROM ubuntu:24.04
#FROM --platform=$TARGETPLATFORM eclipse-temurin:21-jdk
RUN apt-get update && apt-get install -y openjdk-21-jre
EXPOSE 9020
COPY target/notifications-0.0.1.jar myApp.jar
ENTRYPOINT ["java", "-jar", "myApp.jar"]