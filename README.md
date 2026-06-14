# portfolio43

Dulmina Hasith's personal portfolio — built with Spring Boot + Thymeleaf.

## What this is
A dynamic, database-driven portfolio website for Dulmina Hasith (Aspiring Cybersecurity Engineer).
Projects are stored in an embedded H2 database and served via Spring Data JPA.

## Tech Stack
- Java 17 + Spring Boot 3
- Thymeleaf (server-side rendering)
- Spring Data JPA + H2 (in-memory database)
- Custom CSS (no UI frameworks)
- Maven

## Running Locally
```bash
./mvnw spring-boot:run
# Open: http://localhost:8080
# H2 Console: http://localhost:8080/h2-console
# JDBC URL: jdbc:h2:mem:portfoliodb
```

## Project Structure
```
src/main/
├── java/com/dulmina/portfolio/
│   ├── controller/    ← PageController (routes), ProjectApiController (REST)
│   ├── model/         ← Project entity, ContactForm DTO
│   ├── repository/    ← ProjectRepository (Spring Data)
│   └── service/       ← ProjectService
└── resources/
    ├── static/
    │   ├── css/style.css
    │   ├── js/main.js
    │   ├── images/avatar.jpg
    │   └── files/Dulmina_Hasith_CV.pdf
    └── templates/
        ├── home.html
        ├── about.html
        ├── projects.html
        ├── contact.html
        └── fragments/nav.html
```

## Adding a New Project
Add a row to `src/main/resources/data.sql` — no HTML changes needed.

## Deployment
Deployable to Render.com (free tier). Set JAR packaging in pom.xml.
