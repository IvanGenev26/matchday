# matchday ⚽

A FotMob-style football app: leagues, teams, matches and scores, built with **Spring Boot**.

> **Status:** work in progress. The REST API for leagues, teams and matches is done, with data kept in memory for now. A PostgreSQL database, real fixtures from a football data API, user accounts and live score updates are next.

## Features so far

- **Full CRUD REST API** for leagues, teams and matches
- **Teams belong to leagues**: a team can only be created in a league that exists, and a league that still has teams can't be deleted
- **Filtering**: matches by team (`?team=Arsenal`), leagues by country (`?country=England`)
- **Nested resources**: list all teams in a league (`/api/leagues/{id}/teams`)
- **Input validation** with clear, per-field error messages
- **Consistent error responses** using the standard `ProblemDetail` format (RFC 9457)
- **Correct HTTP status codes**: 200, 201 with a `Location` header, 204, 400, 404 and 409
- **Interactive API docs** with Swagger UI

## Tech stack

- Java 25
- Spring Boot 4 (Spring Web MVC, Bean Validation)
- springdoc-openapi (Swagger UI)
- Maven

## Running it locally

**Requirements:** JDK 25 or newer.

1. Clone the repository:
   ```bash
   git clone https://github.com/IvanGenev26/matchday.git
   cd matchday
   ```
2. Set the football API token as an environment variable. The real token is only needed once fixtures are synced from the API; for now any value works:
   ```bash
   export FOOTBALL_API_TOKEN=test123
   ```
3. Start the app:
   ```bash
   ./mvnw spring-boot:run
   ```
4. Open the API docs at **http://localhost:8081/swagger-ui.html**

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
| DELETE | `/api/leagues/{id}` | Delete a league (409 if it still has teams) |
| GET | `/api/teams` | List teams |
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
├── league/     controller, services, request/response records
├── team/
├── match/
└── user/       (coming later)
```

Each feature follows the same flow: **controller → service → storage**. Controllers only handle HTTP, and all rules live in the services.

## Roadmap

- [x] REST API for leagues, teams and matches
- [x] Validation and consistent error handling
- [x] Swagger UI
- [ ] PostgreSQL with Spring Data JPA and Flyway migrations
- [ ] Unit, slice and integration tests with CI on GitHub Actions
- [ ] Real fixtures and scores synced from a football data API
- [ ] League standings, match predictions and fixture difficulty ratings
- [ ] User accounts with Spring Security and JWT, favourite teams
- [ ] Live score updates in the browser
- [ ] Deployment with Docker