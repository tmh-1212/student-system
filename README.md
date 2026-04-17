# 🎓 Student Management System (Admin Panel)

A desktop-based **Student Management System** built with **Java Swing** and **MySQL**, featuring an **Admin Login System**, full CRUD operations, and an interactive data table with pagination.

---

## 🚀 Features

### 🔐 Authentication

* Admin login system
* Credential validation using MySQL database
* Protected access to the main dashboard

### 📊 Student Management

* ➕ Add new students
* ✏️ Update existing student records
* ❌ Delete students with confirmation
* 🔍 Search students by ID or name
* 📋 Display all students in a table

### 🧠 Smart Functionality

* Input validation (email format, required fields)
* Click table row to auto-fill form
* Pagination support (Prev / Next navigation)
* Sorting and structured table view

### 🎨 User Interface

* Clean admin dashboard layout
* Form panel (left) + data table (right)
* Styled buttons and organized sections

---

## 🛠️ Technologies Used

* **Java (JDK 11+)**
* **Java Swing (GUI)**
* **MySQL (Database)**
* **JDBC (MySQL Connector)**

---

## 📂 Project Structure

```id="l3qj2c"
src/
│── Main.java
│── LoginUI.java
│── DBConnection.java
│── Student.java
│── StudentDAO.java
│── AdminDAO.java
│── StudentUI.java

lib/
│── mysql-connector-j-*.jar

sql/
│── setup.sql
```

---

## ⚙️ Setup Instructions

### 1. Clone the Repository

```bash id="7c2p0x"
git clone https://github.com/your-username/student-management-system.git
cd student-management-system
```

---

### 2. Setup Database

Run the SQL script:

```sql id="8yozlr"
source sql/setup.sql;
```

---

### 3. Create Admin Table (if not included)

```sql id="7n6d7p"
CREATE TABLE admins (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE,
    password VARCHAR(100)
);

INSERT INTO admins (username, password)
VALUES ('admin', '1234');
```

---

### 4. Configure Database Connection

Edit `DBConnection.java`:

```java id="p9m0ls"
private static final String USER = "root";
private static final String PASSWORD = "your_password";
```

---

### 5. Compile the Project

```bash id="2x8r6z"
javac -cp "lib/mysql-connector-j-*.jar" -d out src/*.java
```

---

### 6. Run the Application

```bash id="mq2x5m"
java -cp "out;lib/mysql-connector-j-*.jar" Main
```

👉 On Linux/Mac use `:` instead of `;`

---

## 📸 Screenshots

*Add screenshots here (recommended):*

* 🔐 Login Screen
* 📊 Admin Dashboard
* ➕ Add Student Form
* 🔍 Search Feature

---

## 🔒 Future Improvements

* 🔐 Password hashing (security enhancement)
* 👥 Role-based access (Admin/User)
* 📄 Export data to PDF/Excel
* 🌐 Convert to web application (Spring Boot + React)
* 🎨 Upgrade UI to JavaFX

---

## 👨‍💻 Author

**Tesfamikael Hailu**

* 💼 Aspiring Full-Stack Developer
* 🌐 Portfolio: (Add your link here)
* 🔗 GitHub: https://github.com/your-username

---

## ⭐ Contributing

Contributions are welcome! Feel free to fork this repository and submit a pull request.

---

## 📄 License

This project is open-source and available under the MIT License.
