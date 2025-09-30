# Microservice Architecture Deployment Guide

This repository contains two core Java Spring Boot microservices — **Auth-Service** and **Mail-Service** — orchestrated via Docker Compose, utilizing PostgreSQL for persistence and RabbitMQ for asynchronous communication.

## ⚙️ Architecture Overview

| Service          | Primary Role                                           | Messaging Role                                      | Access                              |
|:-----------------|:-------------------------------------------------------|:----------------------------------------------------|:------------------------------------|
| **Auth-Service** | User Management, JWT Generation, Security Enforcement. | **Producer** (sends events like `User Registered`). | `http://localhost:8888`             |
| **Mail-Service** | Asynchronous Email Dispatch.                           | **Consumer** (listens for events to send emails).   | None (Internal)                     |
| **PostgreSQL**   | Relational Database (used by Auth-Service).            | N/A                                                 | `localhost:5433`                    |
| **RabbitMQ**     | Message Broker.                                        | N/A                                                 | `http://localhost:15672` (Admin UI) |

-----

## 🔑 Configuration: The `conf.env` File

Before deployment, you **must** create a file named **`conf.env`** in the root directory (where `docker-compose.yml` is located). This file contains all sensitive external configurations used by the services.

| Variable                                | Service | Description                                                                                      | Example Value                   |
|:----------------------------------------|:--------|:-------------------------------------------------------------------------------------------------|:--------------------------------|
| `JWT_SECRET`                            | Auth    | Secure key used by the Auth-Service to sign and verify JWT tokens. **Must be long and complex.** | `my_super_secure_jwt_key_12345` |
| `SPRING_MAIL_USERNAME`                  | Mail    | Username for SMTP authentication (e.g., your full email address).                                | `app_sender@example.com`        |
| `SPRING_MAIL_PASSWORD`                  | Mail    | Password or **App-Specific Password** for the SMTP account.                                      | `app_specific_password`         |
| `SPRING_MAIL_HOST`                      | Mail    | Hostname of the outgoing SMTP server (e.g., Gmail, Outlook).                                     | `smtp.gmail.com`                |
| `SPRING_MAIL_PROPERTIES_SMTP_SSL_TRUST` | Mail    | Hostname(s) to trust for SSL/TLS connections (often the same as `HOST`).                         | `smtp.gmail.com`                |

-----

## 🐳 Deployment Guide

### Prerequisites

Ensure that **Docker** and **Docker Compose** are installed on your system.

### Step 1: Build and Run Containers

Open your terminal, navigate to the project's root directory, and execute the following command to build the images and run all services:

```bash
docker compose up --build
```

> **Note:** The services are configured to wait for PostgreSQL and RabbitMQ to be **healthy** before starting, ensuring reliable initialization.

### Step 2: Service Access and Verification

After the services have launched, you can access the components using the external ports defined in the `docker-compose.yml`:

| Component               | External Port | Access URL               | Default Credentials |
|:------------------------|:--------------|:-------------------------|:--------------------|
| **Auth-Service API**    | `8888`        | `http://localhost:8888`  | -                   |
| **RabbitMQ Management** | `15672`       | `http://localhost:15672` | `guest`/`guest`     |

### Step 3: Stopping the Application

To stop and remove all containers, networks, and volumes (except the persistent data volume):

```bash
docker compose down
```

Database data is stored in the Docker volume `postgres_data`, which is **preserved** when using `docker compose down`.