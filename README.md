# EmplyeeBenefitDetails
A Java-based Employee Benefits Management System showcasing OOP concepts such as interfaces, inheritance, encapsulation, and polymorphism. Calculates PF, gratuity, and leave benefits for TCS and Accenture using company-specific implementations.

# Employee Benefits Management System

A Java Object-Oriented Programming (OOP) project that demonstrates the implementation of interfaces, inheritance, encapsulation, constructors, and method overriding by simulating employee benefit calculations for different companies.

## Features

- Employee information management using getters and setters
- Government Rules interface (`GovtRules`)
- Company-specific implementation for:
  - TCS
  - Accenture
- Provident Fund (PF) calculation
- Employee and Employer PF contribution
- Leave policy display
- Gratuity calculation based on years of service
- Parameterized constructors
- Clean object-oriented design

---

## Project Structure

```
EmployeeBenefitsSystem/
│
├── GovtRules.java
├── EmployeeInfo.java
├── TCS.java
├── Accenture.java
└── employeeBenefitSystem.java
```

---

## OOP Concepts Used

- Classes and Objects
- Encapsulation
- Inheritance
- Interfaces
- Method Overriding
- Constructors
- Polymorphism

---

## Class Overview

### EmployeeInfo
Base class that stores:
- Employee ID
- Employee Name
- Department
- Designation
- Basic Salary

### GovtRules (Interface)

Defines the following methods:

```java
double calculateEmployeePF(double basicSalary);
String getLeaveDetails();
double calculateGratuityAmount(float yearsOfService, double basicSalary);
```

### TCS

Implements:
- Employee PF: 12%
- Employer PF: 8.33%
- Pension Fund: 3.67%
- Company-specific leave policy
- Gratuity calculation based on years of service

### Accenture

Implements:
- Employee PF: 12%
- Employer PF: 12%
- Company-specific leave policy
- Gratuity: Not Applicable

---

## Expected Output

The application displays:

- Employee Details
  - Employee ID
  - Name
  - Department
  - Designation
  - Basic Salary

- PF Contributions
  - Employee PF
  - Employer PF

- Leave Details

- Gratuity Amount (company-specific)

---

## How to Run

1. Clone the repository

```bash
git clone https://github.com/your-username/EmployeeBenefitsSystem.git
```

2. Open the project in your preferred Java IDE (IntelliJ IDEA, Eclipse, or VS Code).

3. Compile all Java files.

```bash
javac *.java
```

4. Run the employeeBenefitSystem class.

```bash
java employeeBenefitSystem
```

---

## Technologies Used

- Java
- Object-Oriented Programming (OOP)

---

## Learning Outcomes

This project demonstrates how to:

- Design interfaces for common business rules
- Reuse code through inheritance
- Override methods for company-specific implementations
- Apply encapsulation using getters and setters
- Build modular and maintainable Java applications

---

## Author

**Kuldeep Vaishnav**

B.Tech, IIT Delhi
