# Etapa 1: Build
# compilar lo que esta dentro del projecto, obteniendo una img base de maven para generar el directorio guardando los recursos, copiamos al directo de pom.xml (4 lineas)
# se carga la img fuente con las últimas dos líneas
FROM maven:3.9-eclipse-temurin-21 AS build

WORKDIR /app

COPY pom.xml .

RUN mvn dependency:go-offline -B

COPY src ./src

RUN mvn clean package -DskipTests

# Etapa 2: Runtime
# obtener una img base
FROM eclipse-temurin:21-jre-jammy

# generar directorio
WORKDIR /app

# copiamos el jar generado a ese dorectorio
COPY --from=build /app/target/*.jar app.jar

# exponer la imagen  en el puerto x - esto no ejecuta aún el jar
EXPOSE 8080

# java -jar app.jar
# comando para ejecutar el jar
ENTRYPOINT ["java", "-jar", "app.jar"]