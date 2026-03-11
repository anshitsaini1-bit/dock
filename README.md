# Spring Boot Docker & Docker Compose Tutorial 🚀

This project demonstrates how to **containerize a Spring Boot application using Docker and run it with Docker Compose**.

The goal of this repository is to help developers understand:

* How to **build a Docker image for a Spring Boot project**
* How to **run the application using Docker**
* How to **use Docker Compose to manage containers**

---

# 📌 Project Overview

This project contains:

* Spring Boot REST API
* Dockerfile to build the application image
* docker-compose.yml to run the application

Docker allows packaging the application with its dependencies into containers so it runs consistently in any environment.

---

# 🛠 Tech Stack

* Java
* Spring Boot
* Maven
* Docker
* Docker Compose

---

# 📂 Project Structure

```
dock
│
├── src/main/java
├── src/main/resources
├── pom.xml
├── Dockerfile
├── docker-compose.yml
└── README.md
```

---

# ⚙️ Prerequisites

Install the following tools before running the project:

* Java 17+
* Maven
* Docker
* Docker Compose

Verify installation:

```
java -version
mvn -version
docker --version
docker compose version
```

---

# ▶️ Step 1: Build the Spring Boot Project

Build the jar file using Maven:

```
mvn clean package
```

After the build completes, a jar file will be created inside:

```
target/
```

---

# 🐳 Step 2: Dockerfile

The **Dockerfile** creates a Docker image for the Spring Boot application.

Example:

```dockerfile
FROM openjdk:17

WORKDIR /app

COPY target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar","app.jar"]
```

### Explanation

| Command    | Purpose                            |
| ---------- | ---------------------------------- |
| FROM       | Base image with Java               |
| WORKDIR    | Working directory inside container |
| COPY       | Copy jar into container            |
| EXPOSE     | Application port                   |
| ENTRYPOINT | Run Spring Boot app                |

---

# 🏗 Step 3: Build Docker Image

Build the Docker image using:

```
docker build -t springboot-docker-app .
```

Verify the image:

```
docker images
```

---

# 🧩 Step 4: Docker Compose

The **docker-compose.yml** file is used to start the application container easily.

Example structure:

```yaml
version: "3"

services:
  app:
    build: .
    container_name: springboot-app
    ports:
      - "8080:8080"
```

### What Docker Compose Does

* Builds the Docker image
* Creates the container
* Runs the application
* Manages networking automatically

---

# ▶️ Step 5: Run the Application with Docker Compose

Start the application:

```
docker compose up
```

or

```
docker-compose up
```

Docker Compose will:

1. Build the image
2. Create container
3. Start the Spring Boot application

---

# 🌐 Access the Application

Open in browser:

```
http://localhost:8080
```

---

# 🛑 Stop the Containers

```
docker compose down
```

---

# 📦 Useful Commands

List running containers:

```
docker ps
```

View logs:

```
docker compose logs
```

Remove containers:

```
docker compose down
```

---

# 🚀 Why Use Docker Compose?

Benefits:

* Run multiple containers with **one command**
* Manage dependencies between services
* Simplify local development
* Easy environment replication



[1]: https://github.com/hendisantika/spring-boot-docker-compose-mysql?utm_source=chatgpt.com "GitHub - hendisantika/spring-boot-docker-compose-mysql: Spring Boot Docker Compose MySQL"
