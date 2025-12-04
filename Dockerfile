FROM amazoncorretto:17-alpine-jdk

EXPOSE 8080

COPY target/AuthorizationService-0.0.1-SNAPSHOT.jar myapp.jar

CMD ["java", "-jar", "myapp.jar"]