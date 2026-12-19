<div align="center">

# 🏥 Hospital Management System

**A Spring Boot application to manage patient records in a hospital.**

![Java](https://img.shields.io/badge/Java-17+-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.x-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

</div>

---

## 📖 About the Project

The **Hospital Management System** replaces paper registers with a digital database. Hospital staff can **add, view, update and delete patient records** through a REST API backed by MySQL.

The project uses a clean layered architecture (Controller, Service, Repository), so it is easy to understand and extend.

---

## ✨ Features

| Feature | Description |
|---|---|
| ➕ **Add Patient** | Register a new patient |
| 📋 **View Patients** | List all patients or fetch one by ID |
| ✏️ **Update Patient** | Edit an existing patient's details |
| 🗑️ **Delete Patient** | Remove a patient record |
| 💾 **Persistent Storage** | All data is saved in MySQL |

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Language | Java |
| Framework | Spring Boot |
| Data Access | Spring Data JPA (Hibernate) |
| Database | MySQL |
| Build Tool | Maven (Maven Wrapper included) |
| API Testing | Postman |

---

---

## 📂 Project Structure

```
Hospital-Management-System
├── .mvn/wrapper/                 # Maven wrapper files
├── src
│   ├── main
│   │   ├── java/                 # Application source code
│   │   └── resources
│   │       └── application.properties   # DB configuration
│   └── test/                     # Unit tests
├── pom.xml                       # Dependencies
├── mvnw / mvnw.cmd               # Maven wrapper scripts
└── README.md
```

---

## 🚀 Getting Started

### Prerequisites

- ☕ **JDK 17** or higher
- 🐬 **MySQL 8** (running locally)
- 🔧 **Git**
- (Optional) **Postman**

### 1️⃣ Clone the repository

```bash
git clone https://github.com/Tusharsakhare03/Hospital-Management-System.git
cd Hospital-Management-System
```

### 2️⃣ Create the database

```sql
CREATE DATABASE hospital_db;
```

### 3️⃣ Configure the connection

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/hospital_db
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

> ⚠️ **Never commit your real password to GitHub.**

### 4️⃣ Run the application

**Windows:**
```bash
mvnw.cmd spring-boot:run
```

**Mac / Linux / Git Bash:**
```bash
./mvnw spring-boot:run
```

Server starts at **http://localhost:8080** 🎉

---

## 🔌 API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/patients` | Add a new patient |
| `GET` | `/api/patients` | Get all patients |
| `GET` | `/api/patients/{id}` | Get a patient by ID |
| `PUT` | `/api/patients/{id}` | Update a patient |
| `DELETE` | `/api/patients/{id}` | Delete a patient |

### Sample request

`POST /api/patients`

```json
{
  "name": "Rahul Patil",
  "age": 32,
  "gender": "Male",
  "phone": "9876543210",
  "address": "Pune, Maharashtra"
}
```
## ⚠️ Exception Handling

The application handles errors gracefully and returns clear JSON messages instead of server errors.

| Situation | HTTP Status | Example message |
|---|---|---|
| Patient ID not found | `404 Not Found` | `"Patient with id "+ patients.getId() + " not found"` |
| Duplicate ID found | `400 Bad Request` | `"This id: "+ patients.getId()+ " is used already to this person"` |
| RuntimeException | |`Show to proper error message.` |

**Example error response**

{
  "status": 404,
  "message": "Patient not found with id: 5"
}

Exceptions are handled in one central place using `@RestControllerAdvice` ([GlobalExceptionHandler]).

## 👨‍💻 Author

**Tushar Sakhare**
GitHub: [@Tusharsakhare03](https://github.com/Tusharsakhare03)

---

<div align="center">

⭐ If you found this project helpful, please give it a star! ⭐

</div>
