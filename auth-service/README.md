# 🔑 Auth-Service

### 🚀 Service Overview

The **Auth-Service** is the central security and user management node of the application. It handles **user registration**, **JWT authentication**, and enforces **role-based authorization** via Spring Security. It also acts as the **Producer** in messaging architecture, sending critical events (like new user registration and update) to RabbitMQ.

---

### ⚙️ Technology Stack & Configuration

| Component      | Technology              | Configuration Details                                                                              |
|:---------------|:------------------------|:---------------------------------------------------------------------------------------------------|
| **Framework**  | Java 21 / Spring Boot 3 | Uses Lombok for boilerplate reduction (`@RequiredArgsConstructor`).                                |
| **Security**   | Spring Security / JWT   | JWT expiration is **3,600,000 ms** (1 hour).                                                       |
| **Database**   | PostgreSQL / JPA        | Connection details fetched from `${DB_HOST}` environment variables. Flyway enabled for migrations. |
| **Pagination** | Spring Data Web         | Max page size limited to **50**; page parameters are **1-indexed**.                                |

---

### 🌐 API Endpoints & Authorization

This service exposes three main groups of endpoints, each with specific security rules:

| Controller            | HTTP Method | Path                    | Security Rule     | Description                                                |
|:----------------------|:------------|:------------------------|:------------------|:-----------------------------------------------------------|
| **AuthController**    | `POST`      | `/api/v1/auth/login`    | **Public**        | Authenticates user credentials and returns a **JWT**.      |
| **AuthController**    | `POST`      | `/api/v1/auth/register` | **Public**        | Registers a new user.                                      |
| **ProfileController** | `GET`       | `/api/v1/profile`       | **Authenticated** | Retrieves profile details of the currently logged-in user. |
| **ProfileController** | `PUT`       | `/api/v1/profile`       | **Authenticated** | Updates the profile of the currently logged-in user.       |
| **ProfileController** | `DELETE`    | `/api/v1/profile`       | **Authenticated** | Deletes the profile of the currently logged-in user.       |
| **UserController**    | `GET`       | `/api/v1/users`         | **ROLE_ADMIN**    | Retrieves a paginated list of all users.                   |
| **UserController**    | `GET`       | `/api/v1/users/{id}`    | **ROLE_ADMIN**    | Retrieves a specific user by ID.                           |
| **UserController**    | `PUT`       | `/api/v1/users/{id}`    | **ROLE_ADMIN**    | Updates a specific user by ID.                             |
| **UserController**    | `DELETE`    | `/api/v1/users/{id}`    | **ROLE_ADMIN**    | Deletes a specific user by ID.                             |

---

### ✉️ RabbitMQ Configuration (Producer)

The service acts as a **Producer**, sending messages over the configured exchange.

| Parameter                | Value                      | Purpose                                                                                                                                    |
|:-------------------------|:---------------------------|:-------------------------------------------------------------------------------------------------------------------------------------------|
| `custom.exchange-name`   | `notification_exchange`    | The exchange used for notification events.                                                                                                 |
| `custom.routing-key`     | `notification_routing_key` | The key used to route messages to the consumer queue (Mail-Service).                                                                       |
| `template.retry.enabled` | `true`                     | **Reliability:** Enables automatic message resending attempts (up to **5 times**) with exponential backoff if the broker connection fails. |

---

### 🔑 Key Environment Variables

The service relies on the following sensitive variables, typically defined in a `conf.env` file:

* `JWT_SECRET`: Secret key for signing and verifying JWTs.
* `DB_HOST`, `DB_USER`, `DB_PASSWORD`: PostgreSQL connection parameters.