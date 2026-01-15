FROM eclipse-temurin:21-jdk
WORKDIR /app
COPY target/my-springBoot-app.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]
