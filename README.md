# Employee Payroll Management System

A Spring-based Java application for managing employee payroll records with full CRUD operations using Hibernate ORM and MySQL database.

## 📋 Table of Contents
- [Overview](#overview)
- [Features](#features)
- [Technology Stack](#technology-stack)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Installation & Setup](#installation--setup)
- [Configuration](#configuration)
- [Running the Application](#running-the-application)
- [Database Schema](#database-schema)
- [Usage](#usage)

## 🎯 Overview

This Employee Payroll Management System is a console-based Java application that demonstrates enterprise-level application development using Spring Framework, Hibernate ORM, and MySQL. The application provides complete CRUD (Create, Read, Update, Delete) functionality for managing employee records including personal information, job details, and salary information.

## ✨ Features

- ✅ **Create** new employee records
- 📖 **Read** employee information (by ID, by department, or all employees)
- ✏️ **Update** existing employee details
- 🗑️ **Delete** employee records
- 🔍 Query employees by department
- 💾 Persistent storage using MySQL database
- 🔄 Automatic schema generation with Hibernate
- 🏗️ Layered architecture (DAO, Service, Controller)
- 🔌 Dependency Injection using Spring
- 📊 Connection pooling with Apache Commons DBCP2

## 🛠️ Technology Stack

| Component | Technology | Version |
|-----------|-----------|---------|
| Language | Java | 11 |
| Framework | Spring Framework | 5.3.30 |
| ORM | Hibernate | 5.6.15.Final |
| Database | MySQL | 8.0+ |
| Build Tool | Maven | 3.x |
| Connection Pooling | Apache Commons DBCP2 | 2.9.0 |
| Database Driver | MySQL Connector/J | 8.0.33 |

## 📁 Project Structure

```
Employee Payroll/
│
├── src/
│   ├── main/
│   │   ├── java/com/payroll/
│   │   │   ├── Main.java                    # Application entry point
│   │   │   ├── config/
│   │   │   │   ├── AppConfig.java           # Spring configuration
│   │   │   │   ├── WebAppInitializer.java   # Web app initializer
│   │   │   │   └── WebConfig.java           # Web configuration
│   │   │   ├── controller/
│   │   │   │   └── EmployeeController.java  # REST controller
│   │   │   ├── dao/
│   │   │   │   ├── EmployeeDAO.java         # DAO interface
│   │   │   │   └── EmployeeDAOImpl.java     # DAO implementation
│   │   │   ├── entity/
│   │   │   │   └── Employee.java            # Employee entity
│   │   │   └── service/
│   │   │       ├── EmployeeService.java     # Service interface
│   │   │       └── EmployeeServiceImpl.java # Service implementation
│   │   ├── resources/
│   │   │   └── application.properties       # App configuration
│   │   └── webapp/
│   │       ├── index.html
│   │       └── WEB-INF/
│   │           └── web.xml
│
├── database-setup.sql                        # Database initialization script
├── pom.xml                                   # Maven configuration
└── README.md                                 # This file
```

## 📋 Prerequisites

Before running this application, ensure you have the following installed:

- **Java Development Kit (JDK) 11** or higher
- **Apache Maven 3.x**
- **MySQL Server 8.0+**
- **Git** (for cloning the repository)

## 🚀 Installation & Setup

### 1. Clone the Repository

```bash
git clone <repository-url>
cd "Employee Payroll"
```

### 2. Set Up MySQL Database

1. Start your MySQL server
2. Open MySQL command line or MySQL Workbench
3. Run the database setup script:

```bash
mysql -u root -p < database-setup.sql
```

Or manually execute:

```sql
CREATE DATABASE IF NOT EXISTS employee_payroll_db;
USE employee_payroll_db;
```

### 3. Configure Database Connection

Edit `src/main/resources/application.properties` and update the database credentials:

```properties
db.driver=com.mysql.cj.jdbc.Driver
db.url=jdbc:mysql://localhost:3306/employee_payroll_db?useSSL=false&serverTimezone=UTC
db.username=root
db.password=your_password
```

⚠️ **Important**: Replace `your_password` with your actual MySQL root password.

### 4. Build the Project

```bash
mvn clean install
```

## ⚙️ Configuration

### Application Properties

The `application.properties` file contains the following configurations:

**Database Configuration:**
- `db.driver`: JDBC driver class name
- `db.url`: Database connection URL
- `db.username`: Database username
- `db.password`: Database password

**Hibernate Configuration:**
- `hibernate.dialect`: Database dialect (MySQL8Dialect)
- `hibernate.show_sql`: Show SQL queries in console (true)
- `hibernate.format_sql`: Format SQL queries (true)
- `hibernate.hbm2ddl.auto`: Schema generation strategy (update)

## ▶️ Running the Application

### Using Maven

```bash
mvn exec:java -Dexec.mainClass="com.payroll.Main"
```

### Using IDE

1. Import the project as a Maven project
2. Navigate to `src/main/java/com/payroll/Main.java`
3. Right-click and select "Run"

### Expected Output

The application will execute a series of CRUD operations and display:
- Created employee records
- All employees list
- Employee retrieved by ID
- Employees filtered by department
- Updated employee information
- Remaining employees after deletion

## 🗃️ Database Schema

### Employee Table

| Column | Type | Constraints |
|--------|------|-------------|
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT |
| first_name | VARCHAR(50) | NOT NULL |
| last_name | VARCHAR(50) | NOT NULL |
| email | VARCHAR(100) | NOT NULL, UNIQUE |
| phone_number | VARCHAR(20) | - |
| hire_date | DATE | NOT NULL |
| job_title | VARCHAR(50) | NOT NULL |
| salary | DECIMAL(10,2) | NOT NULL |
| department | VARCHAR(50) | - |

**Indexes:**
- Primary key on `id`
- Unique index on `email`
- Index on `department`

## 💡 Usage

### Employee Entity

The `Employee` entity represents an employee record with the following attributes:

```java
Employee employee = new Employee(
    "John",                          // firstName
    "Doe",                           // lastName
    "john.doe@company.com",          // email
    "123-456-7890",                  // phoneNumber
    LocalDate.of(2023, 1, 15),      // hireDate
    "Software Engineer",             // jobTitle
    new BigDecimal("75000.00"),     // salary
    "IT"                             // department
);
```

## 🔧 API Operations

### EmployeeService Methods

```java
// Create a new employee
Employee createEmployee(Employee employee)

// Retrieve an employee by ID
Employee getEmployeeById(Long id)

// Retrieve all employees
List<Employee> getAllEmployees()

// Retrieve employees by department
List<Employee> getEmployeesByDepartment(String department)

// Update an existing employee
void updateEmployee(Employee employee)

// Delete an employee by ID
void deleteEmployee(Long id)
```

### Example Usage

```java
// Get the service bean
EmployeeService employeeService = context.getBean(EmployeeService.class);

// Create
Employee emp = new Employee(...);
employeeService.createEmployee(emp);

// Read
Employee found = employeeService.getEmployeeById(1L);
List<Employee> all = employeeService.getAllEmployees();
List<Employee> itDept = employeeService.getEmployeesByDepartment("IT");

// Update
found.setSalary(new BigDecimal("85000.00"));
employeeService.updateEmployee(found);

// Delete
employeeService.deleteEmployee(1L);
```

## 🏗️ Architecture

The application follows a **3-tier architecture**:

1. **Presentation Layer** (Controller)
   - `EmployeeController`: Handles HTTP requests (if web endpoints are enabled)

2. **Business Logic Layer** (Service)
   - `EmployeeService`: Defines business operations
   - `EmployeeServiceImpl`: Implements business logic

3. **Data Access Layer** (DAO)
   - `EmployeeDAO`: Defines data access operations
   - `EmployeeDAOImpl`: Implements database operations using Hibernate

