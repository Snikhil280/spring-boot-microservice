# Start with a lightweight OpenJDK 17 image
FROM openjdk:26-ea-21-jdk-slim-trixie

LABEL "org.opencontainers.image.authors"="nikhil.com"


# Copy the built jar file into the container
COPY target/inventory-service-0.0.1-SNAPSHOT.jar inventory-service.jar

# execute the jar file
ENTRYPOINT ["java","-jar","/inventory-service.jar"]
