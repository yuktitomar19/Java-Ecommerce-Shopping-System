# 🛒 Java E-Commerce Shopping System

> A console-based e-commerce shopping system developed using **Java, Object-Oriented Programming, and MySQL** with user authentication, product management, shopping cart, and checkout functionality.

---

## 📌 Overview

The **Java E-Commerce Shopping System** is a modular shopping application designed to simulate the core functionalities of an online shopping platform.

The system provides separate workflows for **Customers and Administrators**, with MySQL used for user authentication and account management.

The project demonstrates practical implementation of **Object-Oriented Programming, JDBC, MySQL database connectivity, file handling, and modular Java application design**.

---

## ✨ Features

### 👤 User Features

- User Signup and Login
- Role-based authentication
- View available products
- Add products to cart
- View shopping cart
- Remove products from cart
- Checkout
- Logout

### 👨‍💼 Admin Features

- Admin Login
- Add new products
- View products
- Modify product details
- Remove products
- Logout

---

## 🛠️ Tech Stack

| Technology | Usage |
|------------|-------|
| ☕ Java | Core application development |
| 🗄️ MySQL | User authentication and database management |
| 🔌 JDBC | Java–MySQL connectivity |
| 🧱 OOP | Modular application architecture |
| 📁 File Handling | Local product, cart and order data |
| 🖥️ Java Swing | Login and Signup interface |

---

## 🏗️ Project Structure

```text
Java-Ecommerce-Shopping-System/
│
├── database/
│   ├── CartDatabase.java
│   ├── DatabaseConnection.java
│   ├── OrderDatabase.java
│   ├── ProductDatabase.java
│   ├── UserDatabase.java
│   └── *.txt
│
├── domain/
│   ├── AdminUser.java
│   ├── Cart.java
│   ├── Customer.java
│   ├── Order.java
│   ├── Product.java
│   └── User.java
│
├── services/
│   ├── AdminDashboard.java
│   ├── LoginService.java
│   ├── Main.java
│   └── UserDashboard.java
│
├── ui/
│   └── LoginSignupGUI.java
│
├── lib/
│   └── mysql-connector-j-9.3.0.jar
│
└── .gitignore
