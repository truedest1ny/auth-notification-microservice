CREATE TABLE IF NOT EXISTS roles (

    id BIGSERIAL PRIMARY KEY,
    enum_value VARCHAR(63) UNIQUE NOT NULL

);

CREATE TABLE IF NOT EXISTS users (

	id BIGSERIAL PRIMARY KEY,
	first_name VARCHAR(255),
	last_name VARCHAR(255),
	email VARCHAR(255),
	login VARCHAR(255) NOT NULL,
	password VARCHAR(255) NOT NULL,
	role_id BIGINT NOT NULL REFERENCES roles

);

INSERT INTO roles (enum_value) VALUES
        ('ADMIN'),
        ('USER');

--Users:
--1. Login - admin, password - admin;
--2. Login - user, password - user.
INSERT INTO users (first_name, email, login, password, role_id) VALUES
        ('Admin', 'admin@auth.com', 'admin', '$2a$10$IKZUrWU87GI0MXW1POIQYelWn.Ez8XCDIFMv2QR7Zwz8iu2eNcnH2', 1),
        ('User', 'user@auth.com', 'user', '$2a$10$xyeTIlDpyGxqOKCp8YjxWubjIvngDrAAnCh6.gUVHtMaqeTumrGfC', 2);



