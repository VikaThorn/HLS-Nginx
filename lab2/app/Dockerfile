FROM eclipse-temurin:17
WORKDIR /app
COPY src/main/java/ ./
RUN javac App.java RequestHandler.java
EXPOSE 8080
CMD ["java", "App"]
