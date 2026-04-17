# 🎓 Student Management System (Admin Panel)

A desktop-based **Student Management System** built using **Java Swing** and **MySQL**, featuring a secure **Admin Login System**, full CRUD operations, and an interactive dashboard.

---

## 🚀 Features

### 🔐 Authentication

* Admin login system
* Secure access to the system
* Credential validation using MySQL

### 📊 Student Management

* ➕ Add new students
* ✏️ Update student records
* ❌ Delete students (with confirmation)
* 🔍 Search students by ID or name
* 📋 Display students in a table

### 🧠 Smart Functionality

* Input validation (email format, required fields)
* Click table row to auto-fill form
* Pagination (Prev / Next navigation)
* Table sorting support

### 🎨 User Interface

* Clean and structured admin dashboard
* Left panel (form) + right panel (table)
* Styled buttons and layout

---

## 🛠️ Technologies Used

* Java (JDK 11+)
* Java Swing (GUI)
* MySQL (Database)
* JDBC (MySQL Connector)

---

## 📂 Project Structure

```bash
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

```bash
git clone https://github.com/your-username/student-management-system.git
cd student-management-system
```

---

### 2. Setup Database

Run the SQL script:

```sql
source sql/setup.sql;
```

---

### 5. Compile the Project

```bash
javac -cp "lib/mysql-connector-j-*.jar" -d out src/*.java
```

---

### 6. Run the Application

```bash
java -cp "out;lib/mysql-connector-j-*.jar" Main
```

👉 On Linux/Mac use `:` instead of `;`

---

## 🔐 Default Admin Credentials

```
Username: admin
Password: admin123
```

👉 Use these credentials to log in after setup.

---

## 👨‍💻 Author

**Tesfamikael Hailu**

* 💼 Aspiring Full-Stack Developer
* 🌐 Portfolio: (https://tesfamikael.netlify.app/)
* 🔗 GitHub: https://github.com/tmh-1212

---

## ⭐ Contributing

Feel free to fork this project and submit pull requests.

---

## 📄 License

This project is open-source and available under the MIT License.
