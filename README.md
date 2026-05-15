# 📚 Student Management System — Java + JDBC + MySQL

> A beginner-friendly, real-world Java project demonstrating JDBC, OOP, DAO Design Pattern, and MySQL integration. Built for placement portfolios.

---

## 🖥️ Sample Output

```
╔══════════════════════════════════════════╗
║   STUDENT MANAGEMENT SYSTEM (Java JDBC)  ║
╚══════════════════════════════════════════╝

🔑 Enter username: admin
🔑 Enter password: admin123
✅ Login successful! Welcome, admin!

┌─────────────────────────────────────┐
│         📚 MAIN MENU                │
├─────────────────────────────────────┤
│  1. ➕ Add Student                  │
│  2. 📋 View All Students            │
│  3. 🔍 Search by ID                 │
│  4. 🔎 Search by Name               │
│  5. ✏️  Update Student               │
│  6. 🗑️  Delete Student               │
│  7. 📊 Sort by Marks                │
│  8. 🔢 Count Students               │
│  0. 🚪 Exit                         │
└─────────────────────────────────────┘
```

---

## 🛠️ Tech Stack

| Technology | Usage |
|---|---|
| Core Java | Application logic, OOP |
| JDBC | Database connectivity |
| MySQL | Data storage |
| PreparedStatement | SQL injection prevention |
| DAO Pattern | Separation of concerns |
| Collections (ArrayList) | Storing query results |

---

## 📁 Project Structure

```
StudentManagementSystem/
├── database_setup.sql          ← Run this first in MySQL
└── src/
    ├── model/
    │   └── Student.java         ← Student data model (OOP/Encapsulation)
    ├── dao/
    │   └── StudentDAO.java      ← Interface (contract for DB operations)
    ├── daoimpl/
    │   └── StudentDAOImpl.java  ← Actual JDBC + SQL implementation
    ├── util/
    │   └── DBConnection.java    ← DB connection manager
    ├── service/
    │   └── StudentService.java  ← Business logic + input validation
    └── main/
        └── Main.java            ← Entry point + console menu UI
```

---

## ⚙️ Setup Instructions

### Step 1 — MySQL Setup

1. Open MySQL Workbench or MySQL CLI
2. Run the entire `database_setup.sql` file
3. This creates the database, tables, and sample data

```sql
SOURCE /path/to/database_setup.sql;
-- OR copy-paste the file contents into MySQL Workbench and run
```

### Step 2 — Download MySQL JDBC Driver

1. Go to: https://dev.mysql.com/downloads/connector/j/
2. Download `mysql-connector-j-X.X.X.jar`
3. Add to your project (see Step 3 below)

### Step 3 — IntelliJ IDEA Setup

1. Open IntelliJ → `File > New > Project from Existing Sources`
2. Select the `StudentManagementSystem` folder
3. Right-click project → `Open Module Settings (F4)`
4. Go to `Dependencies` tab → click `+` → `JARs or directories`
5. Select the `mysql-connector-j.jar` file → Apply → OK
6. Mark `src/` as **Sources Root** (right-click → Mark Directory As)

### Step 4 — Update DB Credentials

Open `src/util/DBConnection.java` and update:

```java
private static final String URL      = "jdbc:mysql://localhost:3306/student_db";
private static final String USERNAME = "root";     // ← your MySQL username
private static final String PASSWORD = "root";     // ← your MySQL password
```

### Step 5 — Run the Project

Run `src/main/Main.java`

**Default Login:** username: `admin` | password: `admin123`

---

## 🌟 Features

| Feature | Description |
|---|---|
| ➕ Add Student | Insert new student with validation |
| 📋 View All | Display all students in table format |
| 🔍 Search by ID | Find exact student by primary key |
| 🔎 Search by Name | Partial name search using SQL LIKE |
| ✏️ Update | Edit all student fields by ID |
| 🗑️ Delete | Remove student (with confirmation prompt) |
| 📊 Sort by Marks | Ranked list (highest marks first) |
| 🔢 Count | Total student count via SQL COUNT(*) |
| 🔐 Admin Login | Secure login with 3-attempt lockout |

---

## ❗ Common Errors & Fixes

| Error | Cause | Fix |
|---|---|---|
| `ClassNotFoundException: com.mysql.cj.jdbc.Driver` | JAR not added | Add mysql-connector.jar to classpath |
| `Access denied for user 'root'` | Wrong credentials | Update DBConnection.java |
| `Unknown database 'student_db'` | SQL not run | Run database_setup.sql first |
| `Communications link failure` | MySQL not running | Start MySQL service |
| `Duplicate entry for key 'email'` | Email already exists | Use a unique email |

---

