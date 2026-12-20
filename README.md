# Base Dropwizard Microservice

A minimal Java 21 service using Dropwizard and Maven.

## Run with Docker

```sh
docker build -t base-microservice .
docker run --rm -p 8080:8080 base-microservice
```

Visit `http://localhost:8080/hello` for the sample JSON response. Docker checks service health using Dropwizard's admin endpoint on port 8081, which is not published by default. To access it from your machine, add `-p 127.0.0.1:8081:8081` to `docker run` and visit `http://localhost:8081/healthcheck`.

## Run locally

With JDK 21 or later and Maven 3.9 installed:

```sh
mvn test package
java -jar target/base-microservice.jar server config.yml
```

## Jenkins and Docker Hub

Configure a Jenkins Pipeline job to use this repository's `Jenkinsfile`. Configure a Linux agent with the Jenkins label `linux`, a Unix-compatible shell, and access to a Docker daemon. Create a Jenkins **Username with password** credential with ID `dockerhub-credentials`, using your Docker Hub username and an access token with permission to push images. Install the Jenkins Credentials Binding plugin if it is not already available.

Each successful build runs the Maven tests inside the Docker build and pushes `charlierocchi/javabuildtest:<build-number>` and `charlierocchi/javabuildtest:latest` to Docker Hub. The Jenkins credential must have push access to that repository. Change `IMAGE_NAME` in the pipeline to use a different repository name.