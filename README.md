# Employee Management System (EMS)

## Overview
The Employee Management System is a Java Servlet + JSP based web application that allows administrators to manage employee records. It demonstrates core web development concepts including CRUD operations, email notifications, pagination, and sorting.

## Features
- **CRUD Operations**: Add, update, delete employee records.
- **Email Notifications**: Sends an email when an employee record is created or updated.
- **Pagination**: Displays employees in pages (5 per page).
- **Sorting**: Sort employee list by name, department, salary, or role.
- **Authentication (optional)**: Login system for admin and employees.
- **Error Handling**: Redirects to error page on failures.

## Technologies Used
- Java Servlets (Tomcat 9)
- JSP + JSTL
- MySQL Database
- Eclipse IDE
- JavaMail API for email notifications

## Setup Instructions
1. Clone or import the project into Eclipse.
2. Configure Apache Tomcat 9 in Eclipse.
3. Create a MySQL database and import the schema:
   ```sql
   CREATE DATABASE ems;
   USE ems;
   CREATE TABLE employees (id INT AUTO_INCREMENT PRIMARY KEY, Name_ VARCHAR(100) NOT NULL, department VARCHAR(100), salary DECIMAL(10,2), email VARCHAR(100) UNIQUE, role_ ENUM('Employee','Admin') NOT NULL , username VARCHAR(50) UNIQUE NOT NULL, password_ VARCHAR(100) NOT NULL);
4. Update DBUtil.java with your database URL, username, and password.
5. Configure email in EmailServlet using Gmail app password or SMTP credentials.
6. Run the project in Eclipse -> Run on Server.
7. Access the app at: http://localhost:8080/EmployeeManagementSystem/pagination. (or 8081)

## Database Import
Run:
mysql -u root -p < docs/ems.sql

## Usage
* Admin Dashboard: View employees with pagination and sorting.
* Sorting: Click column headers to toggle ascending/descending order.
* Pagination: Navigate using Previous/Next links.
* CRUD Flow: Add/update/delete employees → Email notification → Redirect back to paginated list.

## Security Notes
- Do not commit real credentials to source control.
- Use environment variables for SMTP and DB passwords.
- Hash passwords (e.g., BCrypt) before storing in the database.

## Screenshots
### Login Page
![Login Page](docs/login.png)

### Admin Dashboard
![Admin Dashboard](docs/admin-dashboard.png)

### Email Notification
![Email Notification](docs/EmailNotif.png)

Author
Soumili Roy BCA 6th semester, THA. 
Project created as a learning and demonstration application.