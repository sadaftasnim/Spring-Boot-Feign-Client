# Spring Boot Microservices with OpenFeign

This project demonstrates how to use **Spring Cloud OpenFeign** in a **Spring Boot microservices architecture** for inter-service communication.  
The `order-service` communicates with the `inventory-service` using **Feign Client**, while service discovery is handled by **Eureka (service-registry)** and all requests are routed through the **API Gateway**.

---

## 🛠️ Tech Stack

* Java 17
* Spring Boot 3
* Spring Cloud OpenFeign
* Spring Cloud Gateway
* Eureka Server (Service Registry)
* Maven

---


## 📂 Project Structure

```

Spring-Boot-Feign-Client
│── api-gateway         → Spring Cloud Gateway for routing requests
│── inventory-service   → Manages product stock
│── order-service       → Places orders and checks inventory via Feign Client
│── service-registry    → Eureka Server for service discovery

```

### Order Service

```

order-service
│── src/main/java/com/example/order
│   ├── client/InventoryClient.java     → Feign Client for inventory-service
│   ├── controller/OrderController.java → Handles order requests
│   └── OrderServiceApplication.java    → Main entry point

````

## ⚙️ Features

* **Service Registry**: Uses **Eureka Server** for registering and discovering services.  
* **API Gateway**: Routes all client requests to the appropriate microservice.  
* **Feign Client**: Declarative REST client for calling `inventory-service` from `order-service`.  
* **Loose Coupling**: No need for hardcoded URLs; Feign + Eureka handles service resolution.  

---
## 🌐 Service URLs

* **Eureka Dashboard** → [http://localhost:8761](http://localhost:8761)
* **API Gateway** →  [http://localhost:8080](http://localhost:8080)

### Example Routes via Gateway

* **Inventory Service** → [http://localhost:8080/api/inventory](http://localhost:8080/api/inventory)
* **Order Service** → [http://localhost:8080/order](http://localhost:8080/order)
  
## ▶️ Order of Execution

1. **Start Eureka Server**  
   - Run `EurekaServerApplication`.  
   - Verify Eureka Dashboard at: [http://localhost:8761](http://localhost:8761)  

2. **Start Inventory Service**  
   - Run `InventoryServiceApplication`.  
   - It should register itself with Eureka.  
   - Test directly (optional): [http://localhost:8082/api/inventory](http://localhost:8082/api/inventory)  

3. **Start Order Service**  
   - Run `OrderServiceApplication`.  
   - It should register itself with Eureka.  
   - Order service will internally call **Inventory Service** via **Feign Client**.  
   - Test directly: [http://localhost:8081/api/order](http://localhost:8081/api/order)  

4. **(Optional) Start API Gateway**  
   - Run `ApiGatewayApplication`.  
   - All client requests go through the gateway.  
   - Test APIs through gateway:  
     - Order Service → [http://localhost:8080/api/order](http://localhost:8080/api/order)  
     - Inventory Service → [http://localhost:8080/api/inventory](http://localhost:8080/api/inventory)  

---

## 📬 Testing with Postman
### Place an Order (via Gateway)

**GET** `http://localhost:8080/api/order`

✅ **Sample Response:**

```text
📦 Order placed successfully -> ✅ Product is in stock

## ✅ Sample Response

"📦 Order placed successfully -> ✅ Product is in stock"


👉 The `order-service` will internally call the `inventory-service` using **Feign Client** (`InventoryClient`) before confirming the order.

