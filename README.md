<div align="center">
  <img src="logo.png" alt="CodeTiger Logo" width="300"/>
  <h1>CodeTiger CI/CD Pipeline Simulator</h1>
  <p>A premium, real-time CI/CD engine built with Spring Boot and Server-Sent Events.</p>
</div>

## Overview
CodeTiger is a high-grade pipeline simulator that accurately models the execution of CI/CD stages (Build, Test, Deploy). It features a multi-threaded asynchronous execution engine and a stunning, real-time frontend dashboard that streams pipeline logs via SSE.

## Features
- **Asynchronous Execution Engine**: Run multiple pipelines concurrently using Java `ExecutorService`.
- **Real-Time Log Streaming**: Live terminal output via Server-Sent Events (SSE).
- **Parallax Hero Dashboard**: A premium, misty mountain & tiger themed UI.
- **Relational Domain Model**: Clean JPA entities tracking pipelines, stages, and execution states.

## Getting Started
1. **Requirements**: Java 17+
2. **Run the Backend**:
   ```bash
   ./mvnw spring-boot:run
   ```
3. **View the Dashboard**:
   Open your browser and navigate to `http://localhost:8080/`.

> **Note**: A `logo.png` file is expected in the root directory to display the custom CodeTiger logo!
