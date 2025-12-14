# 🍬 Sweet Shop Management System

## 📌 Project Overview
The Sweet Shop Management System is a full-stack web application designed to manage sweets inventory, user purchases, and order history.

It supports role-based access:
- **Admin** manages sweets inventory
- **Users** can browse and purchase sweets

This project demonstrates practical usage of **Java, Spring Boot, REST APIs, MySQL, HTML, CSS, JavaScript, and Bootstrap**, following real-world development practices.

---

## 🎯 Features

### 👤 User
- User Registration & Login
- View available sweets
- Buy sweets
- Automatic quantity update
- View personal order history

### 👑 Admin
- Admin Login
- Add new sweets
- Update existing sweets
- Delete sweets
- Inventory management (CRUD)
- No access to buying or order history

---

## 🛠 Tech Stack

### Backend
- Java
- Spring Boot
- Spring Data JPA
- RESTful APIs
- MySQL
- Maven

### Frontend
- HTML5
- CSS3
- JavaScript (Vanilla JS)
- Bootstrap 5

### Tools
- Eclipse IDE (Backend)
- VS Code (Frontend)
- Postman (API Testing)
- Git & GitHub (Version Control)

---

## 🧱 Project Architecture

### Backend (Spring Boot)
- Controller Layer
- Service / Business Logic
- Repository Layer
- Entity Models
- REST APIs

### Frontend
- `auth.html` – Login & Register
- `dashboard.html` – Admin/User Dashboard
- `script.js`
- `style.css`

---

## 📁 Project Structure

sweet-shop-management/
├── backend/
├── frontend/
├── README.md
└── .gitignore


---

## ⚙️ Setup & Run Instructions

### 🔹 Backend Setup
1. Clone the repository:


git clone https://github.com/your-username/sweet-shop-management.git


2. Open backend project in **Eclipse**

3. Configure `application.properties`:


spring.datasource.url=jdbc:mysql://localhost:3306/sweetshop
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update


4. Run the application:


Right Click → Run As → Spring Boot App


Backend runs at:


http://localhost:8080


---

### 🔹 Frontend Setup
1. Open `frontend` folder in **VS Code**
2. Open `auth.html` using Live Server or browser
3. Ensure backend is running

---

## 🔐 Default Admin Credentials
- **Username:** admin  
- **Password:** admin123  
- **Role:** ADMIN
## 📸 Application Screenshots

### Login Page
![Login](screenshots/login.png)

### User Dashboard
![User Dashboard](screenshots/user-dashboard.png)

### Admin Dashboard
![Admin Dashboard](screenshots/admin-dashboard.png)


