# 🔐 Brute Force Password Checker

A Java-based desktop application that analyzes password strength and demonstrates the concept of brute force attacks through an educational simulation.

## 📌 About the Project

The Brute Force Password Checker is developed using Java to understand password security, password complexity, and brute force simulation techniques.

The application evaluates passwords based on five basic security conditions and provides recommendations to improve password strength.

It also includes a recursive brute force simulator that generates possible combinations using a predefined character set and compares them against a dummy password.

## 🎯 Project Objectives

- Understand password strength evaluation.
- Learn the fundamentals of brute force attacks.
- Implement recursive combination generation.
- Apply Object-Oriented Programming concepts.
- Develop a desktop application using Java Swing.
- Understand how password complexity affects search space.

## ✨ Features

### 1. Password Strength Analyzer
- Checks minimum password length.
- Detects uppercase letters.
- Detects lowercase letters.
- Checks numeric characters.
- Checks special characters.
- Calculates a score out of 5.
- Categorizes passwords as Weak, Medium, or Strong.

### 2. Password Security Recommendations
- Identifies missing password requirements.
- Provides suggestions for improving password strength.
- Displays recommendations through the GUI.

### 3. Brute Force Simulation
- Generates combinations using recursion.
- Uses a predefined character set (`abc123`).
- Compares generated combinations with a dummy password.
- Counts the number of attempts.
- Displays whether the password was found.

### 4. Graphical User Interface
- Developed using Java Swing.
- Simple and user-friendly interface.
- Separate password analysis and simulation sections.
- Displays results directly in the application.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core programming language |
| Java Swing | Graphical User Interface |
| IntelliJ IDEA | Development environment |

## 🧠 Java Concepts Implemented

- Object-Oriented Programming
- Classes and Objects
- Encapsulation
- Recursion
- String Manipulation
- Conditional Statements
- Loops
- Event Handling
- Modular Programming

## 📂 Project Structure

```text
BruteForceChecker/
│
└── src/
    └── com.passwordchecker/
        ├── main/
        │   └── Main.java
        ├── analyzer/
        │   └── PasswordAnalyzer.java
        ├── simulator/
        │   └── BruteForceSimulator.java
        ├── model/
        │   └── PasswordResult.java
        └── gui/
            └── PasswordGUI.java
```

## ⚙️ How to Run

1. Clone this repository:

```bash
git clone https://github.com/YOUR-USERNAME/BruteForce-Password-Checker.git
```

2. Open the project in IntelliJ IDEA.
3. Make sure Java JDK is installed.
4. Navigate to `Main.java`.
5. Run the `Main` class.
6. The application GUI will open.

## 🧪 Example Output

### Password Strength Analysis

**Input:** `Hello@123`

- Strength: Strong
- Score: 5/5
- Suggestions: All five basic checks passed.

### Brute Force Simulation

**Dummy Password:** `ab`

**Character Set:** `abc123`

The simulator generates combinations and counts attempts until it finds the matching password.

## 🚀 Future Enhancements

- Live password strength meter.
- Show/Hide password functionality.
- Simulation progress bar.
- Improved GUI design.
- Estimated search-space calculation.
- More advanced password strength evaluation.

## ⚠️ Disclaimer

This project is developed strictly for educational purposes. The brute force simulator uses a limited character set and short dummy passwords. It is not intended for attacking real accounts, systems, or passwords.

## 👨‍💻 Author

DHANUSHYAA B

Aspiring Software Engineer | Java Developer

GitHub: DHANUSHYAA333

---

⭐ If you find this project useful, consider giving this repository a star!
