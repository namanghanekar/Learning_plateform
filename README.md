📚 Online Learning Platform – Backend (LMS)

A secure and scalable Learning Management System (LMS) Backend built using Spring Boot, Spring Security, JWT, JPA, and MySQL.

This backend provides REST APIs for:

User Authentication (JWT based)

Role-based Authorization (STUDENT / INSTRUCTOR)

Course Management

Enrollment System

Quiz & Progress Tracking

Dashboard & Leaderboard APIs

Swagger API Documentation

🚀 Tech Stack

Java 21

Spring Boot 3.3.5

Spring Security

JWT (JSON Web Token)

Spring Data JPA

Hibernate

MySQL

Swagger / OpenAPI

Maven

Lombok

📂 Project Structure
com.example.learning_plateform
│
├── config          → Swagger & CORS configuration
├── controller      → REST Controllers
├── dto             → Request/Response DTOs
├── exception       → Global Exception Handling
├── model           → JPA Entities
├── repository      → JPA Repositories
├── security        → JWT + Security Config
├── service         → Business Logic Layer
└── LearningPlateformApplication.java
🔐 Authentication & Authorization

This project uses:

JWT Token Authentication

Role-Based Access Control

Roles:

STUDENT

INSTRUCTOR

Flow:

Register

Login

Receive JWT token

Authorize using:

Bearer <your_token>
📌 API Endpoints Overview
🔑 Authentication
Method	Endpoint	Description
POST	/api/auth/register	Register user
POST	/api/auth/login	Login and get JWT
👨‍🏫 Instructor APIs
Method	Endpoint	Description
POST	/api/instructor/courses	Create course
GET	/api/instructor/courses	Get instructor courses
🎓 Student APIs
Method	Endpoint	Description
POST	/api/student/enroll/{courseId}	Enroll in course
GET	/api/student/my-courses	Get enrolled courses
PUT	/api/student/progress/{enrollmentId}	Update progress
📝 Quiz APIs
Method	Endpoint	Description
POST	/api/student/quiz/submit	Submit quiz
📊 Dashboard & Leaderboard
Method	Endpoint	Description
GET	/api/dashboard	User dashboard
GET	/api/leaderboard	Top performers
🧪 Swagger Documentation

After running the application:

http://localhost:8080/swagger-ui/index.html

Use the 🔒 Authorize button to test secured APIs.

⚙️ Setup & Installation
1️⃣ Clone Repository
git clone https://github.com/your-username/learning-platform-backend.git
2️⃣ Configure Database

Update application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/lms_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
3️⃣ Run Application

Using Maven:

mvn spring-boot:run

Or run from IDE.

Server will start at:

http://localhost:8080
🛡 Security Features

Stateless Authentication

Password Encryption (BCrypt)

JWT Validation Filter

Role-Based Endpoint Protection

Global Exception Handling

📈 Features Implemented

✅ User Registration & Login

✅ JWT Authentication

✅ Role-Based Access Control

✅ Course Creation (Instructor)

✅ Course Enrollment (Student)

✅ Progress Tracking

✅ Quiz Submission

✅ Leaderboard

✅ Swagger Integration

🧠 Architecture

This project follows:

Layered Architecture

DTO Pattern

Repository Pattern

Service Layer Abstraction

Global Exception Handling

Clean Separation of Concerns

🔮 Future Improvements

File Upload (Course Content)

Video Streaming Integration

Payment Gateway Integration

Email Notifications

Frontend (React / Angular)

Docker Deployment

CI/CD Pipeline

👨‍💻 Author

Sreyansh Ghanekar

Backend Developer
Java | Spring Boot | Security | REST APIs

📜 License

This project is for learning and educational purposes.

⭐ If you like this project

Give it a star ⭐ on GitHub!
