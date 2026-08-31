# Usar una imagen base ligera de Java 17
FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
# Copiar el ejecutable compilado por Maven
COPY target/*.jar app.jar
EXPOSE 8080
# Ejecutar el contenedor
ENTRYPOINT ["java", "-jar", "app.jar"]