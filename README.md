# 🏧 ATM Project

![Java](https://img.shields.io/badge/Java-8%2B-orange?style=flat&logo=java)
![OOP](https://img.shields.io/badge/Paradigm-OOP-blue?style=flat)
![Status](https://img.shields.io/badge/Status-Complete-brightgreen?style=flat)
![License](https://img.shields.io/badge/License-Educational-yellow?style=flat)
![Platform](https://img.shields.io/badge/Platform-Console-lightgrey?style=flat)

A console-based **Automated Teller Machine (ATM) Simulation** built in **Java**, demonstrating core Object-Oriented Programming (OOP) concepts in a real-world banking context.

---

## 📋 Table of Contents

- [About the Project](#about-the-project)
- [Features](#features)
- [Technologies Used](#technologies-used)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
  - [Prerequisites](#prerequisites)
  - [Installation](#installation)
  - [Running the Project](#running-the-project)
- [Usage](#usage)
- [OOP Concepts Used](#oop-concepts-used)
- [Author](#author)

---

## 📖 About the Project

This project simulates the basic operations of a real-world ATM machine. Users can log in using their account credentials and perform essential banking transactions such as checking their balance, depositing money, and withdrawing cash. The project is designed as an academic exercise to practice Java programming and object-oriented design principles.

---

## ✨ Features

- 🔐 **User Authentication** — Secure login using Account Number and PIN
- 💰 **Balance Inquiry** — View current account balance
- 📥 **Deposit** — Add funds to the account
- 📤 **Withdrawal** — Withdraw money with balance validation
- 🚫 **Input Validation** — Handles invalid inputs and insufficient balance scenarios
- 🔄 **Session Management** — Option to perform multiple transactions per session

---

## 🛠️ Technologies Used

| Technology | Details |
|------------|---------|
| Language   | ☕ Java (JDK 8+) |
| Paradigm   | Object-Oriented Programming (OOP) |
| IDE Support | Eclipse / IntelliJ IDEA / NetBeans |
| Build Tool | javac (Java Compiler) |
| Type       | Console-based Application |
| Platform   | Windows / macOS / Linux |

---

## 📁 Project Structure

```
ATMProject/
└── src/
    ├── ATM.java          # Main ATM logic and transaction handling
    ├── Account.java      # Bank account model (balance, account number)
    ├── User.java         # User authentication and profile
    └── Main.java         # Entry point of the application
```

> Note: File names may vary slightly depending on the actual source structure.

### 📌 Sample Class Design

```java
// Account.java
public class Account {
    private String accountNumber;
    private String pin;
    private double balance;

    public Account(String accountNumber, String pin, double balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
    }

    public boolean validatePin(String inputPin) {
        return this.pin.equals(inputPin);
    }

    public double getBalance() { return balance; }

    public void deposit(double amount) { balance += amount; }

    public boolean withdraw(double amount) {
        if (amount > balance) return false;
        balance -= amount;
        return true;
    }
}
```

---

## 🚀 Getting Started

### Prerequisites

Make sure you have the following installed:

- [Java JDK 8+](https://www.oracle.com/java/technologies/downloads/)
- A Java IDE (Eclipse, IntelliJ IDEA, or NetBeans) **OR** a terminal/command prompt

---

### Installation

1. **Clone the repository:**

```bash
git clone https://github.com/areej0345/ATMProject.git
```

2. **Navigate to the project directory:**

```bash
cd ATMProject/ATMProject/src
```

---

### Running the Project

#### ▶️ Using an IDE

1. Open the project folder in Eclipse, IntelliJ IDEA, or NetBeans.
2. Locate the `Main.java` (or entry-point) file.
3. Click **Run**.

#### ▶️ Using Command Line

```bash
# Compile all Java files
javac *.java

# Run the main class
java Main
```

---

## 🖥️ Usage

Once the program starts:

1. **Enter your Account Number** when prompted.
2. **Enter your PIN** to authenticate.
3. Choose from the available options:

```
=============================
        WELCOME TO ATM
=============================
1. Check Balance
2. Deposit Money
3. Withdraw Money
4. Exit
=============================
Enter your choice:
```

4. Follow the on-screen instructions to complete your transaction.
5. Choose **Exit** to end the session.

---

## 🧠 OOP Concepts Used

| Concept | Application |
|---------|------------|
| **Encapsulation** | Account details (balance, PIN) are kept private with getters/setters |
| **Abstraction** | ATM operations are abstracted into clean methods |
| **Classes & Objects** | Separate classes for User, Account, and ATM logic |
| **Constructors** | Used to initialize account and user objects |
| **Inheritance** | Shared behaviour across account types |
| **Conditional Logic** | Validates user input and transaction eligibility |

---

## ⚠️ Exception Handling

The project uses Java exception handling to manage runtime errors gracefully:

```java
try {
    int choice = scanner.nextInt();
    // process transaction
} catch (InputMismatchException e) {
    System.out.println("Invalid input. Please enter a number.");
} catch (Exception e) {
    System.out.println("An error occurred: " + e.getMessage());
}
```

Scenarios handled:
- Invalid menu input (non-numeric)
- Insufficient balance on withdrawal
- Incorrect PIN / Account Number
- Negative deposit or withdrawal amounts

---

## 📄 License

This project is open-source and available for educational purposes.

---

> ⭐ If you found this project helpful, consider giving it a star on GitHub!
