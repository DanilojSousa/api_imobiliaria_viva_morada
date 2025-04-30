# Usa a imagem base com OpenJDK 17
FROM eclipse-temurin:17-jdk-alpine

# Define o diretório de trabalho dentro do container
WORKDIR /app

# Copia apenas o arquivo JAR para o container
COPY sistema-0.0.1-SNAPSHOT.jar app.jar

# Expõe a porta da aplicação Spring Boot
EXPOSE 8080

# Define o comando de execução do container
ENTRYPOINT ["java", "-jar", "app.jar"]