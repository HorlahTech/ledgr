FROM eclipse-temurin:25-jdk
COPY target/*.jar ledgr.jar
EXPOSE 8082
ENTRYPOINT [ "java", "-jar", "ledgr.jar" ]