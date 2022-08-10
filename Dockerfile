FROM openjdk:8u111-jdk-alpine
VOLUME /tmp
ADD /target/Gocery-0.0.1-SNAPSHOT.jar  app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
