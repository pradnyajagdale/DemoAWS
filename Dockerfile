#Use ooficial OPEN JDK image
FROM openjdk:17
#Set working directory
WORKDIR /app
#copy your jar file into the container
COPY /build/libs/DemoAWS-1.0.0.jar /app/DemoAWS-1.jar
#Expose the port Spring Boot runs on
EXPOSE 9081
#Set the startup command to run your binary
ENTRYPOINT ["java","-jar","/app/DemoAWS-1.jar"]