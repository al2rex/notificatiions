FROM eclipse-temurin:21-jdk

EXPOSE 9020
COPY target/notifications-0.0.1.jar myApp.jar
ENTRYPOINT ["java", "-jar", "myApp.jar"]