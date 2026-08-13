# Acme Rollup

Spring Boot service that accepts a list of roles and returns the highest among them
(`USER` < `MODERATOR` < `ADMINISTRATOR`).

## Requirements

- Java 21+
- Maven 3.9+

## Make targets

| Target | Description |
| --- | --- |
| `make install` | Clean build and install to local Maven repo |
| `make clean` | Remove build output |
| `make test` | Run unit tests |
| `make run` | Start the app |
| `make debug` | Start the app with JDWP on port 8787 (`DEBUG_PORT=...` to override) |
| `make format` | Apply Spotless formatting (`mvn spotless:apply`) |
| `make lint` | Check Spotless formatting (`mvn spotless:check`) |

## Run

```bash
make run
# or: mvn spring-boot:run
```

App listens on [http://localhost:8080](http://localhost:8080).  
Swagger UI: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

## API

Feature endpoints (`/api/v1/features/**`) require `X-User-Role` (filter chain + `@PreAuthorize("hasRole('USER')")` minimum; MODERATOR/ADMINISTRATOR inherit USER). Rollup is permit-all. In Swagger UI, use **Authorize** for feature calls.

```bash
curl -X POST http://localhost:8080/api/v1/rollup \
  -H 'Content-Type: application/json' \
  -d '["USER","MODERATOR"]'
```

Response:

```text
"MODERATOR"
```

Seeded features: `dashboard` (USER), `reports` (MODERATOR), `admin-panel` (ADMINISTRATOR), and more.
Feature endpoints only return features at or below the caller's role.

## Tests

Unit tests (default):

```bash
mvn test
```

Manual integration tests (app must already be running):

```bash
mvn test -Pintegration
```
