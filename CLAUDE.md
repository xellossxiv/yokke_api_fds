# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Commands

```bash
# Build (produces target/api-yokke-1.0.0.war)
mvn clean package -DskipTests

# Run locally
mvn spring-boot:run

# Run tests
mvn test

# Health check
curl http://localhost:8080/actuator/health
```

**Note:** `mvn` is not on the system PATH. Use an IDE (IntelliJ IDEA / VS Code with Spring Boot extension) to run the app via `ApiYokkeApplication.java`, or add a Maven 3.1+ installation to PATH first. The `mvnw.cmd` wrapper JAR is broken (3.x format, not executable via `java -jar`).

Deploy by copying the WAR to a Tomcat `webapps/` directory. There are currently no test files in `src/test/`.

## Architecture

This is a Spring Boot middleware that proxies requests to a DMS (Document Management System) server at `https://dmsuat.yokke.co.id`. It handles user account lifecycle: auth, CRUD, and role/group aggregation.

**Request flow:**
1. Client calls an endpoint on `DmsController`
2. Controller delegates to `DmsServiceImpl`
3. Service calls `fetchToken()` to obtain a fresh bearer token from the DMS login endpoint
4. Service makes the actual DMS API call with that token
5. Raw DMS response is mapped to a clean DTO and returned
6. Any HTTP/SSL/connection error is caught by `GlobalExceptionHandler` and wrapped in a standard `ApiResponse`

**Key design decisions:**
- **Token-per-request:** `fetchToken()` is called fresh on every public endpoint — no token caching
- **Response flattening:** Nested DMS responses are mapped into flat DTOs (`UserAccountDto`) for simpler client consumption
- **Paginated aggregation:** `aggregateAccount()` and `aggregateGroup()` loop through all DMS pages (size=50) before returning
- **Type-tagged aggregation:** `/aggregategroup` merges roles and group-depts into one list, each item has a `type` field (`"role"` or `"group - dept"`)
- **SSL bypass:** `RestTemplateConfig` disables certificate verification (intended for UAT/dev with self-signed certs)

**Package layout:**
- `controller/` — `DmsController`: 6 endpoints
- `service/` — `DmsService` interface + `DmsServiceImpl`
- `dto/` — request/response DTOs; `Dms*` prefix = raw DMS response, no prefix = outbound DTO
- `config/` — `RestTemplateConfig` (HTTP client with SSL bypass)
- `exception/` — `GlobalExceptionHandler`

## Configuration

All DMS connection settings are in `src/main/resources/application.yml` under the `dms-uat` prefix:

| Property | Default |
|----------|---------|
| `dms-uat.base-url` | `https://dmsuat.yokke.co.id` |
| `dms-uat.auth.username` | `uat5` |
| `dms-uat.auth.password` | `TestAdmin123!` |
| `dms.ssl.skip-verify` | `true` |

Path properties (`login-path`, `user-path`, `user-create-path`, etc.) map directly to DMS API endpoints.
