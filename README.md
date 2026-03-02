# The Ultimate Guide: Distributed E-Commerce Backend



This README is designed to take you from *zero knowledge* to understanding and running a complex **Microservices System**. By the end, you'll be able to explain exactly how this project works in an interview.

---

## 1. The Big Picture: What Did We Build?

Imagine you are building **Amazon**.

### The Old Way (The Monolith)
In the past, you'd build one giant app called `AmazonApp`.
*   If the **"Search"** feature broke, the whole site went down.
*   If **"Payments"** got slow, **"Orders"** got slow too.
*   Updating one tiny thing required re-testing *everything*.

### The New Way (Microservices) 🚀
This project uses **Microservices Architecture**. Instead of one giant monster, we built small, specialized apps that talk to each other:
1.  **Order Service:** Handles placing orders. Nothing else.
2.  **Payment Service:** Handles money. Nothing else.
3.  **Notification Service:** Sends emails. Nothing else.
4.  **API Gateway:** The "Receptionist" that directs traffic.

**Why is this better?**
*   **Resilience:** If the *Payment Service* crashes, users can still browse products (Search Service).
*   **Scalability:** On Black Friday, if millions of people are buying, we can make 10 copies of the *Order Service* without touching the *Notification Service*.

---

## 2. Key Technologies (The Tools)

### 🐳 Docker (The "Shipping Container")
*   **The Problem:** "It works on my machine!" (But crashes on the server because you have Java 17 and the server has Java 8).
*   **The Solution:** Docker wraps your app in a container. It includes the Code + Java + Libraries + Settings.
*   **The Result:** If it runs on your laptop in Docker, it runs *anywhere* in Docker.
*   **Keywords:** `Container`, `Image` (The blueprint for a container), `Dockerfile` (The recipe to build an image).

### 🐙 Docker Compose (The "Orchestrator")
*   **The Problem:** We have 5 services, a database, and a messaging system. Minimum 7 terminal windows to start them all? No thanks.
*   **The Solution:** A file called `docker-compose.yml`. It lists all the services we need.
*   **The Command:** `docker-compose up` says "Hey Docker, read this list and start everything for me."

### ☕ Java Spring Boot (The "Framework")
*   **Java:** The programming language.
*   **Spring Boot:** A "starter kit" for Java apps. It gives us a web server (Tomcat) and easy ways to talk to databases without writing thousands of lines of code from scratch.

### 🐘 MySQL (The "Brain")
*   **The Database:** Where we save data (Orders, Users, etc.) so it doesn't disappear when we turn off the computer.
*   **Dockerized:** We didn't install MySQL on your Windows. We just told Docker "Download the official MySQL image and run it."

### 📨 Kafka (The "Messenger")
*   **The Problem:** Service A needs to tell Service B something, but Service B is busy or offline.
*   **The Solution:** Service A drops a message in a mailbox (Kafka Topic). Service B picks it up when it's ready. This is called **Asynchronous Communication**.

---

## 3. Project Tour (Files & Folders)

### The Services
*   `api-gateway/`: The "Front Door". It runs on port **8080**.
    *   Clients (you) talk ONLY to this. It forwards requests to the others.
*   `order-service/`: Manages Orders (Port **8081**). Dependencies: MySQL, Kafka.
*   `payment-service/`: Processes Payments (Port **8082**). Dependencies: MySQL, Kafka.
*   `notification-service/`: Sends Alerts (Port **8083**). Dependencies: Kafka.
*   `common-library/`: Code shared between services (e.g., the "OrderEvent" object structure) so we don't write it 3 times.

### The Scripts
*   `pom.xml`: The "Shopping List" for Maven (our build tool). It lists libraries we need (Spring Boot, MySQL Driver, etc.).
*   `docker-compose.yml`: The "Master Plan". Defines all containers, ports, and networks.
*   `build.bat`: A shortage command I wrote to compile all the Java code at once.
*   `check_env.bat`: A helper script to verify you have Java and Maven installed.

---

## 4. How to Run It (Step-by-Step)

### 🚀 Setup & Run Instructions

**Prerequisites:**
*   **Java 17**: [Download Here](https://adoptium.net/)
*   **Maven 3.9**: [Download Here](https://maven.apache.org/download.cgi)
*   **Docker Desktop**: [Download Here](https://www.docker.com/products/docker-desktop/)

### Step 2: Build the Code
Run this in your terminal:
```powershell
.\build.bat
```
**What happens:** Maven goes into every service folder, downloads libraries, compiles Java code, and packages it into a `.jar` file (an executable Java program).

### Step 3: Launch the Containers
Run this:
```powershell
docker-compose up --build
```
**What happens:**
1.  Docker reads `docker-compose.yml`.
2.  It downloads images for MySQL, Kafka, Zookeeper, Redis.
3.  It builds images for our custom apps (`api-gateway`, etc.) using the `Dockerfile` inside each folder.
4.  It starts them all and connects them in a virtual network.

---

## 5. How to Test (The Verification)

Since we built a **Backend API** (no visual website yet), we test it using **HTTP Requests** (like a browser does behind the scenes).

### Scenario: Creating an Order
We want to tell the system: "User 123 wants to buy 1 item of Product 456 for $99.99".

**The Command:**
Copy and paste this into PowerShell:
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/orders" -Method Post -Body (@{userId="user_123"; productId="item_456"; quantity=1; price=99.99} | ConvertTo-Json) -ContentType "application/json"
```

**The Response:**
You will get back a long text string (a GUID), like `f9b0db40-4a1b...`.
*   **This ID confirms:**
    1.  Request hit the Gateway `8080`.
    2.  Gateway routed to Order Service `8081`.
    3.  Order Service saved to Database.
    4.  Order Service replied "Success, here is your ID".

---

