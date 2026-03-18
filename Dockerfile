FROM amazoncorretto:21-al2-jdk
WORKDIR /opt/workdir

CMD ["java", "-Xms4096M", "-Xmx4096M", "-jar", "/app/app.jar"]
COPY target/core-*.jar /app/app.jar
EXPOSE 8006