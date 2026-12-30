# EmployeeSphere

Employee and organization CRUD API written in Java with Spring Boot.

This project is self-contained. It uses only the `employeesphere-net` Docker network, its own PostgreSQL database, and its own Keycloak realm.

## Stack

- Java 25
- Spring Boot 4.2
- Spring Web MVC
- Spring Data JPA / Hibernate
- Spring Security OAuth2 Resource Server
- PostgreSQL 16
- Keycloak 26

## Start with Docker

```bash
docker compose up --build
```

| Service | Host | Container |
| --- | --- | --- |
| API | http://localhost:18082 | 8080 |
| Keycloak | http://localhost:18088 | 8080 |
| PostgreSQL | localhost:25434 | 5432 |

Compose project `employeesphere` uses network `employeesphere-net` and volume `employeesphere-pg`.

Wait until Keycloak finishes realm import before requesting a token.

## Local toolchain

```bash
mise install
mvn -q -DskipTests package
```

## Token

```bash
curl -s http://localhost:18088/realms/employeesphere/protocol/openid-connect/token \
  -d grant_type=password \
  -d client_id=employeesphere-api \
  -d username=admin \
  -d password=admin123
```

Users:

- `admin` / `admin123` with `employee-admin`
- `clerk` / `clerk123` with `employee-user` (read-only)

Send `Authorization: Bearer <access_token>` to `/api/**`. `GET /health` is public.

## Resources

- `/api/departments`
- `/api/designations`
- `/api/teams`
- `/api/employees`
- `/api/leave-requests`

Local study notes live in `notes/` and are gitignored.
