# 🏦 Bank Management System (Java + JDBC + MySQL)

## 📌 Overview

This project is an upgraded version of my Core Java Bank Management System.

Initially, customer data was stored in Java HashMaps, which caused data loss whenever the application was closed.

To solve this, I migrated the project to MySQL using JDBC, enabling persistent data storage and real database operations.

---

## 🚀 Technologies Used

- Java
- JDBC
- MySQL
- Eclipse IDE
- Git & GitHub

---

## ✨ Features

- Register Customer
- View All Customers
- Search Customer
- Deposit Money
- Withdraw Money
- Transfer Money (Using Transactions)
- Update Customer
- Delete Customer

---

## 📚 JDBC Concepts Implemented

- JDBC Architecture
- DriverManager
- Connection
- PreparedStatement
- ResultSet
- CRUD Operations
- Transactions (Commit & Rollback)
- Batch Processing
- DatabaseMetaData
- ResultSetMetaData
- Scrollable ResultSet
- Updatable ResultSet
- CallableStatement

---

## 📂 Project Structure

```
src
 └── com.bank
      ├── dao
      ├── model
      ├── service
      ├── util
      ├── view
      └── main
```

---

## 🛠 Database Setup

Run:

```
SQL/bankdb.sql
```

Then update your database credentials in:

```
DBUtil.java
```

---

## 👨‍💻 Author

**Poorna Chandu**