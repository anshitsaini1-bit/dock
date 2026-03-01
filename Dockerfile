FROM eclipse-temurin:21-jdk
WORKDIR /dockertest
COPY target/Cla-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 7777
ENTRYPOINT [ "java","-jar","app.jar" ]
