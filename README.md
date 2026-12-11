# matchday ⚽

A FotMob-style football app: leagues, teams, matches and scores, built with **Spring Boot**.

> **Status:** work in progress. The REST API for leagues, teams and matches is done and backed by PostgreSQL. League standings, real fixtures from a football data API, user accounts and live score updates are next.

## Features so far

- **Full CRUD REST API** for leagues, teams and matches
- **Teams belong to leagues**: a team can only be created in a league that exists
- **Filtering**: matches by team (`?team=Arsenal`), leagues by country (`?country=England`)
- **Nested resources**: list all teams in a league (`/api/leagues/{id}/teams`)
- **Input validation** with clear, per-field error messages
- **Consistent error responses** using the standard `ProblemDetail` format (RFC 9457)
- **Correct HTTP status codes**: 200, 201 with a `Location` header, 204, 400, 404 and 409
- **Interactive API docs** with Swagger UI
- **PostgreSQL database** with the schema versioned by Flyway migrations and seed data for the Premier League
- **JPA entities with real relationships** (teams → leagues, matches → teams), lazily loaded and fetched without N+1 queries
- **Paging and sorting** on the team list (`?page=0&size=5&sort=name`)
- **Data integrity protection**: deleting something that is still referenced returns 409 instead of a server error

## Tech stack

- Java 25
- Spring Boot 4 (Spring Web MVC, Bean Validation, Spring Data JPA)
- PostgreSQL 17 (in Docker)
- Flyway
- springdoc-openapi (Swagger UI)
- Maven

## Running it locally

**Requirements:** JDK 25 or newer, and Docker.

1. Clone the repository:
   ```bash
   git clone https://github.com/IvanGenev26/matchday.git
   cd matchday
   ```
2. Create a `.env` file in the project root with a database password of your choice (it is gitignored):
   ```
   POSTGRES_PASSWORD=choose-a-password
   ```
3. Start PostgreSQL:
   ```bash
   docker compose up -d
   ```
4. Set the environment variables the app needs. The database password must match the one in `.env`. The football API token is only needed once fixtures are synced from the API; for now any value works:
   ```bash
   export POSTGRES_PASSWORD=choose-a-password
   export FOOTBALL_API_TOKEN=test123
   ```
5. Start the app. Flyway creates the tables and loads the seed data on the first run:
   ```bash
   ./mvnw spring-boot:run
   ```
6. Open the API docs at **http://localhost:8081/swagger-ui.html**

A `dev` profile is also available (port 8082, debug logging):
```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

## API overview

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/leagues` | List leagues (optional `?country=`) |
| GET | `/api/leagues/{id}` | Get a league |
| GET | `/api/leagues/{id}/teams` | List teams in a league |
| POST | `/api/leagues` | Create a league |
| PUT | `/api/leagues/{id}` | Update a league |
| DELETE | `/api/leagues/{id}` | Delete a league |
| GET | `/api/teams` | List teams (paged: `?page=&size=&sort=`) |
| GET | `/api/teams/{id}` | Get a team |
| POST | `/api/teams` | Create a team |
| PUT | `/api/teams/{id}` | Update a team |
| DELETE | `/api/teams/{id}` | Delete a team |
| GET | `/api/matches` | List matches (optional `?team=`) |
| GET | `/api/matches/{id}` | Get a match |
| POST | `/api/matches` | Create a match |
| PUT | `/api/matches/{id}` | Update a match |
| DELETE | `/api/matches/{id}` | Delete a match |

Ready-made example requests, including error cases, are in [`requests.http`](requests.http) and can be run directly from IntelliJ IDEA.

### Example error response

```json
{
  "title": "Bad Request",
  "status": 400,
  "detail": "validation failed",
  "errors": {
    "name": "must not be blank"
  }
}
```

## Project structure

The code is organised **by feature**, not by layer:

```
io.github.ivangenev26.matchday
├── MatchdayApplication.java
├── common/     shared exceptions, error handling, configuration
├── league/     entity, repository, service, controller, request/response records
├── team/
├── match/
└── user/       (coming later)
```

Each feature follows the same flow: **controller → service → repository → database**. Controllers only handle HTTP, and all rules live in the services.

The database schema lives in `src/main/resources/db/migration` as numbered Flyway migrations (`V1__init.sql`, `V2__seed.sql`, ...).

## Roadmap

- [x] REST API for leagues, teams and matches
- [x] Validation and consistent error handling
- [x] Swagger UI
- [x] PostgreSQL with Spring Data JPA and Flyway migrations
- [ ] Unit, slice and integration tests with CI on GitHub Actions
- [ ] Real fixtures and scores synced from a football data API
- [ ] League standings, match predictions and fixture difficulty ratings
- [ ] User accounts with Spring Security and JWT, favourite teams
- [ ] Live score updates in the browser
- [ ] Deployment with Docker