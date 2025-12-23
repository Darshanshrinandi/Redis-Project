# Spring Boot Redis Project

This is a **simple Spring Boot project** that demonstrates how to use **Redis** as an in-memory data store.

The project shows:
- Basic Redis configuration
- CRUD operations using Redis
- REST APIs to interact with Redis data

---

## Tech Stack
- Java
- Spring Boot
- Redis
- Spring Data Redis

---

## Project Structure
com.redis.api.redis_project
├── Config
│ └── RedisConfig.java
├── Controller
│ └── PersonController.java
├── Dao
│ └── PersonDao.java
├── Entity
│ └── Person.java
└── RedisProjectApplication.java

---

## How to Run
1. Start Redis on your system (port `6379`)
2. Run the Spring Boot application
3. Use Postman or browser to test the APIs

---

## Configuration
Redis configuration is defined in:
- `application.properties`
- Environment variables (`.env` file is ignored in Git)

---

## Purpose
This project is created for **learning and practice**, focusing on:
- Redis basics
- Spring Boot Redis integration
- Simple REST API development

---

## Author
Darshan S V  
Java Backend Developer
