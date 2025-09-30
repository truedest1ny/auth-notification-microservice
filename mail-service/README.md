# 📧 Mail-Service

### 🚀 Service Overview

The **Mail-Service** is a specialized, dedicated worker node. Its sole responsibility is to **consume messages** from RabbitMQ and **dispatch emails**. It acts as the **Consumer** in the architecture. Through its robust retry settings, it ensures no email is missed or lost due to temporary failures, providing **high reliability for notifications**.

---

### ⚙️ Technology Stack

| Technology                  | Purpose                                                |
|:----------------------------|:-------------------------------------------------------|
| **Java 21 / Spring Boot 3** | Core application framework.                            |
| **Spring AMQP**             | Receiving and processing messages from RabbitMQ.       |
| **Spring Mail**             | Configuration and execution of email sending via SMTP. |

---

### 📌 Core Functionality

1.  **Queue Listening:** Automatically consumes messages from the configured RabbitMQ queue.
2.  **Email Dispatch:** Uses configured SMTP settings to send emails (e.g., welcome emails).
3.  **Guaranteed Processing:** Ensures message delivery logic prevents messages from being lost during temporary failures.

---

### 📬 RabbitMQ Configuration (Consumer)

The service acts as a **Consumer**, fetching messages from the queue.

| Parameter                      | Value                    | Purpose                                                                                            |
|:-------------------------------|:-------------------------|:---------------------------------------------------------------------------------------------------|
| `custom.queue-name`            | `notification_queue`     | The specific queue the service is listening to.                                                    |
| `listener.simple.retry`        | Enabled (`true`)         | **Reliability:** Configures retry logic for message processing failures (e.g., SMTP server error). |
| `listener.simple.max-attempts` | `3`                      | Maximum attempts to process a message before it is handled as a permanent failure.                 |
| **Key Principle**              | `AckMode.AUTO` (default) | The message is deleted from the broker **only after successful processing**.                       |

---

### 📧 SMTP Configuration (Email)

The service uses the following settings to connect to the mail server:

| Parameter                                  | Source                | Description                                                                      |
|:-------------------------------------------|:----------------------|:---------------------------------------------------------------------------------|
| `spring.mail.host`, `username`, `password` | Environment Variables | Credentials for authenticating with the SMTP server.                             |
| `port`                                     | `587`                 | Standard port for a secure connection using **STARTTLS**.                        |
| `mail.smtp.starttls.enable`                | `true`                | Enables TLS encryption for secure transmission of credentials and email content. |

---

### 🔑 Environment Variables

The service relies on the following environment variables (defined in your `.env` or `conf.env` file):

* `SPRING_MAIL_HOST`, `USERNAME`, `PASSWORD`: Credentials for the outgoing SMTP server.
* `SPRING_RABBITMQ_HOST`: The address of the RabbitMQ broker.
