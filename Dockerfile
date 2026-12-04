FROM eclipse-temurin:21-jdk AS compilacion
WORKDIR /proyecto
COPY src/main/java/ ./src/
RUN mkdir -p /clases && javac -encoding UTF-8 -d /clases src/*.java

FROM eclipse-temurin:21-jre
WORKDIR /aplicacion
COPY --from=compilacion /clases ./clases
ENTRYPOINT ["java", "-cp", "clases", "Invernadero"]
