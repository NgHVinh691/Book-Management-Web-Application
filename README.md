# 📚 Book Management System - QA & Testing Focus

## 🎯 Project Overview
This is a Book Store Management Web Application built with **Java Spring Boot**. 
While it includes core backend and frontend features, this repository specifically highlights the **Quality Assurance (QA) and Software Testing** processes implemented to ensure system stability, security, and a seamless user experience.

## 🛠️ Tech Stack & Testing Tools
* **Backend:** Java 21, Spring Boot, Spring Security, Spring Data JPA.
* **Frontend:** Thymeleaf, HTML/CSS, Bootstrap.
* **Database:** MySQL.
* **Testing Frameworks/Tools:** JUnit 5, Mockito, Postman, MySQL Workbench.

---

## 🧪 Testing Scope & Strategies

In this project, I acted as both Developer and QA Tester, performing end-to-end testing from the UI layer down to the database. Below are the key testing methodologies applied:

### 1. Manual & Functional Testing
Executed black-box testing on core business flows:
* **User Authentication:** Rigorously tested login success/failure scenarios, password recovery, and password encryption (Bcrypt).
* **Role-based Access Control (RBAC):** Verified strict authorization between `ADMIN` (manage books, categories, users) and `USER` (browse, add to cart). Tested Unauthorized Access (403 Error) scenarios by attempting to bypass URL restrictions.
* **Shopping Cart & Checkout Flow:** Tested adding items, updating quantities, and simulating the checkout process.

### 2. Database & Data Integrity Testing
Utilized **MySQL Workbench** to execute SQL queries for backend validation:
* Verified **Data Consistency** after performing CRUD operations on the frontend.
* Validated Foreign Key constraints between `Users`, `Roles`, `Books`, and `Categories` tables.
* Ensured ACID properties were maintained for order data and book inventory updates.

### 3. Unit & Integration Testing
* Wrote test scripts using **JUnit 5** and `@SpringBootTest` to validate business logic at the Service layer.
* Implemented Mocking techniques to ensure components functioned correctly in isolation before integration.

### 4. UI & Validation Testing
* Conducted responsive testing across various screen sizes for Thymeleaf views.
* Performed **Form Validation Testing**: Checked mandatory fields, invalid email formats, negative book quantities, and SQL injection prevention.

---

## 🚀 How to Run
1. Clone this repository: `git clone https://github.com/NgHVinh691/Book-Management-Web-Application.git`
2. Create a MySQL database named `bookstore_db`.
3. Update your MySQL username and password in `src/main/resources/application.properties`.
4. Run the application via `BookstoreApplication.java` or use the command `mvn spring-boot:run`.
5. Access the application at: `http://localhost:8080`
