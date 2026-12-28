# Internship management

University project: internships and student follow-up.

**Stack:** Java 21, Spring Boot, Spring Data JPA, Spring Security, Thymeleaf, REST + JavaScript, PostgreSQL, Docker.

## Run with Docker

1. Create a `.env` file next to `docker-compose.yml` (never commit it):

```
DB_PASSWORD=choose_one
ADMIN_PASSWORD=choose_another
```

2. Run `docker compose up --build`
3. Open http://localhost:8081

## Log in

| Role | Username | Password |
| --- | --- | --- |
| Admin | `admin@internship.local` | `ADMIN_PASSWORD` |
| Teacher | teacher email | set by the admin |
| Student | student email | set by the admin |

## Tests

`./mvnw clean test` (Windows: `.\mvnw.cmd clean test`). Tests use an in-memory H2 database.

## Structure

`web` (pages), `api` and `dto` (REST), `service`, `repository`, `entity`, `security`, `exception`.

## Git

Work on a `feature/...` or `fix/...` branch, open a Pull Request into `develop`. `main` holds the final version.
