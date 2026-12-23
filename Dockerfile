FROM eclipse-temurin:17-jdk

COPY target/helloworld_Docker_App.jar /usr/app/

WORKDIR /usr/app

ENTRYPOINT ["java","-jar","helloworld_Docker_App.jar"]