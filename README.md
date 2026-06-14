# Spring Boot Portfolio Application

A premium, high-fidelity portfolio application built using Spring Boot, Thymeleaf, and pure vanilla CSS with dynamic micro-interactions, glassmorphism, responsive grid styling, and interactive client-side filtering.

## 🚀 Features

- **Dynamic Interactive UI**: Fluid styling leveraging custom properties (HSL), glassmorphism design tokens, keyframe animations, and floating ambient background graphics.
- **Micro-Interactions**: Custom JavaScript handling mobile navigation drawer transitions, interactive project filtering, and real-time client-side form validation.
- **REST API & MVC Integration**: High-performing thymeleaf endpoints seamlessly integrated with H2-database seeded Spring Data JPA repositories and a project REST API.
- **Dockerized Architecture**: Standard multi-stage `Dockerfile` configured for instant compilation and lightweight packaging.
- **Auto-deployment Ready**: Pre-configured `render.yaml` Blueprint for single-click deployment on Render.

## 📂 Project Architecture

```text
portfolio/
├── src/
│   ├── main/
│   │   ├── java/com/dulmina/portfolio/
│   │   │   ├── PortfolioApplication.java        ← Entry point
│   │   │   ├── controller/
│   │   │   │   ├── PageController.java           ← MVC: Page routes & submissions
│   │   │   │   └── ProjectApiController.java     ← REST: API endpoints (/api/projects)
│   │   │   ├── model/
│   │   │   │   ├── Project.java                  ← JPA database entity
│   │   │   │   └── ContactForm.java              ← Validation DTO (not an entity)
│   │   │   ├── repository/
│   │   │   │   └── ProjectRepository.java        ← Spring Data JPA interface
│   │   │   └── service/
│   │   │       └── ProjectService.java           ← Business logic provider
│   │   └── resources/
│   │       ├── templates/
│   │       │   ├── fragments/
│   │       │   │   └── nav.html                  ← Shared Thymeleaf navigation header
│   │       │   ├── home.html                     ← Home / landing view
│   │       │   ├── projects.html                 ← All projects archive & filter
│   │       │   ├── about.html                    ← Biography & Career timeline
│   │       │   └── contact.html                  ← Validated contact form
│   │       ├── static/
│   │       │   └── css/
│   │       │       └── style.css                 ← CSS design system stylesheet
│   │       ├── data.sql                          ← Seed database script
│   │       └── application.properties            ← Configuration variables
│   └── test/
│       └── java/com/dulmina/portfolio/
│           └── controller/
│               └── PageControllerTest.java       ← Integration / WebMvc tests
├── Dockerfile                                    ← Multi-stage build manifest
├── render.yaml                                   ← Render blueprint configuration
├── .gitignore                                    ← Build / IDE exclusions
└── pom.xml                                       ← Dependency tree descriptor
```

## 🛠️ Local Setup

### Prerequisites

- Java Development Kit (JDK) 17 or later
- Maven 3.6+ (or use the included wrapper `./mvnw`)

### Running the Application

1. Clone or navigate into the directory:
   ```bash
   cd portfolio
   ```

2. Run the application using the Maven wrapper:
   ```bash
   ./mvnw spring-boot:run
   ```

3. The application will start and be available at:
   - Local Web UI: [http://localhost:8080](http://localhost:8080)
   - H2 Database Console: [http://localhost:8080/h2-console](http://localhost:8080/h2-console) (JDBC URL: `jdbc:h2:mem:portfoliodb`, User: `sa`, Password: *empty*)

4. To run tests:
   ```bash
   ./mvnw clean test
   ```

## 🐳 Docker Deployment

To build and run the application locally using Docker:

1. Build the container image:
   ```bash
   docker build -t portfolio-app .
   ```

2. Spin up the container:
   ```bash
   docker run -p 8080:8080 portfolio-app
   ```

## 🌐 API Reference

### Get All Projects
* **URL**: `/api/projects`
* **Method**: `GET`
* **Response**: JSON array containing all project details.

### Get Featured Projects
* **URL**: `/api/projects/featured`
* **Method**: `GET`
* **Response**: JSON array containing only featured projects.

### Get Project by ID
* **URL**: `/api/projects/{id}`
* **Method**: `GET`
* **Response**: Single project JSON object or `404 Not Found`.
