# Trường Thọ Restaurant — Backend API

REST API for a Vietnamese restaurant management system: menu, table floor, reservations, orders and invoices, QR bank-transfer payments with real-time confirmation, loyalty points, vouchers, an admin dashboard, and an **AI dish advisor** powered by Gemini and pgvector.

![Java](https://img.shields.io/badge/Java-17-orange?logo=openjdk)

<svg xmlns="http://www.w3.org/2000/svg" width="131.5" height="28" role="img" aria-label="SPRINGBOOT"><title>SPRINGBOOT</title><g shape-rendering="crispEdges"><rect width="131.5" height="28" fill="#000000"/></g><g fill="#fff" text-anchor="middle" font-family="Verdana,Geneva,DejaVu Sans,sans-serif" text-rendering="geometricPrecision" font-size="100"><image x="9" y="7" width="14" height="14" href="data:image/svg+xml;base64,PHN2ZyBmaWxsPSIjNjdhYzA5IiByb2xlPSJpbWciIHZpZXdCb3g9IjAgMCAyNCAyNCIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIj48dGl0bGU+U3ByaW5nIEJvb3Q8L3RpdGxlPjxwYXRoIGQ9Im0yMy42OTMgMTAuNzA1OC00LjczLTguMTg0NGMtLjQwOTQtLjcxMDYtMS40MTY2LTEuMjk0Mi0yLjI0MDItMS4yOTQySDcuMjcyNWMtLjgxOSAwLTEuODMwOC41ODM2LTIuMjQwMiAxLjI5NDJMLjMwNyAxMC43MDU4Yy0uNDA5NS43MTA2LS40MDk1IDEuODczIDAgMi41ODM3bDQuNzI1MiA4LjE4OWMuNDA5NC43MTA3IDEuNDE2NiAxLjI5NDMgMi4yNDAyIDEuMjk0M2g5LjQ1NWMuODE5IDAgMS44MjYtLjU4MzYgMi4yNDAyLTEuMjk0Mmw0LjcyNTItOC4xODljLjQwOTUtLjcxMDcuNDA5NS0xLjg3MzIgMC0yLjU4Mzh6TTEwLjk3NjMgNS43NTQ3YzAtLjUzNjUuNDM3Ny0uOTc0Mi45NzQyLS45NzQycy45NzQyLjQzNzcuOTc0Mi45NzQydjUuODIxN2MwIC41MzY2LS40Mzc3Ljk3NDItLjk3NDIuOTc0MnMtLjk3NDItLjQzNzYtLjk3NDItLjk3NDJ6bS45NzQyIDEyLjQyOTRjLTMuNjQyNyAwLTYuNjA3Ny0yLjk2NS02LjYwNzctNi42MDc3LjAwNDctMi4wODk2Ljk5My00LjA1MjEgMi42Njg1LTUuMzA0YS44NjU3Ljg2NTcgMCAwIDEgMS4yMTQyLjE3ODguODY1Ny44NjU3IDAgMCAxLS4xNzg4IDEuMjE0M2MtMi4xNjAyIDEuNjA0OC0yLjYxMiA0LjY1OTItMS4wMDcyIDYuODE5NCAxLjYwNDkgMi4xNjAzIDQuNjU5MyAyLjYxMiA2LjgxOTUgMS4wMDcyIDEuMjM3OC0uOTE3NyAxLjk2NzMtMi4zNzIgMS45NjczLTMuOTE1N2E0Ljg5NzIgNC44OTcyIDAgMCAwLTEuOTg2MS0zLjkyNWMtLjM4Ni0uMjgyNC0uNDY2LS44Mjg0LS4xODM2LTEuMjE0My4yODI0LS4zODYuODI4My0uNDY2IDEuMjE0My0uMTgzNSAxLjY4OTUgMS4yNDcxIDIuNjgyNiAzLjIyMzggMi42ODczIDUuMzIyOCAwIDMuNjQ3NC0yLjk2NSA2LjYwNzctNi42MDc3IDYuNjA3N3oiLz48L3N2Zz4="/><text transform="scale(.1)" x="757.5" y="175" textLength="875" font-weight="bold">SPRINGBOOT</text></g></svg>

![PostgreSQL](https://img.shields.io/badge/PostgreSQL-pgvector-336791?logo=postgresql&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-ready-2496ED?logo=docker&logoColor=white)

> **Live demo:** <https://www.truongtho.online> · 
**Frontend repo:** <https://github.com/buihuutam05062002/truongtho-fe>


## Features

**Customers**
- Browse the menu, search dishes, and chat with an AI advisor (*"món nào không cay, hợp cho trẻ em?"*)
- Book a table, view and cancel their own reservations
- Earn loyalty points on every paid invoice and redeem them for discounts
- Sign in with email/password or Google

**Staff**
- Floor map with live table status (available, reserved, in use, serving, maintenance)
- Confirm reservations, seat guests, open an order on a table, add or remove dishes, transfer a table
- Take payment by cash or **bank-transfer QR**; the invoice flips to *PAID* in real time
- Print receipts

**Admin**
- Dashboard: revenue, orders, top dishes, revenue by staff, payment-method mix
- Reports with date ranges and CSV export
- Manage menu, categories (with image upload to Cloudflare R2), employees, users and roles, vouchers

**Platform**
- JWT access + refresh tokens (HTTP-only cookie), Google OAuth, role-based access (`ADMIN`, `STAFF`, `CUSTOMER`)
- Rate limiting and login-attempt lockout
- Flyway database migrations, global exception handling, request validation

## Tech stack

| Area | Technology |
|---|---|
| Language / framework | Java 17, Spring Boot 4.1, Spring MVC, Spring Security, Spring Data JPA |
| Database | PostgreSQL, Flyway migrations, pgvector (HNSW, cosine distance) |
| AI | Spring AI 2.0 with Google Gemini (chat + 1536-dim embeddings), tool calling, streaming |
| Payments | SePay webhook, Server-Sent Events |
| Storage | Cloudflare R2 (S3-compatible, AWS SDK v2) |
| Mapping / boilerplate | MapStruct, Lombok, Caffeine |
| Build / deploy | Gradle, multi-stage Dockerfile |
| Testing | JUnit 5, Mockito (service-layer unit tests) |

## Architecture

```mermaid
flowchart LR
    U[Browser<br/>React SPA] -->|REST /api/v1| API[Spring Boot API]
    U <-->|SSE payment events| API
    API --> DB[(PostgreSQL<br/>+ pgvector)]
    API -->|chat + embeddings| G[Google Gemini]
    API -->|image upload| R2[(Cloudflare R2)]
    API -->|verify token| GO[Google OAuth]
    BANK[Bank transfer] --> SP[SePay] -->|webhook| API
```

### QR payment flow (real-time)

```mermaid
sequenceDiagram
    participant S as Staff screen
    participant A as API
    participant C as Customer (banking app)
    participant P as SePay
    S->>A: Create payment for invoice
    A-->>S: QR code + unique transaction code
    S->>A: Subscribe (SSE) to payment events
    C->>P: Transfer money with transaction code
    P->>A: Webhook (API key verified)
    A->>A: Match code, mark payment SUCCESS and invoice PAID, award points
    A-->>S: SSE event: PAID
    S->>S: Screen updates without refresh
```

### AI dish advisor

1. Every dish (name, description, category, price) is embedded with Gemini and stored in pgvector.
2. A customer question is sent to the chat model together with a restaurant-specific system prompt.
3. The model calls a **search tool** that runs a semantic similarity query on the menu and returns matching dishes.
4. The answer streams back to the browser token by token.

## Project structure

```
src/main/java/com/truongtho/be/
├── config/        security, CORS, rate limiting, AI and R2 configuration
├── controller/    REST controllers (admin/ for admin-only endpoints)
├── service/       business logic (invoices, payments, loyalty, vouchers, reservations, AI)
├── repository/    Spring Data JPA repositories
├── entity/        JPA entities
├── dto/           request / response objects
├── mapper/        MapStruct mappers
├── security/      JWT filter, user details
└── exception/     global error handling
src/main/resources/
├── db/            Flyway migrations
└── prompts/       AI system prompt
demo/seed.sql      demo data (optional)
```

## Getting started

### Prerequisites
- JDK 17
- PostgreSQL 15+ with the [`pgvector`](https://github.com/pgvector/pgvector) extension (`CREATE EXTENSION vector;`)
- A Google AI Studio API key (Gemini)
- *Optional:* Cloudflare R2 bucket, SePay account, Google OAuth client

### 1. Configure environment variables

| Variable | Description |
|---|---|
| `DB_URL`, `DB_USERNAME`, `DB_PASSWORD` | PostgreSQL connection, e.g. `jdbc:postgresql://localhost:5432/truongtho` |
| `SERVER_PORT` | HTTP port, e.g. `8080` |
| `JWT_SECRET` | Long random string used to sign tokens |
| `JWT_ACCESS_MINUTES`, `JWT_REFRESH_DAYS` | Token lifetimes (default `15` / `7`) |
| `CORS_ALLOWED_ORIGINS` | Frontend origin, e.g. `http://localhost:5173` |
| `COOKIE_SECURE`, `COOKIE_PATH` | Refresh-cookie settings (`true` in production over HTTPS) |
| `GEMINI_API_KEY` | Gemini API key |
| `GEMINI_CHAT_MODEL`, `GEMINI_CHAT_TEMPERATURE` | Chat model name and temperature |
| `GEMINI_EMBEDDING_MODEL` | Embedding model name (configured for 1536 dimensions) |
| `R2_ACCOUNT_ID`, `R2_ACCESS_KEY`, `R2_SECRET_KEY`, `R2_BUCKET`, `R2_PUBLIC_URL`, `R2_ENDPOINT` | Cloudflare R2 image storage |
| `GOOGLE_CLIENT_ID`, `GOOGLE_CLIENT_SECRET`, `GOOGLE_REDIRECT_URI` | Google sign-in |
| `SEPAY_WEBHOOK_API_KEY`, `SEPAY_ACCOUNT_NUMBER`, `SEPAY_BANK` | SePay QR payments |

Never commit real values. Keep them in a local `.env` (git-ignored) or your host's secret manager.

### 2. Run

```bash
./gradlew bootRun
```

Flyway creates all tables on first start. The API is then available at `http://localhost:8080/api/v1`.

### Run with Docker

```bash
docker build -t truongtho-be .
docker run -p 8080:8080 --env-file .env truongtho-be
```

The container listens on `$PORT` (default `8080`), so it works on Render, Railway, or Fly.io.

### Tests

```bash
./gradlew test
```

Unit tests cover the core business services: invoices, payments, loyalty points, vouchers, and reservations.

## Demo data

To fill an empty database with a realistic demo (menu, tables, 45 days of paid invoices, reservations, vouchers):

```bash
psql "$DB_URL" -f demo/seed.sql
```

Then log in as admin and call `POST /api/v1/admin/menu-index/reindex` so the AI advisor can search the menu.

> `seed.sql` **deletes existing business data**. Use a separate demo database.

### Demo logins

| Role | Email | Password |
|---|---|---|
| Admin | `admin@demo.truongtho.vn` | *shown on the live demo login page* |
| Staff | `staff1@demo.truongtho.vn` | `Demo@123` |
| Customer | `khach1@demo.truongtho.vn` | `Demo@123` |

## API overview

| Prefix | Purpose |
|---|---|
| `/api/v1/auth` | Register, login, refresh, logout, Google sign-in |
| `/api/v1/products`, `/categories` | Menu |
| `/api/v1/dining-tables` | Floor map and table status |
| `/api/v1/reservations` | Booking lifecycle |
| `/api/v1/invoices`, `/payments` | Orders, payment, QR, payment event stream |
| `/api/v1/customers` | Loyalty points and profile |
| `/api/v1/chat` | AI dish advisor (streaming) |
| `/api/v1/uploads` | Image upload |
| `/api/v1/admin/*` | Dashboard, reports, employees, users, menu indexing |
| `/api/webhooks/sepay` | Payment webhook (API-key protected) |

## Author

**Bùi Hữu Tâm** — [LinkedIn](https://linkedin.com/in/#) · [Email](mailto:buihuutam05062002@gmail.com)
