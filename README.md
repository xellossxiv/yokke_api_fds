# api-yokke — FDS Integration

Spring Boot 3.2.4 REST API that acts as a middleware client to the FDS server.

---

## Base URL

```
http://localhost:8080
```

> If deployed as a named WAR (e.g. `api-yokke-1.0.0.war`), prefix every path with `/api-yokke-1.0.0`.
> Rename the WAR to `ROOT.war` to serve from the root context.

---

## Endpoints

### 1. Test Connection

Verifies FDS credentials and returns the `Set-Cookie` headers from the FDS login response.

```
GET /fds/test_connection
```

**Headers**

| Key    | Value            |
|--------|------------------|
| Accept | application/json |

**Request Body**

None.

**Response — 200 OK**

```json
{
  "success": true,
  "statusCode": 200,
  "message": "FDS connection successful",
  "data": ["JSESSIONID=abc123; Path=/; HttpOnly"],
  "timestamp": "2026-04-06T13:00:00"
}
```

**Response — 502 Bad Gateway** *(FDS login failed)*

```json
{
  "success": false,
  "statusCode": 502,
  "message": "FDS connection failed: Invalid credentials",
  "timestamp": "2026-04-06T13:00:00"
}
```

**cURL**

```bash
curl -X GET http://localhost:8080/fds/test_connection \
  -H "Accept: application/json"
```

---

### 2. Aggregate Account

Logs in to FDS, then retrieves all user accounts across all pages.

```
GET /fds/aggregateaccount
```

**Headers**

| Key    | Value            |
|--------|------------------|
| Accept | application/json |

**Request Body**

None.

**Response — 200 OK**

```json
{
  "content": [
    {
      "createdBy": "SYSTEM",
      "createdDate": "2024-10-01T22:17:39.86Z",
      "lastModifiedBy": "SYSTEM",
      "lastModifiedDate": "2024-10-01T22:17:41.147Z",
      "userAccountId": "771f6e80-bd1b-4f69-a5a1-22a7b4397bb5",
      "username": "william",
      "email": "william.andhika@yokke.co.id",
      "passwordDateChanged": "2025-01-08T19:09:14.895123",
      "isPasswordSetup": true,
      "role": [
        {
          "roleId": "e344f60a-ad22-4924-a602-fd17fc7effa5",
          "roleName": "USER",
          "roleCode": "004",
          "roleDescription": "User"
        }
      ],
      "isLocked": false,
      "isPasswordExpired": true,
      "isDeleted": null
    }
  ]
}
```

**cURL**

```bash
curl -X GET http://localhost:8080/fds/aggregateaccount \
  -H "Accept: application/json"
```

---

## Health Check

Provided by Spring Boot Actuator.

```
GET /actuator/health
```

**cURL**

```bash
curl -X GET http://localhost:8080/actuator/health
```

**Response — 200 OK**

```json
{
  "status": "UP"
}
```

---

## Configuration

Key properties in `src/main/resources/application.yml`:

| Property              | Default                  | Description                       |
|-----------------------|--------------------------|-----------------------------------|
| `fds.base-url`        | `https://172.16.54.49`   | FDS server base URL               |
| `fds.auth.login-path` | `/fds/api/auth/login`    | FDS login endpoint path           |
| `fds.auth.username`   | `dwi.putra`              | FDS login username                |
| `fds.auth.password`   | *(see application.yml)*  | FDS login password                |
| `fds.user-account-path` | `/fds/api/user-account` | FDS user account endpoint path  |
| `dms.ssl.skip-verify` | `true`                   | Skip SSL validation (self-signed) |

---

## Build

```bash
mvn clean package -DskipTests
```

Output: `target/api-yokke-1.0.0.war`

Deploy to Tomcat by copying the WAR into the `webapps/` directory.
