# Employee Management System

## Project Overview

The **Employee Management System** is a web-based application developed using Java Spring Boot to simplify and manage employee-related activities in an organization.

The application provides separate login access for Admin, HR, and Employees. Each role has different permissions and functionalities to manage employee information, departments, attendance, leaves, and salary details.

## Technologies Used

- **Backend:** Java, Spring Boot, Spring MVC
- **Frontend:** HTML, CSS, Thymeleaf
- **Database:** MySQL
- **ORM:** Spring Data JPA, Hibernate
- **Security:** BCrypt Password Encoder
- **Build Tool:** Maven
- **IDE:** Spring Tool Suite (STS)
- **API Testing:** Postman (if applicable)

## Main Features

### 1. Admin Module

- Admin Login
- Admin Dashboard
- Manage overall system activities
- View HR details
- Manage administrative access

### 2. HR Module

- HR Login and Dashboard
- Add, view, update, and manage employees
- Manage departments
- Mark and manage employee attendance
- Approve or reject attendance
- View and manage leave requests
- Approve or reject leave requests
- Manage employee salary details
- Manage HR and Admin records

### 3. Employee Module

- Employee Login
- Employee Dashboard
- View personal profile
- View attendance details
- View leave details and approval status
- View salary details
- Download salary slip in PDF format
- Apply for leave

## Application Screenshots

### 1. Home Page
![Home Page](Employee_Management_System/homepage.png)

### 2. Admin Login
![Admin Login](Employee_Management_System/adminLogin.png)

### 3. Admin Dashboard
![Admin Dashboard](Employee_Management_System/adminDashbord.png)

### 4. HR Login
![HR Login](Employee_Management_System/hrLogin.png)

### 5. HR Dashboard
![HR Dashboard](Employee_Management_System/hrDashbord.png)

### 6. Employee Login
![Employee Login](Employee_Management_System/employeeLogin.png)

### 7. Employee Dashboard
![Employee Dashboard](Employee_Management_System/employeeDashbord.png)

## Project Setup

Follow these steps to run the project locally.

**Step 1: Clone the Repository**

```bash
git clone https://github.com/bhoomika281b-bit/Employee_Management_System.git
```

**Step 2: Open the Project**

- Open Spring Tool Suite (STS).
- Select File → Import → Existing Maven Projects.
- Select the downloaded project folder.
- Click Finish.

**Step 3: Create MySQL Database**

```sql
CREATE DATABASE rc_mvc_employee_management;
```

**Step 4: Configure Database**

Open `src/main/resources/application.properties` and configure your MySQL credentials.

```properties
spring.application.name=Employee_Management_System

spring.datasource.url=jdbc:mysql://localhost:3306/rc_mvc_employee_management
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

spring.mvc.view.suffix=.html
spring.mvc.view.prefix=classpath:/templates/
```

Set the `DB_PASSWORD` environment variable to your own MySQL password.

**Step 5: Run the Application**

- Update the Maven project.
- Run the main Spring Boot application class.
- Open your browser and visit:

```text
http://localhost:8080
```

## Project Structure

```text
Employee_Management_System/
├── README.md
├── homepage.png
├── adminLogin.png
├── adminDashbord.png
├── hrLogin.png
├── hrDashbord.png
├── employeeLogin.png
└── employeeDashbord.png
```

## User Roles

| Role | Access |
|---|---|
| Admin | Administrative dashboard and system access |
| HR | Employee, department, attendance, leave and salary management |
| Employee | Personal profile, attendance, leave and salary details |

## Project Objective

The main objective of this project is to reduce manual HR activities, improve employee data management, and provide a centralized platform for managing organizational information.

## Developed By

**Bhoomika**

GitHub: [Employee Management System](https://github.com/bhoomika281b-bit/Employee_Management_System)

---

If you find this project useful, feel free to explore the repository!
