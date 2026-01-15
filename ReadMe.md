# README.md: Spring Boot REST API -> Docker -> Kubernetes

## Project Overview

This project demonstrates how to build a simple Spring Boot REST API, containerize it using Docker, deploy it on a Kubernetes cluster, and access the API via Postman or curl.

---

## Features

* Spring Boot REST API with a `/hello` endpoint
* Dockerized application
* Kubernetes Deployment and NodePort Service
* Step-by-step guide for building, deploying, and testing

---

## Prerequisites

* Java 17+ / 21+ installed
* Maven installed
* Docker installed and running
* Kubernetes cluster (Minikube, Kind, or any other)
* kubectl installed

---

## Step 1: Build Spring Boot Application

1. Clone the repository or create a Spring Boot project.
2. Ensure `spring-boot-starter-web` dependency is included.
3. Create REST controller:

```java
@RestController
public class HelloController {
    @GetMapping("/hello")
    public String hello() {
        return "Hello Spring Boot";
    }
}
```

4. Build the project:

```bash
mvn clean package
```

---

## Step 2: Dockerize Application

1. Create a `Dockerfile`:

```dockerfile
FROM openjdk:21-slim
WORKDIR /app
COPY target/demo-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

2. Build Docker image:

```bash
docker build -t springboot-demo:latest .
```

3. Test Docker image locally:

```bash
docker run -p 8080:8080 springboot-demo:latest
```

---

## Step 3: Kubernetes Deployment & Service

1. Create `deployment.yaml` and `service.yaml` as per the guide.
2. Apply manifests:

```bash
kubectl apply -f deployment.yaml
kubectl apply -f service.yaml
```

3. Verify pods and service:

```bash
kubectl get pods
kubectl get services
```

---

## Step 4: Access API

* **curl:**

```bash
curl http://localhost:30007/hello
```

* **Postman:**

    * Method: GET
    * URL: `http://localhost:30007/hello`

Expected response: `Hello Spring Boot`

---

## Troubleshooting

1. **ImagePullBackOff:**

    * Build image inside cluster or push to Docker Hub.
2. **Pod not ready:**

    * Check logs: `kubectl logs <pod-name>`
    * Ensure ports are correct

---

## References

* [Spring Boot](https://spring.io/projects/spring-boot)
* [Docker](https://www.docker.com/)
* [Kubernetes](https://kubernetes.io/)

---

**Author:** Talha Ejaz
**Date:** January 2026
