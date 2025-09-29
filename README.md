# 🏦 Bank Account Simulation

A simple, command-line based banking application developed in Java. This project simulates essential banking operations and is built using core Object-Oriented Programming (OOP) principles.

## 📝 Description

This application provides a secure way for a user to manage their bank account. After a successful login using a predefined account number and PIN, the user can perform several actions such as checking their balance, depositing funds, withdrawing money, and viewing a complete history of their transactions. The program is designed to be robust, handling invalid inputs and edge cases like attempting to withdraw more money than is available in the account.

## ✨ Features

* **Secure Authentication:** Validates user credentials (Account Number and PIN).
* **View Balance:** Check the current account balance at any time.
* **Deposit Funds:** Add money to the account.
* **Withdraw Funds:** Withdraw money, with checks to prevent overdrawing.
* **Transaction History:** View a list of all successful deposits and withdrawals.
* **User-Friendly Interface:** A clear and simple menu-driven command-line interface.

## 🛠️ Tools & Technologies

* **Language:** Java
* **IDE:** VS Code
* **Compiler:** JDK (Java Development Kit)
* **Runtime:** Terminal / Command Line

## 🚀 Getting Started

To get a local copy up and running, follow these simple steps.


## ⚙️ How It Works

Once the application is running, it will prompt you for your account number and PIN.

* **Valid Account No:** `42708100001615`
* **Valid PIN:** `1234`

After successful login, you will see the main menu:

```
Welcome to Bank 
Please Enter Your Account No: 42708100001615
Please Enter Your PIN: 1234
✅ Login Successful! Account No: 42708100001615

Select Operation To Perform:
1. Show Account Balance
2. Add Balance
3. Withdraw An Amount
4. Show Account Transactions
5. Exit
```

## 🧠 Key OOP Concepts Demonstrated

This project serves as a practical implementation of fundamental Object-Oriented Programming concepts:

* **Classes and Objects:** The program logic is separated into two classes: `Main` (for user interaction) and `Account` (for business logic). An `Account` object is instantiated to manage the user's data.
* **Encapsulation:** The `Account` class encapsulates the `balance` and `transactions` data by declaring them as `private`. All access and modifications are handled through public methods (`depositAmount()`, `showBalance()`, etc.), ensuring data integrity.
* **Data Structures:** An `ArrayList` is used within the `Account` object to efficiently store and retrieve the transaction history.