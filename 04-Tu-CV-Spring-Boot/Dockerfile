# Etapa de construcción del .jar
FROM eclipse-temurin:25-jdk AS build
WORKDIR /app
COPY . .
RUN ./mvnw clean package -DskipTests
# Etapa de ejecución del .jar y creación de la imagen
FROM eclipse-temurin:25-jre
WORKDIR /app
COPY --from=build /app/target/*.jar CV.jar
EXPOSE 8080
CMD ["java", "-jar", "CV.jar"]