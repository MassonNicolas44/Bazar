FROM eclipse-temurin:25-jdk-alpine
ARG JAR_FILE=target/pruebatecnicabaza-0.0.1.jar
COPY ${JAR_FILE} app_pruebatecnicabaza.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","app_pruebatecnicabaza.jar"]