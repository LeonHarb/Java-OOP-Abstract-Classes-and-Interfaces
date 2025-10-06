# Java OOP – Abstract Classes and Interfaces

## 📘 Overview
This repository contains my solutions for **Assignment 7** from the Object-Oriented Programming course.  
The assignment focuses on using **abstract classes**, **inheritance**, and **interfaces** in Java to design flexible and reusable code.

The project includes two main challenges:
1. Implementing an abstract class for phone bill calculation.
2. Creating geometric shape classes that implement a comparison interface.

---

## 🧩 Challenge 1: Long-Distance Phone Bill

### Objective
Implement a subclass `LongDistanceBill` that extends the abstract class `PhoneBill`.  
The abstract class defines a method `calculateBill()` which computes the total bill using user-defined input values.

### Features
- Uses abstraction and inheritance to extend the `PhoneBill` class.  
- Calculates total bill using:
total = callRate * time + monthlyRate
- Accepts user input for:
- Call rate per minute
- Monthly rate
- Talk time in minutes  
- Outputs the computed monthly bill using formatted console output.

### Files
- `PhoneBill.java`
- `LongDistanceBill.java`
- `TestPhoneBill.java`

### Example Output
This program will calculate your phone bill for you
What is your call rate?
0.13
What is your monthly rate?
30
How many minutes did you talk?
638
Your monthly bill is $112.94


---

## 🔺 Challenge 2: Geometric Objects & Interfaces

### Objective
Design an interface and abstract classes that allow geometric objects to be compared by area using OOP principles.

### Files
- `Comparable.java`
- `GeometricObject.java`
- `Rectangle.java`
- `Circle.java`
- `TestGeometricObject.java`

### Requirements
- Define an **interface** `Comparable` with three methods:
  ```java
  boolean equals(Object obj);
  boolean isGreater(Object obj);
  boolean isLess(Object obj);
- Create an abstract class GeometricObject that defines shared structure and behavior.
- Implement two subclasses:
- Rectangle – defined by width and height
- Circle – defined by radius
- Implement the Comparable interface so geometric objects can be compared by their area.
- Demonstrate functionality in TestGeometricObject.java by comparing shapes.

--- 

## 🛠️ Technologies Used
- **Java SE 8+**
- **Object-Oriented Programming (OOP)**
- Abstract Classes and Methods  
- Interfaces and Polymorphism  
- Inheritance and Code Reuse  
- User Input Handling (Scanner)

---

## 🧠 Concepts Practiced
- Abstract Class Design and Implementation  
- Interface Creation and Usage  
- Polymorphism and Dynamic Method Binding  
- Class Hierarchies and Inheritance  
- Object Comparison using Interfaces  
- Data Encapsulation and Accessor Methods  
- Console Input/Output and Data Validation  

---

## 🚀 How to Run
1. Clone the repository:
   ```bash
   git clone https://github.com/LeonHarb/Java-OOP-Abstract-Classes-and-Interfaces.git

