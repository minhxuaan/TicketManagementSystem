# Ticket Management System

A web-based application for managing movie ticket booking using **Java (JSP/Servlet)**, **NetBeans**, and **MySQL**.  
This system allows users to browse movies, select showtimes, choose seats, book tickets, and manage their profiles.

---

## Features
✔ User & Admin Login  
✔ View Movies & Showtimes  
✔ Seat Selection & Ticket Booking  
✔ Manage Tickets  
✔ User Profile & SignOut  
✔ Admin Ticket Management  

---

## 🛠️ Technologies Used
| Category | Technology |
|----------|------------|
| Backend | Java (JSP, Servlet) |
| Frontend | HTML, CSS, JSP |
| Database | MySQL |
| IDE | NetBeans |
| Server | Apache Tomcat |
| Version Control | Git & GitHub |

---

##  Database Setup

###  Step 1: Create database
```sql
CREATE DATABASE BanVe;
📥 Step 2: Import SQL file
File location:
/database/ticket_system.sql
Import using MySQL Workbench.

How to Run Project
1️⃣ Open in NetBeans
➡ File → Open Project → chọn TicketManagementSystem

2️⃣ Set up Database Connection
Mở file DBConnect.java hoặc dbconfig.properties và cập nhật:

String url = "jdbc:mysql://localhost:3306/ticket_system";
String user = "root";
String password = "your_password";
3️⃣ Run with Apache Tomcat
Right-click project → Run

Truy cập trình duyệt:
👉 http://localhost:8080/TicketManagementSystem

📂 Folder Structure

Ticket-Management-System/
 ├── src/
 ├── web/
 ├── database/
 │   └── ticket_system.sql
 ├── README.md
 ├── .gitignore
 └── pom.xml / build.xml


## 📢 Sau khi tạo xong README.md, nhớ commit lên Git:

```bash
git add README.md
git commit -m "Add project documentation (README.md)"
git push

---

## 🔐 Default Login Accounts

### 👤 Admin Account
| Role  | Username | 
|--------|----------|
| Admin  | admin    

### 👥 Sample User Account
| Role | Username | 
|------|----------|
| User | user01   | 

>Admin account is included in the database.  
You can find the password in the insert statement inside `connect/TestHash.java`
---
