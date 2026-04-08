FROM eclipse-temurin:21-jdk
COPY target/discount-app-1.0.jar app.jar
CMD ["java", "-jar", "app.jar"]