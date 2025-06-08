# 📱 Mobile Wallet System
*A Simple, Secure, and Authentic Mobile Wallet Bank System*  
*(Developed in Java with Swing GUI and Embedded SQLite Database)*

---

## 🗂️ Table of Contents

- [📋 Project Description](#-project-description)
- [🎁 Features](#-features)
- [📂 Project Structure](#-project-structure)
- [🛠️ Technologies Used](#-technologies-used)
- [🚀 How to Run the Project](#-how-to-run-the-project)
- [🖥️ Screens Overview](#-screens-overview)
- [🧪 How to Test the Project](#-how-to-test-the-project)
- [📌 Limitations & Future Improvements](#-limitations--future-improvements)
- [💡 Learning Outcomes](#-learning-outcomes)
- [📚 Final Notes](#-final-notes)
- [👨‍💻 Author](#-author)
- [⭐ Project Status](#-project-status)

---

## 📋 Project Description

The **Mobile Wallet System** is a simple desktop application that simulates a mobile wallet or banking system.  
It was built using:

- **Java programming language** for the core logic
- **Swing library** for the graphical user interface (GUI)
- **Embedded SQLite database** for storing user data and transaction history

---

### 🎯 Project Goals

✅ Provide users with basic banking functionality in a simple app  
✅ Practice GUI development in Java  
✅ Learn how to integrate an embedded database (SQLite) with a Java application  
✅ Implement basic account security and transaction tracking

---

### 🧑 Target Audience

✅ Complete beginners in Java GUI development  
✅ Students working on Object-Oriented Programming (OOP) projects  
✅ Anyone looking for a simple example of Java + SQLite integration  
✅ People who want to build a prototype mobile wallet system

---

## 🎁 Features

### 🎟️ User Management

✅ Register new user accounts  
✅ Log in with existing credentials  
✅ Store passwords securely (plain text for now, but can be improved)  
✅ Validate phone number during registration

### 💳 Account Management

✅ Display current account balance  
✅ Deposit funds  
✅ Withdraw funds  
✅ Transfer funds to other users

### 📊 Transaction History

✅ Track every transaction in a persistent database  
✅ View full transaction history in a table  
✅ Record timestamp and description of each transaction

### 🗄️ Data Storage

✅ Use **SQLite database** → no server required  
✅ Create tables automatically on first run  
✅ Store all user data and transactions securely

---

## 📂 Project Structure


"src/

├── Main.java // Entry point of the app

├── DatabaseManager.java // Creates DB and manages DB connection

├── UserManager.java // User logic (registration, login, balance management)

├── LoginUI.java // Login screen

├── RegisterUI.java // Registration screen

├── DashboardUI.java // Main app dashboard after login

└── TransactionHistoryUI.java // Transaction history viewer"

## 🛠️ Technologies Used

| Component         | Technology |
|-------------------|------------|
| Programming       | Java       |
| GUI               | Java Swing |
| Database          | SQLite     |
| JDBC Driver       | org.xerial:sqlite-jdbc |

---

## 🚀 How to Run the Project

### Prerequisites:

✅ Java JDK 17 or higher installed → [Download here](https://adoptopenjdk.net/)  
✅ IntelliJ IDEA (or any Java IDE) → [Download here](https://www.jetbrains.com/idea/)  
✅ SQLite JDBC driver:

You can add this dependency via Maven:

```xml
<dependency>
    <groupId>org.xerial</groupId>
    <artifactId>sqlite-jdbc</artifactId>
    <version>3.43.2.0</version>
</dependency>
