# Java Modernisation - Todo App

A full-stack Todo application with a Spring Boot backend and React frontend.

## Project Structure

```
├── backend/    # Spring Boot REST API (Java 17)
└── frontend/   # React 18 frontend
```

## Prerequisites

- Java 17+
- Maven
- Node.js & npm

## Getting Started

### Backend

```bash
cd backend
./mvnw spring-boot:run
```

The API will be available at `http://localhost:8080`.

### Frontend

```bash
cd frontend
npm install
npm start
```

The app will be available at `http://localhost:3000`. Requests to `/api` are proxied to the backend.

## Tech Stack

- **Backend**: Java 17, Spring Boot 3.2, Maven
- **Frontend**: React 18, Create React App
