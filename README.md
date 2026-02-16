📌 CrudOperationSpring – Spring Boot CRUD REST API
📖 Project Description

CrudOperationSpring is a Spring Boot REST API project that performs complete CRUD (Create, Read, Update, Delete) operations using:

✅ Spring Boot

✅ Spring Data JPA

✅ MySQL Database

✅ REST API Architecture

✅ Maven

This project demonstrates how to build a RESTful web service using layered architecture (Controller → Service → Repository → Database).

🛠️ Technologies Used

Java 17

Spring Boot 3.2.5

Spring Data JPA

MySQL

Maven

Postman (for API testing)

🏗️ Project Architecture
com.example.demo
│
├── Controller
│     └── EmployeeController.java
│
├── Service
│     ├── EmployeeService.java
│     └── EmployeeServiceImplementation.java
│
├── Repository
│     └── EmployeeRepository.java
│
├── Entity
│     └── Employee.java
│
└── CrudOperationSpringApplication.java

📂 Database Configuration

Configure application.properties:
spring.datasource.url=jdbc:mysql://localhost:3306/your_database_name
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect

server.port=8080


📌 API Endpoints

Base URL:
http://localhost:8080/emp
🔹 1️⃣ Create Employee

Method: POST
URL:
/emp/postemp
Request Body (JSON):

{
  "name": "Manjunath",
  "password": "123456",
  "salary": 50000
}

🔹 2️⃣ Get All Employees

Method: GET

/emp/getemp

🔹 3️⃣ Get Employee By ID

Method: GET

/emp/getemp/{id}


Example:

/emp/getemp/1

🔹 4️⃣ Update Employee

Method: PUT

/emp/updateemp


Request Body (JSON):

{
  "id": 1,
  "name": "Updated Name",
  "password": "654321",
  "salary": 60000
}
🔹 5️⃣ Delete Employee

Method: DELETE

/emp/deleteemp/{id}


Example:

/emp/deleteemp/1
▶️ How to Run the Project

1, Clone the repository:

git clone https://github.com/your-username/CrudOperationSpring.git


2. Open in IDE (Eclipse / IntelliJ)

3. Configure MySQL database

4. Update application.properties

5. Run:

6. CrudOperationSpringApplication.java


Test APIs using Postman
🎯 Features

✔ RESTful API Design
✔ Layered Architecture
✔ Database Integration
✔ JSON Request & Response
✔ Exception Handling
✔ Clean and Structured Code

📌 Future Improvements

Add Validation

Add Exception Handling (GlobalExceptionHandler)

Add Swagger Documentation

Add Security (Spring Security + JWT)
