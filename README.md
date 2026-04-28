# DevOps Release Dashboard

Runnable dashboard that tracks release runs and summarizes success/failure counts.

## Run

```bash
mvn spring-boot:run
```

Open `http://localhost:8080`.

## Tech Stack

- Java 21
- Spring Boot 3.5.x
- Spring Web and Bean Validation
- Browser UI for release tracking

## What I Am Learning

- CI/CD dashboard data modeling.
- Summary endpoints for operational dashboards.
- How to evolve this toward GitHub Actions API integration.

## APIs

- `GET /api/releases`
- `POST /api/releases`
- `GET /api/releases/summary`
