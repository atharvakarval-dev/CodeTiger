# <div align="center"><img src="logo.png" alt="CodeTiger Logo" width="220"/><br>🌲 codeTiger 🐯</div>

<div align="center">
  <h3><strong>The Senior-Designer Grade CI/CD Pipeline Simulator</strong></h3>
  <p>A premium, real-time automation engine fueled by Spring Boot multi-threading, custom Server-Sent Events (SSE), and a breathtaking misty evergreen forest parallax dashboard.</p>
</div>

<p align="center">
  <img src="https://img.shields.io/badge/Java-17%2B-007396?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 17+"/>
  <img src="https://img.shields.io/badge/Spring%20Boot-3.x-6DB33F?style=for-the-badge&logo=springboot&logoColor=white" alt="Spring Boot 3"/>
  <img src="https://img.shields.io/badge/UI--Theme-Misty%20Forest%20%26%20Amber%20Glow-ff9000?style=for-the-badge" alt="Theme"/>
  <img src="https://img.shields.io/badge/Aesthetic-Ultra%20Glassmorphism-22c55e?style=for-the-badge" alt="Aesthetic"/>
</p>

---

## ⚡ The Vision

Traditional CI/CD tools look like dry spreadsheets. **codeTiger** was built for developers who believe that dev tools should feel alive. It fuses a robust, asynchronous Spring Boot Java pipeline engine with a visually stunning, high-fidelity **Floating HUD Dashboard** styled with translucent frosted glassmorphism, responsive parallax layers, and deep glowing neon amber accents.

---

## 🏗️ System Architecture

```mermaid
graph TD
    User([Developer UI]) -->|Triggers Pipeline| Controller[Spring SSE Controller]
    Controller -->|Delegates to| Engine[Async Pipeline Engine]
    Engine -->|Spawns Threads| Workers[ExecutorService Runners]
    
    subgraph Multi-Threaded Core
        Workers -->|Executes Build| Stage1[Build Stage]
        Workers -->|Executes Test| Stage2[Test Stage]
        Workers -->|Executes Deploy| Stage3[Deploy Stage]
    end
    
    Workers -.->|Publishes Events| DB[(H2/MySQL Database)]
    Workers -.->|Streams Log Line| Streamer[SSE Event Streamer]
    Streamer ===>|Real-time SSE Stream| HUD[Floating HUD Terminal]
    
    style User fill:#051008,stroke:#ff9000,stroke-width:2px,color:#fff
    style HUD fill:#0a1411,stroke:#ff9000,stroke-width:2px,color:#fff
    style Engine fill:#1a3d36,stroke:#facc15,stroke-width:1px,color:#fff
    style Streamer fill:#f97316,stroke:#fff,stroke-width:1px,color:#000
```

---

## ✨ Key Technical Pillars

### 🌲 Premium Cinematic Frontend
*   **Parallax Hero Landscape**: Dynamic, layered evergreen forest depth shifts as you move your mouse.
*   **Glassmorphism Floating HUD**: Highly polished cards and controls using aggressive `backdrop-filter: blur(24px)` combined with fine translucent borders (`rgba(255, 255, 255, 0.15)`).
*   **Horizontal Node-Graph**: Clean, linear graph tracking the current step status in real-time, complete with rhythmic pulsing glow states and edge progress-flow animations.
*   **Slide-up Immersive Terminal**: A console drawer that slides up from the base of the viewport, presenting live streamed pipeline stdout logs with absolute styling precision.

### ⚙️ Asynchronous Spring Engine
*   **Multi-Threaded Execution**: Leverages `ExecutorService` and `CompletableFuture` pipelines to isolate execution environments without blocking main HTTP thread pools.
*   **Live Server-Sent Events (SSE)**: Streams state shifts and fine-grained system logs in real-time to the browser without polling overhead.
*   **Clean JPA Relational Entities**: Maps out a highly structured domain modeling pipelines, stages, and chronological historical runs.

---

## 🎨 Aesthetic Design Specifications

| Design Token | Value | Hex/RGBA | Purpose |
| :--- | :--- | :--- | :--- |
| **Forest Dark** | Background Base | `#0a1411` | Foundations & deep elements |
| **Misty White** | Primary Text Accent | `#f0f5f4` | High contrast text & headers |
| **Tiger Orange**| Primary Glow & High-light | `#f97316` | Triggers, active indicators |
| **Glass BG** | Translucent Backdrop | `rgba(10, 20, 17, 0.4)` | Blended overlay layers |
| **HUD Blur** | Backdrop filter | `24px` | Frosted glassy environment |

---

## 🚀 Getting Started

Experience the premium developer command center in under 3 minutes.

### 📋 Prerequisites
- **Java Development Kit (JDK)**: Version 17 or higher.
- **Maven**: (Self-configured wrapper `./mvnw` is included in the root).

### 🏁 Step-by-Step Launch

1.  **Clone & Enter Workspace**
    ```bash
    cd d:/CodeTiger
    ```

2.  **Start the Engine**
    Execute the maven spring-boot runner:
    ```bash
    ./mvnw spring-boot:run
    ```

3.  **Command Center UI**
    Open your browser and navigate to:
    ```text
    http://localhost:8080/
    ```

4.  **No JVM? Try Mock-Mode Dashboard Server**
    If you don't have Java configured locally yet, start the instant-response mock server:
    ```bash
    python -m http.server 8000
    ```
    Open `http://localhost:8000/src/main/resources/static/` to interact with our highly intelligent offline simulation mode!

---

## 📂 Project Organization

```text
d:/CodeTiger/
├── src/
│   ├── main/
│   │   ├── java/com/codetiger/           # Spring Boot Domain, SSE & Engine Controllers
│   │   └── resources/
│   │       ├── application.properties     # Database & Engine Parameters
│   │       └── static/                    # Glassmorphism Frontend Dashboard
│   │           ├── logo.png               # Custom Glowing Tiger Logo
│   │           ├── index.html             # Command Center Layout
│   │           ├── style.css              # Glassmorphism Styles & Parallax
│   │           └── app.js                 # EventSource Streams & UI Interactions
├── logo.png                               # Project Root Branding logo
├── pom.xml                                # Project Build Descriptor
└── README.md                              # Premium Handbook
```

---

<div align="center">
  <sub>Built with premium craftsmanship by the developer team for <strong>codeTiger</strong>.</sub>
</div>
