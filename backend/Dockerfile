# =====================================================================
# Dockerfile — build multi-stage do backend Spring Boot
#
# Estratégia:
#   1) Imagem "build" com JDK completo → compila o JAR
#   2) Imagem "runtime" com apenas JRE → menor e mais segura
#
# Resultado final: ~200MB (versus ~600MB+ se usássemos o JDK inteiro).
# =====================================================================

# ─────────────  Stage 1: build  ─────────────
FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /app

# Copia descritor primeiro para aproveitar cache de dependências
COPY pom.xml .
RUN apk add --no-cache maven && mvn -B dependency:go-offline

# Copia o código e compila
COPY src ./src
RUN mvn -B clean package -DskipTests

# ─────────────  Stage 2: runtime  ─────────────
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Usuário não-root por segurança
RUN addgroup -S shopapi && adduser -S shopapi -G shopapi
USER shopapi

# Copia apenas o jar gerado, não o código-fonte
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-Dspring.profiles.active=prod", "-jar", "app.jar"]
