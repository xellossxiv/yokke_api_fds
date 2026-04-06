# api-yokke — DMS User Account Integration

Spring Boot 3.2.4 REST API that acts as a middleware client to the DMS (Document Management System) server.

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

Verifies DMS credentials by calling the DMS login endpoint.

```
GET /dms/test_connection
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
  "message": "DMS connection successful",
  "data": {
    "message": "",
    "success": true,
    "result": {
      "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
      "sessionid": "abc123",
      "changepassword": false
    }
  },
  "timestamp": "2026-04-06T13:00:00"
}
```

**Response — 502 Bad Gateway** *(DMS login failed)*

```json
{
  "success": false,
  "statusCode": 502,
  "message": "DMS connection failed: Invalid credentials",
  "timestamp": "2026-04-06T13:00:00"
}
```

**cURL**

```bash
curl -X GET http://localhost:8080/dms/test_connection \
  -H "Accept: application/json"
```

---

### 2. Aggregate Account

Logs in to DMS to obtain a bearer token, then retrieves all DMS user accounts.

```
GET /dms/aggregateaccount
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
  "data": [
    {
      "id": "u001",
      "username": "john.doe",
      "name": "John Doe",
      "userEmail": "john.doe@yokke.co.id",
      "status": "Active",
      "role": "Admin",
      "group": "IT",
      "dept": "Technology"
    },
    {
      "id": "u002",
      "username": "jane.smith",
      "name": "Jane Smith",
      "userEmail": "jane.smith@yokke.co.id",
      "status": "Active",
      "role": "User",
      "group": "Finance",
      "dept": "Accounting"
    }
  ]
}
```

**cURL**

```bash
curl -X GET http://localhost:8080/dms/aggregateaccount \
  -H "Accept: application/json"
```

---

### 3. Create User

Logs in to DMS to obtain a bearer token, then creates a new user in DMS.

```
POST /dms/createuser
```

**Headers**

| Key          | Value            |
|--------------|------------------|
| Content-Type | application/json |
| Accept       | application/json |

**Request Body**

```json
{
  "id": "",
  "username": "john.doe",
  "userEmail": "john.doe@yokke.co.id",
  "groupId": "9cffb81d-005b-49d1-bcf0-9f4b70ae9247",
  "deptId": "5b46ec7d-b4b3-4143-ba6b-fca0c2ca905f",
  "roleId": "dfbc7213-7ae7-49e9-b901-6e7ad57c5f30",
  "active": true
}
```

**Response — 200 OK**

```json
{
  "success": true,
  "statusCode": 200,
  "message": "User created successfully",
  "data": {
    "id": "a1b2c3d4-...",
    "username": "john.doe",
    "name": null,
    "userEmail": "john.doe@yokke.co.id",
    "status": null,
    "role": "role22",
    "group": "BUSINESS INTEGRATION SUPPORT",
    "dept": "COMPLIANCE"
  },
  "timestamp": "2026-04-06T13:00:00"
}
```

**cURL**

```bash
curl -X POST http://localhost:8080/dms/createuser \
  -H "Content-Type: application/json" \
  -H "Accept: application/json" \
  -d '{
    "id": "",
    "username": "john.doe",
    "userEmail": "john.doe@yokke.co.id",
    "groupId": "9cffb81d-005b-49d1-bcf0-9f4b70ae9247",
    "deptId": "5b46ec7d-b4b3-4143-ba6b-fca0c2ca905f",
    "roleId": "dfbc7213-7ae7-49e9-b901-6e7ad57c5f30",
    "active": true
  }'
```

---

### 4. Update User

Logs in to DMS to obtain a bearer token, then updates an existing user in DMS.

```
POST /dms/updateuser
```

**Headers**

| Key          | Value            |
|--------------|------------------|
| Content-Type | application/json |
| Accept       | application/json |

**Request Body**

```json
{
  "id": "a1b2c3d4-...",
  "username": "john.doe",
  "userEmail": "john.doe@yokke.co.id",
  "groupId": "9cffb81d-005b-49d1-bcf0-9f4b70ae9247",
  "deptId": "5b46ec7d-b4b3-4143-ba6b-fca0c2ca905f",
  "roleId": "dfbc7213-7ae7-49e9-b901-6e7ad57c5f30",
  "active": true
}
```

**Response — 200 OK**

```json
{
  "success": true,
  "statusCode": 200,
  "message": "User updated successfully",
  "data": {
    "id": "a1b2c3d4-...",
    "username": "john.doe",
    "name": "John Doe",
    "userEmail": "john.doe@yokke.co.id",
    "status": "active",
    "role": "role22",
    "group": "BUSINESS INTEGRATION SUPPORT",
    "dept": "COMPLIANCE"
  },
  "timestamp": "2026-04-06T13:00:00"
}
```

**cURL**

```bash
curl -X POST http://localhost:8080/dms/updateuser \
  -H "Content-Type: application/json" \
  -H "Accept: application/json" \
  -d '{
    "id": "a1b2c3d4-...",
    "username": "john.doe",
    "userEmail": "john.doe@yokke.co.id",
    "groupId": "9cffb81d-005b-49d1-bcf0-9f4b70ae9247",
    "deptId": "5b46ec7d-b4b3-4143-ba6b-fca0c2ca905f",
    "roleId": "dfbc7213-7ae7-49e9-b901-6e7ad57c5f30",
    "active": true
  }'
```

---

### 5. Get User By ID

Logs in to DMS to obtain a bearer token, then retrieves a single user by ID.

```
GET /dms/user/detail/{userId}
```

**Headers**

| Key    | Value            |
|--------|------------------|
| Accept | application/json |

**Path Parameter**

| Parameter | Description      |
|-----------|------------------|
| `userId`  | The DMS user ID  |

**Request Body**

None.

**Response — 200 OK**

```json
{
  "success": true,
  "statusCode": 200,
  "message": "User retrieved successfully",
  "data": {
    "id": "a1b2c3d4-...",
    "username": "john.doe",
    "name": "John Doe",
    "userEmail": "john.doe@yokke.co.id",
    "status": "ACTIVE",
    "role": "role22",
    "group": "BUSINESS INTEGRATION SUPPORT",
    "dept": "COMPLIANCE"
  },
  "timestamp": "2026-04-06T13:00:00"
}
```

**cURL**

```bash
curl -X GET http://localhost:8080/dms/user/detail/a1b2c3d4-... \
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

| Property                  | Default                        | Description                       |
|---------------------------|--------------------------------|-----------------------------------|
| `dms-uat.base-url`        | `https://dmsuat.yokke.co.id`   | DMS UAT server base URL           |
| `dms-uat.auth.login-path` | `/dms/auth/login`              | DMS login endpoint path           |
| `dms-uat.auth.username`   | `uat5`                         | DMS login username                |
| `dms-uat.auth.password`   | `TestAdmin123!`                | DMS login password                |
| `dms-uat.user-path`       | `/dms/user`                    | DMS user list endpoint path       |
| `dms-uat.user-create-path`| `/dms/user/create`             | DMS user create endpoint path     |
| `dms-uat.user-update-path`| `/dms/user/update`             | DMS user update endpoint path     |
| `dms-uat.user-detail-path`| `/dms/user/detail`             | DMS user detail endpoint path     |
| `dms.ssl.skip-verify`     | `true`                         | Skip SSL validation (self-signed) |

---

## Build

```bash
mvn clean package -DskipTests
```

Output: `target/api-yokke-1.0.0.war`

Deploy to Tomcat by copying the WAR into the `webapps/` directory.
