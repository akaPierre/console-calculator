# 🔢 Console-Based Calculator (Java + Maven)

A simple **console-based calculator** written in **Java** and built with **Maven**.  

The application runs in a terminal, shows a text menu, and performs basic arithmetic operations.

This project is ideal for:
- Learning Java basics
- Practicing logic and input validation
- Understanding Maven project structure
- Showcasing a simple console-based app on GitHub

---

## ✨ Features

- Text-based menu in the console.
- Operations:
  - **Addition**
  - **Substraction**
  - **Multiplication**
  - **Division**: with divide-by-zero protection
  - **Power**: a ^ b
  - **Square root**: non-negative input
- Input validation for menu choices and numbers
- Shows the last result after each operation

---

## 🛠️ Tech Stack

- **Java** (JDK 21+ recommended, tested with JDK 25)
- **Maven** (3.8+)
- **JUnit** (basic testing structure included)

---

## 📋 Requirements

Before running the project, make sure you have:

- Java JDK installed and available on your `PATH`
- Maven installed (`mvn -v` should work)

---

## 📁 Project Structure

```
console-calculator/
├── pom.xml
├── README.md
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/tools/
│   │           └── CalculatorApp.java
│   └── test/
│       └── java/
│           └── com/tools/
│               └── CalculatorAppTest.java
└── target/
```

---

## 📦 Building and Running the JAR

### 1️⃣ Build the project

```bash
mvn clean package
```

This will generate the JAR file:

```
target/console-calculator-1.0-SNAPSHOT.jar
```

---

### 2️⃣ Run the JAR with Java

```bash
java -jar .\target\console-calculator-1.0-SNAPSHOT.jar
```

---

### 3️⃣ You will see a menu like:

```bash
==== Console Calculator ====

Current result: N/A

1.Addition (a + b)

2.Subtraction (a - b)

3.Multiplication (a * b)

4.Division (a / b)

5.Power (a ^ b)

6.Square root (√a)

7.Clear current result

8.Exit
```

Follow the prompts to enter numbers and choose operations.

---

## 📝 Notes

- To be added

---

## 📄 License

MIT License

Copyright (c) 2025 Daniel Pierre Fachini de Toledo

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.

---

## 🚀 Future Improvements (Ideas)

- To be added

---

## 👤 Author

**Daniel Pierre Fachini de Toledo**  
GitHub: https://github.com/akaPierre

---

If you have suggestions or want to extend this project, feel free to fork it or open an issue 🙂

