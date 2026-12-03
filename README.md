# Spring Boot Security with JDBC Authentication

## Project Overview

This project demonstrates how to implement authentication and authorization using **Spring Boot Security with JDBC Authentication** and a MySQL database.

Instead of storing usernames and passwords in Java code, the application retrieves user credentials and roles directly from MySQL.

Passwords are securely stored using BCrypt password hashing.

## Technologies Used

- Java 21
- Spring Boot 4.2.0
- Spring Security
- Spring Data JDBC
- MySQL Database
- Maven
- REST API
- IntelliJ IDEA
- Postman

## Project Features

- JDBC-based user authentication
- MySQL database integration
- BCrypt password encryption and verification
- Role-based authorization
- Admin and User roles
- HTTP Basic Authentication
- Secure REST API endpoints

## Database Structure

The application uses two tables:

### 1. User Table

Stores user login information.

| Column | Description |
|---|---|
| username | User login name |
| password | BCrypt hashed password |
| enabled | Account status |

### 2. Authorities Table

Stores user roles and permissions.

| Column | Description |
|---|---|
| username | Username |
| authority | Assigned user role |

## User Roles

| Username | Role |
|---|---|
| admin | ROLE_ADMIN |
| admin | ROLE_USER |
| user | ROLE_USER |

## API Endpoints

| HTTP Method | Endpoint | Access |
|---|---|---|
| GET | `/` | Public |
| GET | `/admin` | ADMIN |
| GET | `/user` | ADMIN and USER |

## Authentication and Authorization

The application uses Spring Security to authenticate users against MySQL database records.

**Authentication Flow:**

1. User sends login credentials.
2. Spring Security retrieves the username and password from MySQL.
3. BCryptPasswordEncoder verifies the password.
4. User roles are retrieved from the authorities table.
5. Spring Security checks the user's permissions.
6. Access is granted or denied.

## Project Architecture

```text
Client (Postman)
       |
       v
Spring Security
       |
       v
Authentication
       |
       v
JdbcUserDetailsManager
       |
       v
MySQL Database
       |
       +---- user
       |
       +---- authorities
       |
       v
Role-Based Authorization
       |
       v
REST Controller
       |
       v
HTTP Response
```

## Database Configuration

Configure your MySQL database in:

`src/main/resources/application.yml`

Example:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/spring
    username: YOUR_DB_USERNAME
    password: YOUR_DB_PASSWORD
    driver-class-name: com.mysql.cj.jdbc.Driver
```

Replace the placeholders with your own database credentials.

## How to Run the Project

1. Clone the repository.

```bash
git clone https://github.com/sunny-kumar75/SpringBoot-JDBC-Authentication.git
```

2. Open the project in IntelliJ IDEA.

3. Configure MySQL database credentials in `application.yml`.

4. Create the required database tables.

5. Insert users and their roles with BCrypt-hashed passwords.

6. Run the Spring Boot application.

```bash
./mvnw spring-boot:run
```

7. Test the REST APIs using Postman.

## Testing with Postman

Use HTTP Basic Authentication.

Example:

```text
Method: GET
URL: http://localhost:8080/admin

Authorization Type: Basic Auth
Username: admin
Password: Your configured password
```

Expected response:

```text
Welcome Admin :)
```

## Authorization Results

| User | Endpoint | Expected Result |
|---|---|---|
| admin | `/admin` | 200 OK |
| admin | `/user` | 200 OK |
| user | `/admin` | 403 Forbidden |
| user | `/user` | 200 OK |

## Learning Outcomes

- Understanding Spring Security architecture
- Implementing JDBC Authentication
- Configuring BCryptPasswordEncoder
- Understanding Authentication and Authorization
- Implementing role-based access control
- Connecting Spring Boot with MySQL
- Testing secured REST APIs using Postman

