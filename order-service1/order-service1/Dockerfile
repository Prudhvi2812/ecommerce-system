FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY target/*.jar app.jar

#ENV SERVER_PORT=8080

EXPOSE 8082

ENTRYPOINT ["java", "-jar", "app.jar"]