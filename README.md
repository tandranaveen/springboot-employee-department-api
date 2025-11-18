# 🏢 Employee–Department REST API (Spring Boot + Hibernate + Oracle)

This is a simple **REST API** built using **Spring Boot**, **Spring Data JPA**, **Hibernate**, and **Oracle Database**.  
It provides CRUD operations, sorting, filtering, patch updates, and relational mapping between **Employees** and **Departments**.

---

## ✨ Features

### 🏛 Department API
- Add new department  
- Get department by ID  
- Update department  
- Patch update (specific fields only)  
- Delete department  
- List all departments  

### 👨‍💼 Employee API
- Add new employee  
- Get employee by ID  
- Update employee  
- Patch update  
- Delete employee  
- Get all employees  
- Filter employees by department ID  
- Sort employee data (name, salary, job title, etc.)  
- Multi-field sorting support  

---

## 📌 API Endpoints

### 🏛 Department Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST    | `/departments` | Add department |
| GET     | `/departments/{id}` | Get by ID |
| PUT     | `/departments/{id}` | Update |
| PATCH   | `/departments/{id}` | Patch update |
| DELETE  | `/departments/{id}` | Delete |
| GET     | `/departments` | List all |

### 👨‍💼 Employee Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/employees` | Add employee |
| GET | `/employees/{id}` | Get employee by ID |
| PUT | `/employees/{id}` | Update employee |
| PATCH | `/employees/{id}` | Patch update |
| DELETE | `/employees/{id}` | Delete employee |
| GET | `/employees` | List all |
| GET | `/employees?deptId=3` | Filter by department |
| GET | `/employees?sortBy=name:asc` | Sort employees |
| GET | `/employees?sortBy=name:asc,salary:desc` | Multi-sort |

---
📌 The database SQL script is available in: database-tables.sql


## 🗄 Oracle Database Configuration

Add this to your **application.properties**:

```properties
spring.datasource.url=jdbc:oracle:thin:@//HOST:1521/ORCL
spring.datasource.username=USERNAME
spring.datasource.password=PASSWORD
spring.datasource.driver-class-name=oracle.jdbc.OracleDriver

spring.jpa.show-sql=true
