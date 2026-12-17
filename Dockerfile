FROM eclipse-temurin:25-jdk-alpine
ARG JAR_FILE=target/Bazar-0.0.1.jar
COPY ${JAR_FILE} app_bazar.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","app_bazar.jar"]