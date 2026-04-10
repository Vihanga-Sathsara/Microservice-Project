# 🌿 Automated Greenhouse Management System (AGMS)

A Spring Boot + Spring Cloud Microservices project that simulates a real-world smart greenhouse system using live IoT sensor data and rule-based automation.

---

## 📌 Project Overview

AGMS is a distributed microservice architecture designed to:
- Collect real-time IoT temperature & humidity data
- Process data using automation rules
- Manage greenhouse zones and crops
- Secure APIs using JWT authentication

---

## 🧩 Microservices Architecture

### Infrastructure Services
- Eureka Server → Service Discovery
- Spring Cloud Gateway → API Gateway + JWT Security
- Spring Cloud Config Server → Centralized Configuration

### Domain Services
- Zone Service (8081) → Manages greenhouse zones & temperature limits
- Sensor Telemetry Service (8082) → Fetches live IoT data every 10 seconds
- Automation Service (8083) → Rule engine (brain of system)
- Crop Inventory Service (8084) → Manages crop lifecycle
- Auth Service (8085) → JWT authentication & token handling

---

## 🔄 System Workflow

1. User logs in → receives JWT token
2. Request goes through API Gateway (JWT validation)
3. Zone Service defines min/max temperature thresholds
4. Sensor Service fetches live IoT data
5. Automation Service applies rules:
    - If temperature > max → TURN_FAN_ON
    - If temperature < min → TURN_HEATER_ON
6. Crop Service manages lifecycle:
    - SEEDLING → VEGETATIVE → HARVESTED

---

## 🔐 Security

All requests require JWT token:

Authorization: Bearer <token>

- API Gateway validates all requests
- Unauthorized requests return 401 error
- Microservices are protected from direct external access

---

## ⚙️ Tech Stack

- Java 17+
- Spring Boot 3+
- Spring Cloud (Gateway, Eureka, Config)
- Spring WebFlux (IoT communication)
- Spring Data JPA
- MySQL
- Lombok
- WebClient

---

## 📡 API Gateway Routes

- /auth/**
- /api/zones/**
- /api/sensors/**
- /api/automation/**
- /api/crops/**

---

## 🔑 Authentication APIs

POST /auth/register  
POST /auth/login  
POST /auth/refresh

---

## 🌱 Zone Service APIs

POST /api/zones  
GET /api/zones/{zoneId}  
PUT /api/zones/{zoneId}  
DELETE /api/zones/{zoneId}

Example:
{
"name": "apple-zone",
"minTemp": 18.5,
"maxTemp": 30.0
}

---

## 📡 Sensor Service

GET /api/sensors/latest

---

## 🤖 Automation Service

POST /api/automation/process

Example:
{
"zoneId": "apple-zone",
"deviceId": "device-001",
"temperature": 35.5,
"humidity": 60.0,
"capturedAt": "2026-04-12T10:00:00Z"
}

GET /api/automation/logs

---

## 🌾 Crop Service

POST /api/crops

Example:
{
"cropName": "Tomato Batch A",
"quantity": 120,
"userId": "vihanga"
}

PUT /api/crops/{id}/status?status=HARVESTED  
GET /api/crops?userId=vihanga

---

## 🌐 External IoT API

http://104.211.95.241:8080/api

Provides:
- Temperature readings
- Humidity readings
- Device telemetry

---

## 🧠 Key Features

- Microservice-based architecture
- JWT authentication via API Gateway
- Real-time IoT data processing
- Rule-based automation engine
- Scheduled sensor polling (every 10 seconds)
- Service discovery with Eureka
- Centralized configuration with Config Server

---

## 📂 Project Structure

AGMS/
├── api-gateway
├── eureka-server
├── config-server
├── auth-service
├── zone-service
├── sensor-service
├── automation-service
├── crop-service

---

## 🛠 How to Run

1. Start Eureka Server
2. Start Config Server
3. Start API Gateway
4. Start all microservices
5. Run Auth Service → get JWT token
6. Test APIs using Postman

---

## 👨‍💻 Author

Developed by: Vihanga Sathsara  
Project: Automated Greenhouse Management System (Microservices Assignment)

---

## 📌 Notes

- All services must register with Eureka
- Gateway handles authentication (JWT)
- Internal communication via WebClient
- External IoT API provides live sensor data