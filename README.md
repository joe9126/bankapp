# Bankapp

Bankapp is a Spring Boot REST API for user authentication and account transfers. It listens on port `8080` by default; there is no public web home page.

## Requirements

- JDK 27 (the version configured by this project)
- SQL Server reachable at `localhost:1433`
- A SQL Server database named `bankapp`

## Configure and run

From the project root in PowerShell, create a local environment file:

```powershell
Copy-Item .env.example .env
```

Edit `.env` and set:

- `DB_PASSWORD` to the password for the configured SQL Server `sa` account.
- `JWT_SECRET` to a base64url-encoded random key of at least 32 bytes.

Keep `.env` local; it is ignored by Git. Flyway applies the SQL files in `src/main/resources/database/migration` when the application starts. The database itself must already exist.

Start the application:

```powershell
.\mvnw.cmd spring-boot:run
```

The REST API base URL is `http://localhost:8080`. OpenAPI documentation is available at `http://localhost:8080/swagger-ui/index.html`; the current security configuration requires authentication for routes other than registration and login.

### Existing database without Flyway history

If the database already contains `customer_account` but has no `flyway_schema_history` records, Flyway will try to create the existing table and fail. For that existing database only, first verify its `customer_account` schema matches migration `V1`, then start once with baseline-on-migrate enabled:

```powershell
$env:SPRING_FLYWAY_BASELINE_ON_MIGRATE = "true"
.\mvnw.cmd spring-boot:run
```

Stop the app after it starts and remove the temporary setting:

```powershell
Remove-Item Env:\SPRING_FLYWAY_BASELINE_ON_MIGRATE
```

Do not use this baseline option for a fresh database or a database whose existing schema has not been checked.

## Authentication and API access

Registration and login are public. Both return a JSON object containing a JWT:

```json
{
  "token": "..."
}
```

Register a user:

```http
POST /register
Content-Type: application/json

{
  "firstName": "Jane",
  "lastName": "Doe",
  "username": "jane",
  "password": "choose-a-password",
  "role": "USER"
}
```

Log in with the same username and password:

```http
POST /login
Content-Type: application/json

{
  "username": "jane",
  "password": "choose-a-password"
}
```

Send the returned token to protected endpoints with this header:

```http
Authorization: Bearer <token>
```

Tokens expire after 24 hours.

| Method | Path | Access | Purpose |
| --- | --- | --- | --- |
| `POST` | `/register` | Public | Register and receive a token |
| `POST` | `/login` | Public | Authenticate and receive a token |
| `POST` | `/funds-transfer` | Authenticated | Secured test endpoint |
| `PATCH` | `/transfer-funds` | Authenticated | Transfer funds between existing accounts |

`PATCH /transfer-funds` expects this JSON body:

```json
{
  "originAccountNumber": "100001",
  "destinationAccountNumber": "100002",
  "amountToSend": 25.00
}
```

Both account numbers must exist and be active, and the origin account must have sufficient balance. The API currently has no endpoint for creating customer accounts; add the required account records to the database before testing transfers.
