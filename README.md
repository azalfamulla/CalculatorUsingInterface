# Calculator Using Interface and Default Method

## Project Description
This is a Java mini-project that demonstrates the concepts of **Interfaces, Default Methods, and Polymorphism** in Object-Oriented Programming (OOP).

The project implements a simple calculator that performs four basic arithmetic operations: Addition, Subtraction, Multiplication, and Division.

An `Operation` interface defines an abstract `apply(a, b)` method and a default `describe()` method. The classes `Add`, `Subtract`, `Multiply`, and `Divide` implement the interface and provide their respective operations.

## Objectives
- Understand and implement Java interfaces.
- Demonstrate default methods in interfaces.
- Implement runtime polymorphism using an interface reference.
- Perform basic arithmetic operations.
- Handle division-by-zero errors using exception handling.

## Technologies Used
- **Programming Language:** Java
- **Java Version:** Java 8 or later
- **IDE:** Any Java-supported IDE (VS Code, IntelliJ IDEA, Eclipse, etc.)

## Project Structure

```text
CalculatorUsingInterface/
│
├── src/
│   ├── Operation.java
│   ├── Add.java
│   ├── Subtract.java
│   ├── Multiply.java
│   ├── Divide.java
│   └── Main.java
│
├── report/
│   └── CalculatorUsingInterface.pdf
│
├── README.md
└── .gitignore
```

## Features
- Addition of two numbers.
- Subtraction of two numbers.
- Multiplication of two numbers.
- Division of two numbers.
- Continuous menu-driven execution until the user selects Exit.
- Default method implementation through the `Operation` interface.
- Runtime polymorphism using an `Operation` reference.
- Exception handling for division by zero.
- Invalid menu choice handling.

## OOP Concepts Demonstrated

| Concept | Implementation |
|---|---|
| Interface | `Operation` |
| Abstract Method | `apply(double a, double b)` |
| Default Method | `describe()` |
| Implementation | `Add`, `Subtract`, `Multiply`, `Divide` |
| Polymorphism | `Operation operation` reference |
| Exception Handling | `ArithmeticException` in division |

## How to Run the Project

### 1. Clone the Repository

```bash
git clone https://github.com/azalfamulla/CalculatorUsingInterface
```

### 2. Open the Project Folder

```bash
cd CalculatorUsingInterface
```

### 3. Compile the Java Files

```bash
javac -d out src/*.java
```

### 4. Run the Program

```bash
java -cp out Main
```

## Sample Output

```text
===== CALCULATOR =====
1. Addition
2. Subtraction
3. Multiplication
4. Division
5. Exit

Enter your choice: 1
Enter first number: 20
Enter second number: 10

Performing operation: Add
Result: 30.0
```

### Division by Zero

```text
Enter your choice: 4
Enter first number: 20
Enter second number: 0

Performing operation: Divide
Error: Division by zero is not allowed!
```

## Future Enhancement
A possible future enhancement is to add advanced mathematical operations such as square root, power, and modulus while continuing to use the `Operation` interface.

## Project Report
The detailed project report is available in the `report/` folder.

---

**Note:** This project is developed for academic purposes to demonstrate Java OOP concepts.
