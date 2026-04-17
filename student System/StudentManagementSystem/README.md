# Student Management System (v2 — Production Refactor)

Java Swing + MySQL desktop app with layered architecture, login, pagination, CSV export, and sorting.

## Project Structure

```
src/
├── config/         DBConfig.java          — credential resolution (file → env → default)
├── dao/            DBConnection.java      — JDBC singleton
│                   StudentDAO.java        — all SQL operations
├── exception/      StudentException.java  — typed application exception
├── model/          Student.java           — domain model
├── service/        StudentService.java    — business logic + validation
├── ui/             LoginDialog.java       — admin login
│                   StudentUI.java         — main window
│                   CsvExporter.java       — CSV export
├── db.properties                          — DB credentials (do NOT commit)
└── Main.java                              — entry point
sql/
└── setup.sql                              — schema creation script
```

## Prerequisites

- JDK 11+
- MySQL 8+
- [mysql-connector-j](https://dev.mysql.com/downloads/connector/j/) JAR

## Setup

### 1. Database
```sql
source sql/setup.sql
```

### 2. Credentials
Edit `src/db.properties`:
```properties
db.url=jdbc:mysql://localhost:3306/student_db
db.user=root
db.password=your_password
```
Or set environment variables: `DB_URL`, `DB_USER`, `DB_PASSWORD`.

> **Never commit db.properties** — add it to `.gitignore`.

### 3. Compile
Place the connector JAR in `lib/`, then from the `StudentManagementSystem/` folder:
```cmd
javac -cp "lib\mysql-connector-j-*.jar;src" -d out src\config\*.java src\exception\*.java src\model\*.java src\dao\*.java src\service\*.java src\ui\*.java src\Main.java
```

### 4. Run
```cmd
java -cp "out;lib\mysql-connector-j-*.jar;src" Main
```

## Default Login
| Field    | Value      |
|----------|------------|
| Username | `admin`    |
| Password | `admin123` |

Override via env vars `ADMIN_USER` / `ADMIN_PASSWORD`.

## Features
- Login system with env-var-configurable credentials
- Add / Update / Delete with confirmation dialogs
- Search by ID (exact) or Name (partial)
- Sortable columns (click any header)
- Pagination (10 records per page)
- Export current data to CSV
- Status bar with live feedback
- Alternating row colors, dark header theme
