# ========= Etapa de build =========
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app

# Copia o pom primeiro para aproveitar cache de dependências
COPY pom.xml .
RUN mvn -q -e -DskipTests dependency:go-offline

# Copia o restante do projeto e faz o build
COPY . .
RUN mvn -q -DskipTests package

# ========= Etapa de runtime (imagem leve) =========
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# Copia o jar gerado na etapa de build
COPY --from=build /app/target/*.jar app.jar

# Porta é definida pela plataforma; localmente cai no fallback 8080
ENV JAVA_OPTS=""
EXPOSE 8080

# Usa a PORT do ambiente quando existir (server.port=${PORT:8080} no application.properties)
CMD ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]
