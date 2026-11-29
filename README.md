<div align="center">

# ☕ Java OOP Tutorial Portfolio

**Object-Oriented Programming Fundamentals in Java: Assignment 1 (Individual)**

*Islam Kamrul · 202509010044 · City University Malaysia*

</div>

---

## 1. Assignment Title

**Object-Oriented Programming Fundamentals in Java.** This is a consolidated GitHub repository of all my lab tutorial work from Week 1 to Week 10, submitted as Assignment 1 (20%).

## 2. Student Name

**Islam Kamrul**

## 3. Student ID

**202509010044**

## 4. Course Information

- **Course:** DIT1113 / BIT1123 / BISE2093, Object Oriented Programming
- **Programme:** Bachelor of Information Technology (BIT)
- **Class Code:** `<YOUR CLASS CODE>`
- **Lecturer:** Sir Nazmirul Izzad bin Nassir
- **Faculty:** Faculty of Information Technology, City University Malaysia, Cyberjaya Campus
- **Session:** 202609
- **Repository:** <https://github.com/ruderasharma321-ctrl/Object---orianted>

## 5. Brief Course Description

The course teaches how to design software as a set of interacting **objects** instead of a long list of instructions. Using Java, it covers classes and objects, constructors, **encapsulation**, **inheritance**, **polymorphism** and **abstraction**, then applies them with collections, file handling and Swing GUIs. Students also practise real-world development habits: version control with Git, hosting on GitHub, coding in GitHub Codespaces and documenting their projects.

## 6. Repository Structure

```text
Object---orianted/
├── README.md           ← you are here
├── myreport.pdf        ← self-reflective report
├── LICENSE             ← MIT
├── .gitignore          ← Java template
├── tutorial_1/         Week 1–2
│   ├── week_1/                   HelloWorld.java, StudentGrade.java
│   └── week_2/                   Main.java, Student.java
├── tutorial_2/         Week 3–4  Main.java, Person.java, Student.java, Lecturer.java
├── tutorial_3/         Week 5    Main.java, Student.java, documentation.txt
├── tutorial_4/         Week 6    Main.java, Employee.java, Lecturer.java
├── tutorial_5/         Week 7    Main.java, Appliances.java
├── tutorial_6/         Week 8–9  Main.java, task.txt
└── tutorial_7/         Week 10   Questions.java, QuizBattleGUI.java, screenshots/
```

> The 7 folders follow the official tutorial list. Tutorial 1 covers two lab weeks, so it is split into `week_1` and `week_2`.
>
> Every console tutorial also contains an **`output.txt`** with its real output, so it can be checked without running it.

## 7. Tutorial Summary (Week 1–10)

<details open>
<summary><b>tutorial_1/week_1: Week 1 · Getting Started with Codespaces</b></summary>

- Created the repository with a README, Java `.gitignore` and MIT License, and coded in GitHub Codespaces.
- `HelloWorld.java`: my first Java program.
- `StudentGrade.java`: reads three assessment marks with `Scanner`, calculates the average in a helper method `getGrade()`, and prints the grade (A to F) and PASS/FAIL.
</details>

<details>
<summary><b>tutorial_1/week_2: Week 2 · Classes and Objects</b></summary>

- A `Student` class with attributes, a constructor and the behaviours `displayInfo()`, `study()` and `takeExam()`.
- `Main` instantiates a `Student` with `new` and calls its methods.
</details>

<details>
<summary><b>tutorial_2: Week 3–4 · Inheritance and Polymorphism</b></summary>

- `Person` is the parent class. `Student` and `Lecturer` use `extends`, call `super(name, id)` and `@Override` the `introduce()` method.
- `Main` stores all three objects in a single `Person[]` array and loops through it. Each object introduces itself in its own way (**runtime polymorphism**).
</details>

<details>
<summary><b>tutorial_3: Week 5 · Encapsulation</b></summary>

- All fields are `private` and accessed only through getters and setters. The extra `programme` field is added.
- `setCGPA()` **validates** its input and rejects anything outside 0.00 to 4.00. `Main` demonstrates this by trying to set 5.20.
- `documentation.txt` answers the three theory questions.
</details>

<details>
<summary><b>tutorial_4: Week 6 · Employee and Lecturer</b></summary>

- `Employee` has `protected` fields. `Lecturer extends Employee` and adds `subject` and `department`.
- `Lecturer` **overrides** `displayInfo()` and reuses the parent's version with `super.displayInfo()`.
</details>

<details>
<summary><b>tutorial_5: Week 7 · Abstraction</b></summary>

- `abstract class Appliance` declares `abstract void operate()` and a shared `runCycle()` method.
- Concrete appliances: `WashingMachine` and `Refrigerator` from the template, plus my two additions, **`Microwave`** (with a timer) and **`AirConditioner`** (with a temperature).
</details>

<details>
<summary><b>tutorial_6: Week 8–9 · ArrayList and File I/O</b></summary>

- The user enters three tasks into an `ArrayList<String>`, and the list is displayed.
- `saveTasks()` writes them to `task.txt` with `BufferedWriter`. `loadTasks()` reads them back with `BufferedReader`. Both use try-with-resources and handle `IOException`.
</details>

<details>
<summary><b>tutorial_7: Week 10 · Programming Quiz Battle (Swing GUI)</b></summary>

- `Questions` encapsulates a question, two options and the answer, with `isCorrect()`.
- `QuizBattleGUI extends JFrame implements ActionListener`. I extended the template into a **4-question quiz** with a **Next** button, a live **score** and a final result.

| Start | Correct | Wrong | Final score |
|:-:|:-:|:-:|:-:|
| ![](tutorial_7/screenshots/q1_start.png) | ![](tutorial_7/screenshots/q1_correct.png) | ![](tutorial_7/screenshots/q2_wrong.png) | ![](tutorial_7/screenshots/final_score.png) |
</details>

### Concept map

| Concept | Where to find it |
|---|---|
| Class & object | `tutorial_1/week_2` |
| Inheritance | `tutorial_2`, `tutorial_4`, `tutorial_7` (`extends JFrame`) |
| Polymorphism | `tutorial_2` (`Person[]`), `tutorial_5` (`Appliance[]`) |
| Encapsulation | `tutorial_3`, `tutorial_7` (`Questions`) |
| Abstraction | `tutorial_5` |
| Interface | `tutorial_7` (`ActionListener`) |
| Collections & file I/O | `tutorial_6` |

## 8. Technologies Used

`Java 17+` · `Java Swing / AWT` · `java.util.ArrayList` · `java.util.Scanner` · `java.io` (`BufferedReader`, `BufferedWriter`) · `Git` · `GitHub` · `GitHub Codespaces` · `Visual Studio Code`

## 9. How to Run the Projects

**Requirements:** JDK 17 or later (`java -version`) and Git.

```bash
# 1. Get the code
git clone https://github.com/ruderasharma321-ctrl/Object---orianted.git
cd Object---orianted

# 2. Pick a tutorial, compile it, run it
cd tutorial_5
javac *.java
java Main
```

| Tutorial | Main class | Notes |
|---|---|---|
| `tutorial_1/week_1` | `HelloWorld`, `StudentGrade` | `StudentGrade` asks for a name and three marks |
| `tutorial_1/week_2` and `tutorial_2` to `tutorial_5` | `Main` | No input needed |
| `tutorial_6` | `Main` | Type three tasks; the program writes `task.txt` |
| `tutorial_7` | `QuizBattleGUI` | Opens a window. Run it on your own computer, because Codespaces has no display |

> Java requires each public class to be in a file with exactly the same name (for example `Main.java`), so the file names follow the class names.

## 10. Reflection Summary

This repository records my progress from writing code that simply *runs* to writing code that is *designed*. The biggest turning point was Week 5. Once I saw a setter reject an invalid CGPA, I understood that encapsulation is about protecting an object's state, not just following a rule. Inheritance and abstraction then showed me how to avoid repeating code while still letting each class behave differently.

My hardest moments were constructor chaining with `super`, handling checked exceptions when working with files, and getting Swing buttons to respond to clicks. I worked through them by reading compiler errors line by line, testing in small steps and comparing each result with the expected output. For Week 10, I went beyond the template and built a multi-question quiz with scoring, which tested whether I really understood events and state.

Next, I want to learn interfaces in more depth, layout managers, JDBC and JUnit testing. My full reflection is in **[myreport.pdf](myreport.pdf)**.

---

<div align="center"><sub>Licensed under the <a href="LICENSE">MIT License</a> · © 2026 Islam Kamrul</sub></div>
