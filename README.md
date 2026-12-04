<div align="center">

# Ahorra Server

**The Spring Boot backend for Ahorra, a personal finance app. People write or say what they spent in their own words, confirm each entry, and get a daily report measured against their stated income.**

[![Java](https://img.shields.io/badge/Java-21-3498db)](#technology-stack)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1-3498db)](#technology-stack)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Flyway-3498db)](#technology-stack)
[![Redis](https://img.shields.io/badge/Redis-Redisson-3498db)](#technology-stack)
[![API](https://img.shields.io/badge/API-REST%20v1-2c3e50)](#api-overview)

</div>

---

## Table of Contents

1. [Project Overview](#project-overview)
2. [The Problem](#the-problem)
3. [The Solution](#the-solution)
4. [Features](#features)
5. [Technology Stack](#technology-stack)
6. [System Architecture](#system-architecture)
7. [Module Architecture](#module-architecture)
8. [Folder Structure](#folder-structure)
9. [Capture and Confirm Flow](#capture-and-confirm-flow)
10. [Security](#security)
11. [API Overview](#api-overview)
12. [Error Handling](#error-handling)
13. [Configuration](#configuration)
14. [Running Locally](#running-locally)
15. [Testing](#testing)
16. [Deployment](#deployment)
17. [Author](#author)

---

## Project Overview

Ahorra turns rough notes about money into proper books. A person types or records something like "bought eggs 300 and bread 1500", the server extracts the entries with a language model, and nothing is saved to the ledger until the person confirms it. Once a day is settled, the server closes it and writes a short report.

This repository is the server. It owns the ledger, the day-close rules, the reports and the spending analysis. Identity, sign-in, phone verification and password reset are delegated to [internal-auth-server](https://github.com/EzeDev98/internal-auth-server). The app people use is [ahorra-client](https://github.com/EzeDev98/ahorra-client).

## The Problem

- **Expense tracking is tedious.** Forms, categories and account pickers make people give up after a few days.
- **A language model cannot be trusted with money.** It can misread an amount, invent a figure or round one.
- **Unreviewed entries distort the picture.** If guesses count as facts, every total and verdict built on them is wrong.
- **Advice without context is noise.** Spending only means something when it is read against what the person earns.

## The Solution

- **Write it the way you say it.** One note can hold several entries. The model only extracts; it never decides what is correct.
- **Everything is checked in code.** Amounts, dates, direction and names from the model are validated before anything is staged.
- **Nothing counts until it is confirmed.** Parsed entries wait as pending cards. Only a confirmed entry becomes a balanced double-entry record.
- **Days are closed, not left open.** Unconfirmed entries block further capture until they are cleared, so a closed day is always complete.
- **Numbers come from the server.** Reports are built from confirmed ledger data, and any model-written text is rejected if it contains a number the server did not compute.

## Features

- Registration, sign-in and token refresh through internal-auth-server, with phone verification and password reset by SMS OTP
- One active session per user, ended on sign-out, on a new sign-in, by an administrator, or after 60 days
- Entry capture from text, up to 2,000 characters and 10 separate entries per note, with an optional idempotency key
- Voice capture: a recording of up to 2 MB is transcribed and returned for review, and is never stored
- A choice of parser: Groq, Anthropic, Google Gemini or Mistral, switched by one setting
- Pending entries that can be confirmed (with edits), discarded and restored
- A double-entry ledger with default accounts and starter categories created on first use
- A day gate: past days with unconfirmed entries, or today's after 22:00, must be cleared first
- A nightly close at 23:59 that closes clean days and suspends the rest
- A daily report for every closed day, with a verdict of over, on track or under
- Stated income as dated history, and variance against the lower bound of that income
- A 50/30/20 spending plan, with fixed obligations taken out of the needs share
- Spending analysis: baselines over 7, 30 and 90 days, habit detection over 56 days and a weekly trend
- A 6-digit app-lock PIN that locks for 15 minutes after 5 wrong attempts
- An evening web push reminder at 21:00 for people with entries still waiting
- Theme preference stored per user

## Technology Stack

| Area | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 4.1 (Web MVC, Data JPA, Data JDBC, Validation) |
| Security | Spring Security, OAuth2 Resource Server (JWTs from internal-auth-server), BCrypt |
| Database | PostgreSQL (production), MySQL (local development) |
| Migrations | Flyway (production only) |
| Cache and rate limits | Redis via Redisson |
| Entry parsing | Groq, Anthropic, Google Gemini or Mistral |
| Speech to text | Whisper on Groq |
| Notifications | Web Push (VAPID) with web-push and Bouncy Castle |
| API docs | springdoc-openapi 3.1 (Swagger UI) |
| Boilerplate | Lombok |
| Build and deployment | Maven, Docker, Render |

## System Architecture

```mermaid
flowchart LR
    Client["ahorra-client<br/>React PWA"]
    Server["ahorra-server<br/>Spring Boot"]
    Auth["internal-auth-server"]
    DB[("PostgreSQL or MySQL")]
    Redis[("Redis")]
    LLM["Entry parser<br/>Groq, Anthropic, Gemini or Mistral"]
    Whisper["Whisper on Groq"]
    Push["Browser push services"]

    Client <-->|"REST with JWT"| Server
    Server -->|"register, sign in, OTP"| Auth
    Auth -->|"close a session"| Server
    Server --> DB
    Server -->|"cache and rate limits"| Redis
    Server -->|"extract entries"| LLM
    Server -->|"transcribe audio"| Whisper
    Server -->|"daily reminder"| Push
    Push --> Client
```

## Module Architecture

Each feature is a package under `feature/` with its own `web`, `service`, `repository`, `model` and `dto` folders.

```mermaid
flowchart TB
    subgraph Identity
        auth["auth"]
        user["user"]
        session["session"]
        pin["pin"]
        passwordreset["passwordreset"]
        phoneverification["phoneverification"]
    end
    subgraph Books
        capture["capture"]
        accounting["accounting"]
        day["day"]
    end
    subgraph Insight
        report["report"]
        income["income"]
        plan["plan"]
        behavior["behavior"]
        obligation["obligation"]
    end
    client["client<br/>InternalAuthClient"]
    push["push"]

    auth --> client
    user --> client
    passwordreset --> client
    phoneverification --> client
    session --> client
    capture -->|"checks the gate"| day
    capture -->|"posts confirmed entries"| accounting
    day -->|"DayClosedEvent"| report
    day -->|"DayClosedEvent"| behavior
    report --> income
    plan --> income
    plan --> obligation
    push -->|"entries still waiting"| capture
```

## Folder Structure

```text
ahorra-server/
├── src/main/java/com/ahorra/
│   ├── AhorraApplication.java      # Application entry point
│   ├── client/                     # HTTP client and DTOs for internal-auth-server
│   ├── common/                     # Shared code used by every feature
│   │   ├── cache/                  # JSON cache over Redis
│   │   ├── constants/              # Limits and fixed values
│   │   ├── exception/              # Exceptions and the global error handler
│   │   ├── job/                    # Keep-alive job
│   │   ├── money/                  # Monetary precision and helpers
│   │   ├── response/               # Standard response body
│   │   ├── security/               # Security config, session filter, role checks
│   │   ├── util/                   # Rate limiter
│   │   └── web/                    # Keep-alive endpoint
│   ├── config/                     # Beans: HTTP client, Redisson, scheduling, OpenAPI
│   └── feature/
│       ├── accounting/             # Accounts, categories and the double-entry ledger
│       ├── admin/                  # Maintenance and data wipe endpoints
│       ├── appearance/             # Theme preference
│       ├── auth/                   # Sign-in, token refresh, registration checks
│       ├── behavior/               # Baselines, habits and trend
│       ├── capture/                # Raw entries, parsers, transcription, pending entries
│       ├── day/                    # Day gate, day close job and close events
│       ├── income/                 # Income history and variance
│       ├── obligation/             # Fixed recurring costs
│       ├── passwordreset/          # Password reset by OTP
│       ├── phoneverification/      # Phone verification by OTP
│       ├── pin/                    # App-lock PIN
│       ├── plan/                   # 50/30/20 spending plan
│       ├── push/                   # Push subscriptions and the evening reminder
│       ├── report/                 # Daily reports and the running total
│       ├── session/                # User sessions and sign-out
│       └── user/                   # Users and registration
├── src/main/resources/
│   ├── application.properties      # Shared settings
│   ├── application-dev.properties  # MySQL, schema managed by Hibernate
│   ├── application-prod.properties # PostgreSQL, schema managed by Flyway
│   └── db/migration/               # Flyway migrations
├── Dockerfile                      # Multi-stage build on Eclipse Temurin 21
├── render.yaml                     # Render blueprint: web service and Redis
└── pom.xml
```

## Capture and Confirm Flow

```mermaid
sequenceDiagram
    participant C as ahorra-client
    participant S as ahorra-server
    participant L as Entry parser
    participant D as Database

    C->>S: POST /entries/capture
    S->>S: Check the day gate
    S->>D: Save the raw entry as received
    S->>L: Text, today's date, account and category names
    L-->>S: Structured entries
    S->>S: Validate amounts, dates, direction and names
    S->>D: Save pending entries
    S-->>C: Confirmation cards
    C->>S: POST /entries/pending/{id}/confirm
    S->>D: Post a balanced ledger entry
    S-->>C: Confirmed entry
    Note over S,D: At 23:59 the close job closes clean days and suspends days with unconfirmed entries
    S->>D: Store the daily report and refresh baselines and habits
```

The raw entry is saved before the parser is called, so the person's words survive a failed parse. The parser call runs outside any database transaction.

## Security

- **Tokens.** Every protected request carries a JWT issued by internal-auth-server. The server validates it against the issuer's published keys and reads roles from the `roles` claim.
- **Sessions.** A valid token is not enough: a request is rejected with `401` and the code `SESSION_REVOKED` when the user has no active session here. A new sign-in replaces the previous session, and a session expires 60 days after it was created.
- **Service calls.** Calls to internal-auth-server use HTTP Basic with this app's client id and secret.
- **App-lock PIN.** Exactly 6 digits, stored as a BCrypt hash in its own table. Common, repeated and sequential PINs are refused. After 5 wrong attempts the PIN locks for 15 minutes. A forgotten PIN can be replaced within 10 minutes of signing in again.
- **Rate limits.** Password reset OTP requests are limited to 5 per phone number in 24 hours, counted in Redis.
- **Guarded maintenance endpoints.** The data wipe needs the `X-Reset-Secret` header and the phrase `WIPE-EVERYTHING`. Session invalidation needs the `X-Admin-Secret` header. Each endpoint is disabled while its secret is blank.
- **Admin role.** The maintenance refresh endpoint requires the role named by `ADMIN_ROLE_NAME`.
- **CORS.** Allowed origins are `http://localhost:*`, `https://*.onrender.com` and anything listed in `APP_CORS_EXTRA_ORIGINS`.
- **Untrusted model output.** The person's text is sent to the model as data, never as instructions, and every value that comes back is checked in code.

## API Overview

Every path is under `/api/v1`. "Public" means no token is needed.

| Method | Path | Access | Purpose |
|---|---|---|---|
| POST | `/register-user` | Public | Register a new user |
| POST | `/auth/login` | Public | Sign in |
| POST | `/auth/refresh-token` | Public | Get a new access token |
| POST | `/phone-number/verify` | Public | Verify a phone number by OTP |
| POST | `/phone-number/resend-verification` | Public | Resend the verification OTP |
| POST | `/password-reset/request` | Public | Request a reset OTP |
| POST | `/password-reset/verify-otp` | Public | Verify the reset OTP |
| POST | `/password-reset/complete` | Public | Set the new password |
| POST | `/logout/user` | Token | Sign out |
| POST | `/entries/capture` | Token | Parse a note into pending entries |
| POST | `/entries/transcribe` | Token | Turn a voice recording into text |
| GET | `/entries/pending` | Token | List pending entries |
| POST | `/entries/pending/{id}/confirm` | Token | Confirm an entry, with optional edits |
| POST | `/entries/pending/{id}/discard` | Token | Discard an entry |
| POST | `/entries/pending/{id}/restore` | Token | Restore a discarded entry |
| GET | `/day/status` | Token | Gate state and pending cards |
| GET | `/categories` | Token | List the user's categories |
| GET | `/income` | Token | Current income record |
| PUT | `/income` | Token | Set a new income range |
| GET | `/income/history` | Token | All income records |
| GET | `/income/variance` | Token | Spend against the income baseline |
| GET | `/plan` | Token | Current spending plan |
| GET | `/obligations` | Token | List fixed obligations |
| POST | `/obligations` | Token | Add an obligation |
| PUT | `/obligations/{id}` | Token | Update an obligation |
| DELETE | `/obligations/{id}` | Token | Delete an obligation |
| GET | `/report/ambient` | Token | Today's running total |
| GET | `/report/daily` | Token | Report history, with optional `from` and `to` |
| GET | `/report/daily/latest` | Token | Latest report |
| GET | `/report/daily/{date}` | Token | Report for one day |
| GET | `/behavior/overview` | Token | Baselines, habits and trend |
| GET | `/pin/status` | Token | Whether a PIN is set or locked |
| POST | `/pin` | Token | Set a PIN |
| PUT | `/pin` | Token | Change the PIN |
| POST | `/pin/verify` | Token | Check the PIN |
| POST | `/pin/remove` | Token | Remove the PIN |
| POST | `/pin/reset` | Token | Replace a forgotten PIN |
| POST | `/push/subscriptions` | Token | Register a device for push |
| DELETE | `/push/subscriptions` | Token | Remove a device |
| GET | `/push/reminder` | Token | Read the reminder setting |
| PUT | `/push/reminder` | Token | Change the reminder setting |
| GET | `/appearance` | Token | Read the saved theme |
| PUT | `/appearance` | Token | Save the theme |
| GET | `/keep-alive` | Public | Health check |
| POST | `/admin/maintenance/users/{userId}/refresh` | Admin role | Rerun close, reports and analysis for one user |
| POST | `/admin/reset/wipe` | `X-Reset-Secret` | Wipe all data |
| POST | `/admin/sessions/invalidate-by-username` | `X-Admin-Secret` | Close a user's session |

Interactive documentation is served at `/swagger-ui.html`.

## Error Handling

Errors are returned as RFC 9457 problem details. This is the response when someone tries to capture a new entry after 22:00 with entries still unconfirmed:

```json
{
  "type": "about:blank",
  "title": "Locked",
  "status": 423,
  "detail": "It is past 22:00. Please confirm your pending entries before logging more.",
  "instance": "/api/v1/entries/capture"
}
```

| Status | When |
|---|---|
| 400 | Invalid request, failed validation, wrong or expired OTP, wrong PIN (includes `attemptsRemaining`) |
| 401 | Missing or invalid token, rejected refresh token, session ended |
| 403 | The caller lacks the required role |
| 404 | The user or record does not exist |
| 409 | Registration details already belong to a user |
| 423 | Pending entries must be confirmed first |
| 429 | Too many attempts, or the PIN is locked (includes `retryAfterSeconds`) |
| 500 | Unexpected failure (includes a `traceId` that matches the server log) |
| 503 | The database cannot be reached |

Errors returned by internal-auth-server are passed on with their original status.

## Configuration

All settings are read from environment variables.

| Variable | Default | Purpose |
|---|---|---|
| `SPRING_PROFILES_ACTIVE` | `dev` | `dev` uses MySQL, `prod` uses PostgreSQL and Flyway |
| `PORT` | `2050` | HTTP port |
| `APP_TITLE` | `/api/v1` | Base path of every endpoint |
| `BASE_URL` | `http://localhost:2050` | This service's public URL, used by the keep-alive job |
| `APP_TIMEZONE` | `Africa/Lagos` | Time zone that decides what "today" is |
| `APP_DAY_HARD_GATE_TIME` | `22:00` | Time after which today's unconfirmed entries block capture |
| `APP_DAY_CLOSE_CRON` | `0 59 23 * * *` | When each day is closed or suspended |
| `APP_PUSH_NUDGE_CRON` | `0 0 21 * * *` | When the evening reminder is sent |
| `APP_CORS_EXTRA_ORIGINS` | empty | Extra allowed browser origins, comma separated |
| `ADMIN_ROLE_NAME` | `admin_role` | Role that counts as an administrator |
| `INTERNAL_AUTH_ISSUER_URL` | `http://localhost:5151` in dev | JWT issuer |
| `INTERNAL_AUTH_BASE_URL` | `http://localhost:5151/api/v1` in dev | Base URL of the internal-auth-server API |
| `INTERNAL_AUTH_CLIENT_ID` | `ahorra` | This app's client id on internal-auth-server |
| `INTERNAL_AUTH_CLIENT_SECRET` | empty | This app's client secret |
| `INTERNAL_AUTH_RESET_SECRET` | empty | Secret sent to internal-auth-server during a data wipe |
| `APP_RESET_SECRET` | empty | Enables the data wipe endpoint when set |
| `APP_SESSION_INVALIDATE_SECRET` | empty | Enables the session invalidation endpoint when set |
| `REDIS_HOST` | `localhost` | Redis host |
| `REDIS_PORT` | `6379` | Redis port |
| `REDIS_PASSWORD` | empty | Redis password |
| `REDIS_DATABASE` | `0` | Redis database index |
| `POSTGRES_URL` | none | PostgreSQL host (prod) |
| `DB_PORT` | `5432` | PostgreSQL port (prod) |
| `POSTGRES_DB` | none | PostgreSQL database name (prod) |
| `POSTGRES_USER` | empty | PostgreSQL user (prod) |
| `POSTGRES_PASSWORD` | empty | PostgreSQL password (prod) |
| `APP_PARSER_PROVIDER` | `groq` | Which parser is active: `groq`, `anthropic`, `gemini` or `mistral` |
| `GROQ_API_KEY` | empty | Groq key, used for parsing and transcription |
| `GROQ_MODEL` | `openai/gpt-oss-120b` | Groq parsing model |
| `GROQ_BASE_URL` | `https://api.groq.com/openai/v1` | Groq API URL |
| `GROQ_TIMEOUT_SECONDS` | `20` | Parsing timeout |
| `GROQ_TRANSCRIPTION_MODEL` | `whisper-large-v3-turbo` | Transcription model |
| `GROQ_TRANSCRIPTION_TIMEOUT_SECONDS` | `30` | Transcription timeout |
| `ANTHROPIC_API_KEY` | empty | Anthropic key, used for parsing and for report text |
| `ANTHROPIC_MODEL` | `claude-haiku-4-5` | Anthropic model |
| `ANTHROPIC_BASE_URL` | `https://api.anthropic.com` | Anthropic API URL |
| `ANTHROPIC_TIMEOUT_SECONDS` | `20` | Anthropic timeout |
| `GEMINI_API_KEY` | empty | Gemini key |
| `GEMINI_MODEL` | `gemini-flash-latest` | Gemini model |
| `GEMINI_BASE_URL` | `https://generativelanguage.googleapis.com/v1beta` | Gemini API URL |
| `GEMINI_TIMEOUT_SECONDS` | `20` | Gemini timeout |
| `MISTRAL_API_KEY` | empty | Mistral key |
| `MISTRAL_MODEL` | `mistral-small-latest` | Mistral model |
| `MISTRAL_BASE_URL` | `https://api.mistral.ai/v1` | Mistral API URL |
| `MISTRAL_TIMEOUT_SECONDS` | `20` | Mistral timeout |
| `VAPID_PUBLIC_KEY` | empty | Web push public key. Push is off while the keys are empty |
| `VAPID_PRIVATE_KEY` | empty | Web push private key |
| `VAPID_SUBJECT` | empty | Contact address for push services, as `mailto:name@example.com` |

Without `ANTHROPIC_API_KEY`, daily reports use the built-in template text instead of a model-written paragraph.

## Running Locally

You need Java 21, MySQL, Redis and a running [internal-auth-server](https://github.com/EzeDev98/internal-auth-server) with Ahorra registered as a client application.

```bash
git clone https://github.com/EzeDev98/ahorra-server.git
cd ahorra-server
```

1. Create a MySQL database named `ahorra_db`. The `dev` profile connects to `localhost:3306`; set your own username and password in `application-dev.properties`.
2. Start Redis on `localhost:6379`.
3. Start internal-auth-server on port `5151`.
4. Export the secrets the default setup needs:

```bash
export INTERNAL_AUTH_CLIENT_SECRET=your-client-secret
export GROQ_API_KEY=your-groq-key
```

5. Run the server:

```bash
./mvnw spring-boot:run
```

The API is at `http://localhost:2050/api/v1` and Swagger UI at `http://localhost:2050/swagger-ui.html`. In `dev`, Hibernate creates and updates the tables itself.

## Testing

```bash
./mvnw test
```

The suite holds one test, which checks that the application context loads. It needs MySQL, Redis and internal-auth-server running, because the context connects to all three.

## Deployment

The service ships as a Docker image built by the multi-stage `Dockerfile`, and `render.yaml` describes a Render deployment: a Docker web service and a Render Key Value (Redis-compatible) instance in the Frankfurt region, with `/api/v1/keep-alive` as the health check.

- Run with `SPRING_PROFILES_ACTIVE=prod` against PostgreSQL. Flyway applies the migrations on start-up, and Hibernate only validates the schema.
- The production connection requires SSL (`sslmode=require`).
- Set `BASE_URL` to the service's public URL so the keep-alive job can reach it. The job pings the service and the database every 3 minutes.
- Add the client's origin to `APP_CORS_EXTRA_ORIGINS` unless it is on `onrender.com`.

## Author

**Eze Moses John**
Built by Building with Eze.
