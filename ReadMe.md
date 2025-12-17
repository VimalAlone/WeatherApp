# 🌦️ WeatherApp

WeatherApp is a full-stack application that provides real-time weather information through a clean and responsive user interface. It consists of a Spring Boot backend service and a React + Vite frontend, containerized using Docker and orchestrated via Docker Compose.

---

## 📁 Project Structure
WeatherApp/
├── WeatherAppService/     # Backend (Spring Boot)
├── WeatherUi/            # Frontend (React + Vite)
└── docker-compose.yaml  # Container orchestration

---

## 🚀 Getting Started

### Prerequisites

- [Docker](https://www.docker.com/)
- [Node.js](https://nodejs.org/) 
- [Java 21+](https://www.oracle.com/java/technologies/downloads/#java21) 


### 🧩 Backend (WeatherAppService)

```bash

cd WeatherAppService
./gradlew bootRun

```


### ⚛️ Frontend (WeatherUi)

```bash

cd WeatherUi
npm install
npm run dev

```

### 📦 Docker Compose

To run both services together:
```bash

docker-compose up --build

```

📌 Notes
- Backend exposes REST endpoints for weather data.
- Frontend consumes these endpoints and displays weather info in a user-friendly format.
