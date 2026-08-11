# Estágio 1: Build da aplicação
FROM maven:3.9.4-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
# Compila o projeto pulando os testes para ser mais rápido no ambiente local
RUN mvn clean package -DskipTests

# Estágio 2: Imagem final enxuta (Boas práticas exigidas)
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# Criação de um usuário não-root por questões de segurança
RUN addgroup -S spring && adduser -S spring -G spring
USER spring:spring

COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]