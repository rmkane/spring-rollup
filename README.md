# Spring Rollup

Monorepo for the Acme role-rollup demo: a Spring Boot API that picks the highest role from a list, and a Next.js dashboard that talks to it.

## Packages

| Path | Stack | Description |
| --- | --- | --- |
| [`acme-service`](acme-service/) | Java 21, Spring Boot | Role rollup + feature APIs (`:8080`) |
| [`acme-dashboard`](acme-dashboard/) | Next.js, React, pnpm | Dashboard UI (`:3000`) |

Open [`spring-rollup.code-workspace`](spring-rollup.code-workspace) for a multi-root VS Code / Cursor workspace.

## Requirements

- Java 21+
- Maven 3.9+
- Node.js 24+
- [pnpm](https://pnpm.io/) 11+

## Quick start

```bash
make install
```

Start each app in its own terminal:

```bash
make run-service    # http://localhost:8080  (Swagger: /swagger-ui.html)
make run-dashboard  # http://localhost:3000
```

Or with Docker:

```bash
make prod   # production images (detached)
make dev    # development with bind mounts
```

The dashboard expects the API at `http://localhost:8080` locally (`DASHBOARD_API_URL` in `acme-dashboard/.env.local`). In Compose, the dashboard proxies to `http://acme-service:8080` on the Docker network.

## Make targets

| Target | Description |
| --- | --- |
| `make install` | Install dependencies for service and dashboard |
| `make clean` | Clean build outputs |
| `make test` | Run tests / typecheck |
| `make lint` | Lint both packages |
| `make format` | Format both packages |
| `make run-service` | Start the Spring backend |
| `make run-dashboard` | Start the Next.js dashboard |
| `make run` | Print how to run both apps locally |
| `make prod` | Build and start production Compose stack |
| `make prod-down` | Stop production stack |
| `make prod-logs` | Tail production logs |
| `make dev` | Build and start development Compose stack |
| `make dev-down` | Stop development stack |
| `make dev-logs` | Tail development logs |

Compose files: [`compose.yaml`](compose.yaml) (prod), [`compose.dev.yaml`](compose.dev.yaml) (dev).

Package-specific targets and API details live in each package README.
