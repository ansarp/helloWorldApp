FROM eclipse-temurin:21-jdk

COPY target/helloworld_Docker_App.jar /usr/app/

WORKDIR /usr/app

ENTRYPOINT ["java","-jar","helloworld_Docker_App.jar"]