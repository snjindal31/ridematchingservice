# 🚖 Ride Matching Service

## 📌 Overview

This project implements a **ride matching backend service** that assigns the **nearest available driver** to a rider request.

The system is:
- In-memory (no DB)
- Thread-safe under concurrent load
- Based on Euclidean distance for matching

---

## ✨ Features

- Register / update driver (location + availability)  
- Request ride → assigns nearest available driver  
- Complete ride → releases driver  
- Fetch nearest drivers with limit  
- Fetch rides by rider  
- Thread-safe driver allocation  

---

## 🏗️ Tech Stack

- Java 17  
- Spring Boot  
- Maven  
- ConcurrentHashMap  
- AtomicBoolean / AtomicReference  

---

## 📂 Project Structure

```
src/main/java/com/ecabs/ridematchingsvc

controller        -> REST APIs
application       -> Service interfaces
application/impl  -> Business logic
domain/model      -> Driver, Ride, Location
dto               -> Request/Response objects
mapper            -> DTO ↔ Domain mapping
store             -> In-memory storage
exception         -> Custom exceptions
util              -> Helpers (distance calculation)
```

---

## ⚙️ Setup & Run

### Clone

```
git clone <your-repo-link>
cd ridematchingservice
```

### Build

```
mvn clean install
```

### Run

```
mvn spring-boot:run
```

---

## 🚀 API Endpoints

### Driver APIs

#### Register / Update Driver

```
POST /drivers
```

Request:
```
{
  "id": "D1",
  "x": 10,
  "y": 20,
  "available": true
}
```

---

#### Get Nearest Drivers

```
GET /drivers/nearest?x=0&y=0&limit=3
```

---

### Ride APIs

#### Request Ride

```
POST /rides/request
```

Request:
```
{
  "riderId": "R1",
  "x": 0,
  "y": 0
}
```

---

#### Complete Ride

```
POST /rides/{id}/complete
```

---

#### Get Rides by Rider

```
GET /rides?riderId=R1
```

---

## 🧮 Distance Calculation

```
distance = sqrt((x1 - x2)^2 + (y1 - y2)^2)
```

---

## 🧱 Architecture (High Level)

```
Client
  |
  v
Controller Layer
  |        \
  v         v
DriverService   RideService
      \           /
       v         v
        InMemoryStore (ConcurrentHashMap)
               |
               v
        Domain Models (Driver, Ride, Location)
```

---

## 🔄 Ride Request Flow

```
Client
  |
  v
RideController
  |
  v
RideService
  |
  v
Fetch all drivers from Store
  |
  v
Sort drivers by distance
  |
  v
Try acquire driver (AtomicBoolean)
  |
  |--- Success ---> Create Ride → Save → Return response
  |
  |--- Fail ------> Try next driver
  |
  v
If none available → Error response
```

---

## ✅ Ride Completion Flow

```
Client
  |
  v
RideController
  |
  v
RideService
  |
  v
Fetch ride from Store
  |
  v
Mark ride COMPLETED
  |
  v
Release driver (available = true)
  |
  v
Return success
```

---

## 🔍 Nearest Drivers Flow

```
Client
  |
  v
DriverController
  |
  v
DriverService
  |
  v
Fetch all drivers
  |
  v
Filter available drivers
  |
  v
Sort by distance
  |
  v
Apply limit (X drivers)
  |
  v
Return response
```

---

## 🧵 Concurrency Handling

```
Multiple Threads → Request Ride

        Thread 1          Thread 2
            |                 |
            v                 v
          tryAcquire() on same driver
                |
         AtomicBoolean ensures:
                |
        Only ONE thread succeeds
                |
        Prevents double allocation
```

---

## 🧪 Running Tests

```
mvn test
```

---

## ⚠️ Assumptions

- One active ride per rider  
- In-memory storage (no persistence)  
- No authentication  
- Straight-line distance only  

---

## 🚧 Improvements

- Add DB (PostgreSQL)  
- Add distributed locking (Redis)  
- Improve driver matching strategy  
- Add caching  
- Add metrics & monitoring  
- Add concurrency test cases  

---

## 🧠 Design Highlights

- Clean layered architecture  
- Thread-safe driver allocation  
- Atomic operations prevent race conditions  
- Simple and extensible design  

---

## 👨‍💻 Author

Satyanarayan Jindal
