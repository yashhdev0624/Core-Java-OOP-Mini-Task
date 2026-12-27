# Core-Java-OOP-Mini-Task
Day 06 of my Full Stack Development journey — Practical implementation of Core Java and OOP concepts, including Inheritance, Static and Instance Methods, Constructors, Method Overloading, and Method Overriding.
# ☕ Day 06 – Core Java & OOP Mini Task

![Java](https://img.shields.io/badge/Language-Java-orange)
![OOP](https://img.shields.io/badge/Concept-Object%20Oriented%20Programming-blue)
![Programs](https://img.shields.io/badge/Programs-5-success)
![Day](https://img.shields.io/badge/Day-06-purple)
![Learning](https://img.shields.io/badge/Learning-Full%20Stack%20Development-brightgreen)

## 📌 Project Overview

This repository represents Day 06 of my Full Stack Development learning journey, focusing on Core Java and fundamental Object-Oriented Programming (OOP) concepts.

As part of this mini task, I implemented five Java programs covering four fundamental programming topics to strengthen my conceptual understanding, logical thinking, and practical programming skills.

The primary objective of this task is to understand how Java supports structured, reusable, flexible, and maintainable code through object-oriented programming.

---

## 📚 My Full Stack Development Learning Journey

| Day | Technology | Learning Focus |
|-----|------------|----------------|
| Day 01 | HTML | Website structure and fundamentals |
| Day 02 | CSS | Styling, layouts, and visual design |
| Day 03 | Bootstrap | Responsive web development |
| Day 04 | JavaScript | Programming logic and interactivity |
| Day 05 | SQL & Database Fundamentals | Structured data and database management |
| Day 06 | Core Java & OOP | Object-oriented programming concepts |
| Day 07 | React.js | Upcoming learning milestone |

---

## 🎯 Objectives

- Strengthen the fundamentals of Core Java.
- Understand classes, objects, and methods.
- Explore single inheritance and code reusability.
- Understand the difference between static and instance methods.
- Learn constructor invocation during object creation.
- Implement compile-time and runtime polymorphism.
- Understand method overloading and method overriding.
- Explore upcasting and dynamic method dispatch.
- Improve logical thinking and problem-solving abilities.
- Develop professional programming and documentation practices.

---

## 📂 Repository Structure

```text
Day-06-Core-Java-OOP-Mini-Task/
│
├── 01-Inheritance/
│   └── Dog.java
│
├── 02-Static-and-Instance-Methods/
│   └── Calculator.java
│
├── 03-Constructor/
│   └── Student.java
│
├── 04-Polymorphism/
│   ├── Addition.java
│   └── Bike.java
│
├── screenshots/
│   ├── 01-Inheritance-Output.png
│   ├── 02-Static-Instance-Methods-Output.png
│   ├── 03-Constructor-Output.png
│   ├── 04-Method-Overloading-Output.png
│   └── 05-Method-Overriding-Output.png
│
├── .gitignore
└── README.md
```

---

## 💻 Practical Implementations

### 01. Single Inheritance – Animal and Dog

**Source Code:** [Dog.java](01-Inheritance/Dog.java)

#### Description

Inheritance is a fundamental concept of Object-Oriented Programming that allows a child class to acquire accessible properties and methods from a parent class.

In this program, the `Animal` class acts as the parent class and the `Dog` class acts as the child class.

The `Dog` class inherits the `eat()` method from the `Animal` class and defines its own `bark()` method.

#### Concepts Covered

- Single inheritance
- Parent class and child class
- `extends` keyword
- Inherited methods
- Object creation
- Code reusability

#### Program Output

```text
Animal is eating
Dog is barking
```

#### Learning Outcome

Understanding how inheritance establishes relationships between classes, reduces code duplication, and promotes code reusability.

#### Execution Screenshot

![Single Inheritance Output](screenshots/01-Inheritance-Output.png)

---

### 02. Static and Instance Methods – Calculator

**Source Code:** [Calculator.java](02-Static-and-Instance-Methods/Calculator.java)

#### Description

This program demonstrates the difference between static methods and instance methods in Java through basic arithmetic operations.

The `multiply()` method is declared as a static method and is invoked directly using the class name.

The `add()` method is an instance method and is invoked using an object of the `Calculator` class.

#### Method Comparison

| Static Method | Instance Method |
|---------------|-----------------|
| Belongs to the class | Associated with an object |
| Uses the `static` keyword | Does not use the `static` keyword |
| Can be invoked without creating an object | Requires an object for invocation |
| `Calculator.multiply(4,5)` | `calc.add(4,5)` |

#### Concepts Covered

- Static methods
- Instance methods
- Static keyword
- Method parameters
- Return values
- Object creation
- Class-level and object-level method invocation
- Basic arithmetic operations

#### Program Output

```text
Product:20
Sum: 9
```

#### Learning Outcome

Understanding how static and instance methods differ in their declaration, invocation, and association with classes and objects.

#### Execution Screenshot

![Static and Instance Methods Output](screenshots/02-Static-Instance-Methods-Output.png)

---

### 03. No-argument Constructor – Student

**Source Code:** [Student.java](03-Constructor/Student.java)

#### Description

A constructor is a special class member that is invoked during object creation.

This program demonstrates a user-defined no-argument constructor using the `Student` class.

When an object of the `Student` class is created using the `new` keyword, the constructor is automatically invoked and displays a message.

#### Concepts Covered

- Constructor declaration
- User-defined no-argument constructor
- Object creation
- Automatic constructor invocation
- `new` keyword
- Relationship between classes and objects

#### Program Output

```text
Constructor is Call
```

#### Learning Outcome

Understanding the role of constructors in object creation and how constructors are automatically invoked when objects are created.

#### Execution Screenshot

![Constructor Output](screenshots/03-Constructor-Output.png)

---

### 04. Polymorphism

Polymorphism is a fundamental concept of Object-Oriented Programming that allows a common method name or interface to represent different behaviors.

Both types of polymorphism have been practically implemented in this mini task.

#### Types of Polymorphism

| Type | Implementation | Method Selection |
|------|----------------|------------------|
| Compile-time Polymorphism | Method Overloading | During compilation |
| Runtime Polymorphism | Method Overriding | During execution |

---

### 4.1 Compile-time Polymorphism – Method Overloading

**Source Code:** [Addition.java](04-Polymorphism/Addition.java)

#### Description

Method overloading allows multiple methods to have the same name but different parameter lists.

In this program, the `Addition` class contains two overloaded `add()` methods:

- `add(int a, int b)` – Performs integer addition.
- `add(double a, double b)` – Performs double-precision addition.

The Java compiler determines which method to invoke based on the argument types.

#### Concepts Covered

- Compile-time polymorphism
- Method overloading
- Same method name
- Different parameter data types
- Integer and double addition
- Compile-time method selection

#### Program Output

```text
30
8.0
```

#### Learning Outcome

Understanding how method overloading provides flexibility by allowing methods with the same name to handle different parameter types.

#### Execution Screenshot

![Method Overloading Output](screenshots/04-Method-Overloading-Output.png)

---

### 4.2 Runtime Polymorphism – Method Overriding

**Source Code:** [Bike.java](04-Polymorphism/Bike.java)

#### Description

Method overriding allows a child class to provide its own implementation of an inherited instance method.

In this program, the `Vehicle` class acts as the parent class and the `Bike` class acts as the child class.

The `Bike` class overrides the `run()` method defined in the `Vehicle` class.

A parent class reference is used to refer to a child class object:

```java
Vehicle obj = new Bike();
obj.run();
```

Although the reference type is `Vehicle`, the overridden `run()` method of the `Bike` class is executed because the actual object is an instance of `Bike`.

This demonstrates runtime polymorphism through dynamic method dispatch.

#### Concepts Covered

- Runtime polymorphism
- Method overriding
- Parent and child class relationships
- Upcasting
- Dynamic method dispatch
- Runtime method selection

#### Program Output

```text
Bike is running
```

#### Learning Outcome

Understanding how Java selects an overridden instance method based on the actual object type at runtime.

#### Execution Screenshot

![Method Overriding Output](screenshots/05-Method-Overriding-Output.png)

---

## 📋 Programs Included

| Sr. No. | Java Program | Concept |
|---------|--------------|---------|
| 01 | [Dog.java](01-Inheritance/Dog.java) | Single Inheritance |
| 02 | [Calculator.java](02-Static-and-Instance-Methods/Calculator.java) | Static and Instance Methods |
| 03 | [Student.java](03-Constructor/Student.java) | No-argument Constructor |
| 04 | [Addition.java](04-Polymorphism/Addition.java) | Compile-time Polymorphism |
| 05 | [Bike.java](04-Polymorphism/Bike.java) | Runtime Polymorphism |

### Project Summary

| Category | Details |
|----------|---------|
| Main Topics | 4 |
| Java Programs | 5 |
| Java Classes | 7 |
| Types of Polymorphism | 2 |
| Execution Screenshots | 5 |
| Programming Language | Java |

---

## 🛠️ Technologies Used

- **Programming Language:** Core Java
- **Programming Paradigm:** Object-Oriented Programming
- **Development Kit:** Java Development Kit (JDK)
- **Version Control:** Git
- **Repository Hosting:** GitHub
- **Documentation:** Markdown

---

## ▶️ How to Run the Programs

### Prerequisites

- Java Development Kit (JDK) installed.
- Java configured in the system environment.
- A terminal or Java-compatible code editor.

Verify the Java installation:

```bash
java -version
javac -version
```

### Step 1: Download the Repository

Download or clone this repository using the GitHub Code option.

### Step 2: Open the Program Folder

Navigate to the folder containing the Java program you want to execute.

### Step 3: Compile and Execute

#### Single Inheritance

```bash
cd 01-Inheritance
javac Dog.java
java Dog
```

#### Static and Instance Methods

```bash
cd 02-Static-and-Instance-Methods
javac Calculator.java
java Calculator
```

#### Constructor

```bash
cd 03-Constructor
javac Student.java
java Student
```

#### Compile-time Polymorphism

```bash
cd 04-Polymorphism
javac Addition.java
java Addition
```

#### Runtime Polymorphism

```bash
cd 04-Polymorphism
javac Bike.java
java Bike
```

**Note:** Start each example from the repository root directory. Return to the root directory before running another example.

---

## 📈 Key Learning Outcomes

Through this mini task, I focused on developing the following technical skills:

- Strengthened my understanding of Core Java fundamentals.
- Understood the relationship between classes and objects.
- Practically implemented single inheritance.
- Explored code reusability through parent and child classes.
- Understood static and instance method invocation.
- Explored automatic constructor invocation during object creation.
- Implemented method overloading using different parameter data types.
- Implemented method overriding using parent and child classes.
- Understood upcasting and dynamic method dispatch.
- Improved logical thinking and problem-solving abilities.
- Developed structured programming and technical documentation practices.

---

## 🙏 Special Thanks & Gratitude

I would like to express my sincere gratitude to my Full Stack Development teacher, **Sejal Kalekar Mam**, for her valuable guidance, practical teaching, and continuous encouragement throughout this learning journey.

I am equally thankful to our respected Class Coordinator (CC), **Yogesh Amle Sir**, and Head of Department (HOD), **Dr. Shyamrao V Gumaste Sir**, for their continuous support, motivation, and encouragement in providing valuable opportunities to enhance our technical knowledge and professional skills.

Their guidance motivates me to remain consistent, curious, and committed to continuous learning and improvement.

---

## 🚀 What's Next?

### Day 07 – React.js

I am excited to explore React.js as the next milestone in my Full Stack Development learning journey.

My upcoming learning goals include:

- Understanding React.js fundamentals.
- Exploring component-based architecture.
- Learning JSX.
- Understanding reusable UI components.
- Exploring props and state.
- Developing dynamic and interactive user interfaces.

From frontend technologies and database fundamentals to Core Java and now React.js, every step is helping me develop a broader understanding of Full Stack Development.

---

## 💡 Personal Reflection

This mini task helped me connect theoretical knowledge with practical implementation and develop a stronger foundation in Java programming.

My focus is not only on completing assigned tasks but also on understanding the logic behind every program, improving my problem-solving abilities, and developing a professional approach towards software development.

I believe that consistency, curiosity, discipline, and continuous practice are essential for becoming a skilled developer.

Every day is an opportunity to learn something new, overcome challenges, and grow both technically and professionally.

---

## 🤝 Feedback & Suggestions

Feedback and suggestions are always welcome.

This repository is part of my continuous learning journey, and I look forward to improving my programming skills through practical experience, constructive feedback, and consistent learning.

---

⭐ If you find this repository helpful, feel free to explore the programs and share your suggestions.

### Learn. Practice. Build. Innovate. Grow. 🚀
