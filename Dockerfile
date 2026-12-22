# Java 17 runtime only: the JAR is built by Maven before this image is built
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY target/shopcalc.jar app.jar
# Run as a normal user instead of root
USER 1000
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
