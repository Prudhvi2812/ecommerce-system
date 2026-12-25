FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY target/*.jar app.jar

#ENV SERVER_PORT=8080

EXPOSE 8081

ENTRYPOINT ["java", "-jar", "app.jar"]