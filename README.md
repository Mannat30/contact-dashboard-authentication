# Spring Security Contact Dashboard

## 📌 Overview

This project demonstrates **Login Authentication and Role-Based Access Control (RBAC)** using Spring Security.

Only authenticated users with the **ADMIN** role can access the contacts dashboard and view contact details.

---

## 🚀 Features

* Spring Boot Application
* Spring Security Authentication
* Role-Based Authorization (ADMIN)
* Secure Login Page
* Contacts Dashboard
* Logout Functionality
* MySQL Database Integration
* REST API for Contact Data

---

## 🛠️ Technologies Used

* Java 17
* Spring Boot
* Spring Security
* Spring Data JPA
* MySQL
* Thymeleaf
* Maven

---

## 📂 Project Structure

src/main/java

├── config

│ └── SecurityConfig.java

├── controller

│ ├── ContactController.java

│ └── DashboardController.java

├── entity

│ └── Contact.java

├── repository

│ └── ContactRepository.java

└── TaskApplication.java

src/main/resources

├── templates

│ └── dashboard.html

└── application.yaml

---

## 🔐 Login Credentials

Username: admin

Password: admin123

---

## ⚙️ Database Configuration

Update the database credentials according to your local MySQL setup:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/contactdb
    username: YOUR_DB_USERNAME
    password: YOUR_DB_PASSWORD
```

Create the database before running the application:

```sql
CREATE DATABASE contactdb;
```

## ▶️ Run the Application

Clone the repository:

```bash
git clone <repository-url>
```

Navigate to the project directory:

```bash
cd spring-security-contact-dashboard
```

Run the application:

```bash
mvn spring-boot:run
```

Open:

```text
http://localhost:8080/login
```

## 📸 Screenshots

### Login Page

(Add Screenshot Here)

### Admin Dashboard

(Add Screenshot Here)

### Logout Page

(Add Screenshot Here)

## 🎯 Learning Outcomes

* Implemented authentication using Spring Security.
* Configured role-based access control.
* Secured REST endpoints.
* Integrated Spring Boot with MySQL.
* Built a protected admin dashboard.

## 👩‍💻 Author

Jannat
