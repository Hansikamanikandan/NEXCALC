# ⚡ NEXCALC

### Beyond Buttons. Into Events. Into Logic.

![Typing Animation](https://readme-typing-svg.demolab.com?font=Orbitron&weight=700&size=25&duration=2500&pause=900&color=22D3EE&center=true&vCenter=true&width=850&lines=JAVA+GUI+%26+EVENT+HANDLING;CLICK.+CALCULATE.+DISPLAY.;INTERACTIVE+ARITHMETIC+ENGINE;POWERED+BY+JAVA+SWING)

![Java](https://img.shields.io/badge/JAVA-SWING-orange?style=for-the-badge&logo=openjdk&logoColor=white)
![GUI](https://img.shields.io/badge/INTERFACE-GRAPHICAL-06B6D4?style=for-the-badge)
![Events](https://img.shields.io/badge/EVENTS-ACTIONLISTENER-8B5CF6?style=for-the-badge)
![Project](https://img.shields.io/badge/PROJECT-ARITHMETIC%20CALCULATOR-22C55E?style=for-the-badge)

---

## ◈ 01 — PROJECT OVERVIEW

**NEXCALC** is a graphical arithmetic calculator developed using Java Swing.

It transforms basic arithmetic operations into an interactive desktop application where users enter two numbers, select an operation, and instantly view the calculated result.

The project demonstrates how Java GUI components and event handling work together to create an interactive application.

> Every click triggers an event. Every event executes logic. Every calculation produces a result.

---

## ◈ 02 — CALCULATOR CAPABILITIES

| Operation | Symbol | Formula |
|---|---|---|
| Addition | + | A + B |
| Subtraction | − | A − B |
| Multiplication | × | A × B |
| Division | ÷ | A / B |
| Modulo | % | A % B |
| Power | ^ | A ^ B |

### Example calculation

| Input | Value |
|---|---:|
| First Number | 25 |
| Second Number | 5 |
| Operation | Power |
| Result | 3125 |

---

## ◈ 03 — GUI COMPONENT ARCHITECTURE

The calculator uses Java Swing components to build its graphical interface.

| Component | Purpose |
|---|---|
| `JFrame` | Main application window |
| `JPanel` | Organizes interface sections |
| `JLabel` | Displays headings and results |
| `JTextField` | Accepts numerical input |
| `JButton` | Provides operation controls |
| `ActionListener` | Handles button-click events |

---

## ◈ 04 — EVENT HANDLING WORKFLOW

The `ActionListener` interface allows the application to respond to user interactions.

### Event execution flow

```mermaid
flowchart TD
    A([Launch Application]) --> B[Create JFrame]
    B --> C[Display Calculator GUI]
    C --> D[User Enters Two Numbers]
    D --> E[User Clicks Operation Button]
    E --> F[ActionListener Receives Event]
    F --> G[Call calculate Method]
    G --> H[Perform Arithmetic Operation]
    H --> I[Update Result JLabel]
    I --> J([Display Result])
```

### Core event-handling statement

```java
button.addActionListener(e -> calculate(operation));
```

**How it works:**

1. The user clicks an operation button.
2. The button generates an action event.
3. The registered listener receives the event.
4. The `calculate()` method executes.
5. The result is displayed in the GUI.

---

## ◈ 05 — CALCULATION ENGINE

```mermaid
flowchart TD
    A([START]) --> B[Enter First Number]
    B --> C[Enter Second Number]
    C --> D[Select Arithmetic Operation]
    D --> E{Operation}
    E -->|Addition| F[A + B]
    E -->|Subtraction| G[A - B]
    E -->|Multiplication| H[A * B]
    E -->|Division| I{B = 0?}
    E -->|Modulo| J{B = 0?}
    E -->|Power| K[Math.pow A B]
    I -->|Yes| L[Display Division Error]
    I -->|No| M[A / B]
    J -->|Yes| N[Display Modulo Error]
    J -->|No| O[A % B]
    F --> P[Display Result]
    G --> P
    H --> P
    K --> P
    M --> P
    O --> P
    L --> Q([END])
    N --> Q
    P --> Q
```

---

## ◈ 06 — APPLICATION STRUCTURE

```mermaid
classDiagram
    class ArithmeticCalculatorGUI {
        -JTextField num1Field
        -JTextField num2Field
        -JLabel resultLabel
        -JLabel statusLabel
        +ArithmeticCalculatorGUI()
        +calculate(operation)
        +clearFields()
        +createLabel(text)
        +createField()
        +main(args)
    }

    class JFrame {
        <<Swing Class>>
    }

    class JButton {
        <<Swing Component>>
    }

    class JTextField {
        <<Swing Component>>
    }

    class JLabel {
        <<Swing Component>>
    }

    ArithmeticCalculatorGUI --|> JFrame
    ArithmeticCalculatorGUI --> JButton
    ArithmeticCalculatorGUI --> JTextField
    ArithmeticCalculatorGUI --> JLabel
```

---

## ◈ 07 — ERROR HANDLING

NEXCALC includes basic input and arithmetic validation.

| Situation | Application Response |
|---|---|
| Empty input | Displays an error |
| Invalid numerical input | Displays an error |
| Division by zero | Prevents division |
| Modulo by zero | Prevents modulo |
| Invalid numeric result | Displays an error |
| Clear button clicked | Resets all fields |

---

## ◈ 08 — TECHNOLOGY STACK

![Java](https://skillicons.dev/icons?i=java) ![VS Code](https://skillicons.dev/icons?i=vscode) ![Git](https://skillicons.dev/icons?i=git) ![GitHub](https://skillicons.dev/icons?i=github)

- **Programming Language:** Java
- **GUI Framework:** Java Swing
- **Event Handling:** ActionListener
- **Layout Management:** BorderLayout, GridLayout
- **Libraries:** Java AWT and Swing
- **IDE:** Visual Studio Code

---

## ◈ 09 — PROJECT STRUCTURE

```text
NEXCALC/
│
├── ArithmeticCalculatorGUI.java
│
└── README.md
```

---

## ◈ 10 — HOW TO RUN

### Step 1 — Check Java installation

```bash
java -version
javac -version
```

### Step 2 — Compile

```bash
javac ArithmeticCalculatorGUI.java
```

### Step 3 — Execute

```bash
java ArithmeticCalculatorGUI
```

No external libraries are required. Java Swing and AWT are included in the standard JDK.

---

## ◈ 11 — LEARNING OUTCOMES

Through this project, the following concepts are explored:

- Creating desktop applications using Java Swing.
- Designing graphical interfaces using JFrame and JPanel.
- Accepting user input through JTextField.
- Responding to button clicks using ActionListener.
- Performing arithmetic calculations using Java operators.
- Validating input and handling arithmetic errors.
- Updating GUI components dynamically.

---

## ◈ ABOUT THE DEVELOPER

### HANSIKA B. M

Computer Science and Engineering Student

Exploring Java programming, GUI development, event-driven applications, and practical software engineering.

[![GitHub](https://img.shields.io/badge/GitHub-Hansikamanikandan-181717?style=for-the-badge&logo=github)](https://github.com/Hansikamanikandan)

![Closing Animation](https://readme-typing-svg.demolab.com?font=Orbitron&weight=600&size=18&duration=3000&pause=1000&color=22D3EE&center=true&vCenter=true&width=750&lines=ONE+CLICK.+ONE+EVENT.;ONE+EVENT.+ONE+ACTION.;JAVA+MAKES+INTERACTION+POSSIBLE.)

**NEXCALC — Turning user actions into calculations.**
