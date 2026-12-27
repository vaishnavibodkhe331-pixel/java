# java
A small Employee Management program that uses all four concepts
# Employee Management System (Java)

A simple console program that demonstrates core Object-Oriented Programming concepts in Java.

## Concepts Used

| Concept | Where it is applied |
|---|---|
| Inheritance | `Developer` and `Manager` extend `Employee`; `Intern` extends `Developer` (multilevel) |
| Constructor | Each class initialises its objects; child classes call `super(...)` |
| Static methods | `getEmployeeCount()` and `getCompanyName()` belong to the class |
| Instance methods | `calculateSalary()`, `displayDetails()` and `work()` belong to objects |
| Polymorphism (overriding) | `calculateSalary()` and `getRole()` behave differently in child classes |
| Polymorphism (overloading) | `work()` and `work(int hours)` |

## Class Hierarchy

```
Employee
├── Developer
│   └── Intern
└── Manager
```
