# 🏦 Online Banking System

A console-based banking application developed using **Java, JDBC, MySQL, and Maven**. The system enables users to perform essential banking operations such as account creation, deposits, withdrawals, balance enquiries, and transaction history management through a menu-driven interface.

---

## 🚀 Features

- Create New Bank Account
- Deposit Money
- Withdraw Money
- Check Account Balance
- View Transaction History
- Account Validation
- Custom Exception Handling
- Menu-Driven Console Application

---

## 🛠️ Technologies Used

- Java
- JDBC
- MySQL
- Maven
- Git & GitHub

---

## 🏗️ Project Architecture

```text
User
  ↓
Main Class
  ↓
Banking Service Layer
  ↓
DAO Layer
  ↓
MySQL Database
```

---

## 📂 Project Structure

```text
src/main/java
└── com.bank
    ├── main
    │   └── Main.java
    ├── model
    │   ├── Customer.java
    │   ├── Account.java
    │   └── Transaction.java
    ├── dao
    │   ├── CustomerDAO.java
    │   ├── AccountDAO.java
    │   └── TransactionDAO.java
    ├── daoimpl
    │   ├── CustomerDAOImpl.java
    │   ├── AccountDAOImpl.java
    │   └── TransactionDAOImpl.java
    ├── service
    │   └── BankingService.java
    ├── util
    │   └── DBConnection.java
    └── exception
        ├── InvalidAccountException.java
        └── InsufficientBalanceException.java
```

---

## 🗄️ Database Design

### Customers Table

| Column Name | Type |
|------------|------|
| customerId | INT |
| customerName | VARCHAR |
| customerEmail | VARCHAR |
| customerPhone | VARCHAR |
| customerAddress | VARCHAR |

### Accounts Table

| Column Name | Type |
|------------|------|
| accountNumber | INT |
| customerId | INT |
| accountType | VARCHAR |
| accountBalance | DOUBLE |

### Transactions Table

| Column Name | Type |
|------------|------|
| transactionId | INT |
| accountNumber | INT |
| transactionType | VARCHAR |
| transactionAmount | DOUBLE |

---

## 🔄 Functional Workflow

### Create Account

```text
Enter Customer Details
        ↓
Create Customer Record
        ↓
Generate Customer ID
        ↓
Create Account
        ↓
Generate Account Number
```

### Deposit Money

```text
Enter Account Number
        ↓
Enter Amount
        ↓
Update Balance
        ↓
Store Transaction
```

### Withdraw Money

```text
Enter Account Number
        ↓
Validate Account
        ↓
Check Balance
        ↓
Withdraw Amount
        ↓
Store Transaction
```

### Transaction History

```text
Enter Account Number
        ↓
Fetch Transactions
        ↓
Display History
```

---

## ⚠️ Exception Handling

### InvalidAccountException
Thrown when the entered account number does not exist.

### InsufficientBalanceException
Thrown when the withdrawal amount exceeds the available account balance.

---

## 📋 Sample Menu

```text
===== ONLINE BANKING SYSTEM =====

1. Create Account
2. Deposit
3. Withdraw
4. Check Balance
5. Transaction History
6. Exit
```

---

## 🎯 Key Concepts Implemented

- Object-Oriented Programming (OOP)
- JDBC Connectivity
- DAO Design Pattern
- Layered Architecture
- Exception Handling
- MySQL Database Integration
- Maven Project Management
- Git Version Control

---

## 📈 Future Enhancements

- Spring Boot REST API Integration
- User Authentication & Authorization
- Fund Transfer Between Accounts
- Interest Calculation
- Web-Based User Interface

---

## 👨‍💻 Author

**Posa Karthik**

- GitHub: https://github.com/PosaKarthik
- LinkedIn: www.linkedin.com/in/posa-karthik-225353408
