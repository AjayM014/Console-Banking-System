# 🏦 Console Banking System

A menu-driven banking application developed using **Java 17**. This project allows users to create bank accounts, deposit money, withdraw money, check account balances, and view transaction history through a simple console interface.

## 📌 Project Overview

The Console Banking System is a Java application designed to demonstrate core Object-Oriented Programming (OOP) concepts and basic banking operations.

It provides a simple way to manage multiple bank accounts and perform financial transactions.

## 🚀 Features

- **Account Creation:** Create new savings accounts with unique account numbers.
- **Deposit Money:** Deposit money into an existing account.
- **Withdraw Money:** Withdraw money with sufficient balance validation.
- **Balance Enquiry:** Check the current account balance.
- **Transaction History:** View previous deposits, withdrawals, and account creation details.
- **Input Validation:** Prevent invalid account numbers, negative amounts, and incorrect inputs.
- **Exception Handling:** Handle invalid numeric inputs and banking operation errors.

## 🛠️ Technologies Used

- Java 17
- Object-Oriented Programming
- ArrayList
- Exception Handling
- Java Collections Framework
- VS Code
- Git and GitHub

## 📂 Project Structure

```text
ConsoleBankingSystem/
│
├── src/
│   ├── Main.java
│   ├── BankAccount.java
│   ├── SavingsAccount.java
│   └── Transaction.java
│
├── .gitignore
└── README.md
```

## 💡 OOP Concepts Implemented

| Concept | Implementation |
|---|---|
| Encapsulation | Private account details and transaction data |
| Inheritance | SavingsAccount extends BankAccount |
| Abstraction | Banking operations exposed through methods |
| Exception Handling | try-catch and IllegalArgumentException |
| Collections | ArrayList for accounts and transactions |

## ⚙️ Installation and Execution

### Prerequisites

- Install JDK 17 or later.
- Install Visual Studio Code.
- Install the Extension Pack for Java.

### Steps to Run

1. Clone this repository:

```bash
git clone https://github.com/YOUR_USERNAME/Console-Banking-System.git
```

2. Open the project folder in VS Code.

3. Open `src/Main.java`.

4. Click the **Run** button above the main method.

5. Follow the instructions in the terminal.

## 🖥️ Sample Output

```text
===== CONSOLE BANKING SYSTEM =====

1. Create Account
2. Deposit Money
3. Withdraw Money
4. Check Balance
5. Transaction History
6. Exit

Enter choice: 1

Enter name: Ajay
Enter account number: 1001
Enter initial deposit: 5000

Account created successfully!

Enter choice: 2
Enter account number: 1001
Enter deposit amount: 2000

Deposit successful!

Enter choice: 4
Enter account number: 1001

Account Holder: Ajay
Account Number: 1001
Available Balance: Rs. 7000.00
```

## 🔮 Future Enhancements

- PIN-based account authentication.
- Money transfer between accounts.
- Permanent data storage using file handling.
- MySQL database integration using JDBC.
- Graphical User Interface using Java Swing.
- Interest calculation for savings accounts.

## ⚠️ Limitations

- Account information is stored in memory.
- Data is lost when the application terminates.
- This is an educational project, not a real banking application.

## 👨‍💻 Author

**Ajay M**

Java Developer | Computer Science Engineering Student

## 📄 License

This project is created for educational and learning purposes.
