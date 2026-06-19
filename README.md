# Java Banking System

## Overview

This project is a simple Banking Management System developed using Java and Object-Oriented Programming (OOP) principles.

The system allows a bank to manage customers and their accounts while demonstrating core OOP concepts such as inheritance, abstraction, polymorphism, encapsulation, static members, and abstract classes.

---

## Features

* Create different account types
* Deposit money into accounts
* Withdraw money from accounts
* Enforce minimum balance rules
* Calculate account interest
* Manage bank customers
* Display customer account information
* Display bank information

---

## OOP Concepts Implemented

### Abstraction

The `Account` class is implemented as an abstract class and defines common account behavior.

### Inheritance

Different account types inherit from the `Account` class.

Examples:

* SavingsAccount
* CurrentAccount

### Polymorphism

Account objects are handled through the parent `Account` reference.

Example:

```java
Account acc1 = new SavingsAccount(...);
Account acc2 = new CurrentAccount(...);
```

### Encapsulation

Class attributes are declared private and accessed through methods.

### Static Members

The bank name is stored as a static variable shared across all bank instances.

### Final Members

The project uses final constants and methods to enforce business rules.

---

## Project Structure

```text
Account.java
SavingsAccount.java
CurrentAccount.java
Customer.java
Bank.java
```

---

## Main Classes

### Account

Abstract parent class that provides:

* Deposit operation
* Withdraw operation
* Balance management
* Minimum balance rule
* Abstract interest calculation

### SavingsAccount

Represents savings accounts with interest calculation.

### CurrentAccount

Represents current accounts.

### Customer

Stores customer information and account details.

### Bank

Manages customers and demonstrates the system functionality.

---

## Sample Operations

* Add customers
* Deposit funds
* Withdraw funds
* Calculate interest
* Display customer information
* Display bank information

---

## Technologies Used

* Java
* Object-Oriented Programming (OOP)

---

## Learning Outcomes

Through this project I practiced:

* Class Design
* Abstract Classes
* Inheritance
* Polymorphism
* Encapsulation
* Static Members
* Final Methods and Constants
* Object Arrays
* Basic Banking Business Logic

---

## Author

Mohammed

Computer Science Student
