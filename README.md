---

```md
# 🛒 Advanced Supermarket Management System (Java OOP + Docker)

## 📌 Overview

This project is an **Advanced Supermarket Management System** developed in Java as part of an Object-Oriented Programming (OOP) assignment.

It demonstrates a full real-world simulation of a supermarket system including:
- Product management
- Inventory handling
- Customer management
- Order processing
- Input validation
- Factory-based object creation
- Docker containerization

The system strictly follows OOP principles such as:
✔ Encapsulation  
✔ Abstraction  
✔ Inheritance  
✔ Polymorphism  

---

## 🏗️ Project Architecture

```

src/
├── AdditionalClasses
│   ├── Customer.java
│   ├── InputValidator.java
│   ├── Order.java
│   └── ProductFactory.java
│
├── CoreProductStructure
│   ├── Product.java
│   ├── InventoryManager.java
│   └── Sellable.java
│
├── Main
│   └── SuperMarketSystem.java
│
└── ProductCategories
├── FoodProduct.java
├── BeverageProduct.java
├── ElectronicProduct.java
├── ClothingProduct.java
├── CleaningProduct.java
└── PersonalCareProduct.java

````

---

## ⚙️ Technologies Used

- Java (OOP - JDK 17 compatible)
- Docker
- Git & GitHub
- Command Line Compilation (javac)

---

## 🧠 OOP Concepts Demonstrated

### ✔ Encapsulation
All attributes are private with getters and setters.

### ✔ Abstraction
Implemented using abstract class `Product`.

### ✔ Interface
`Sellable` interface defines contract for sales operations.

### ✔ Inheritance
All product categories extend `InventoryManager`.

### ✔ Polymorphism
- Method overriding in subclasses
- Factory pattern for object creation

### ✔ Constructor Usage
- Default constructors
- Parameterized constructors

---

## 🧩 System Features

- Add and manage products
- Handle multiple product categories
- Create customers and orders
- Validate user input using `InputValidator`
- Generate sales transactions
- Calculate total price and discounts
- Factory-based product creation

---

## 🔐 Validation System

The system handles real-world invalid inputs such as:
- Empty inputs
- Negative numbers
- Wrong data types
- Invalid product categories
- Duplicate IDs
- Invalid formats (phone numbers, IDs)

All errors are handled with meaningful messages and re-prompting until valid input is provided.

---

## 🚀 How to Run the Project

### 🖥️ 1. Run with Java (Local Execution)

Compile:
```bash
javac --release 17 -d out src\AdditionalClasses\*.java src\CoreProductStructure\*.java src\Main\*.java src\ProductCategories\*.java
````

Create JAR:

```bash
jar cfe app.jar Main.SuperMarketSystem -C out .
```

Run:

```bash
java -jar app.jar
```

---

## 🐳 2. Run with Docker

Build Docker image:

```bash
docker build -t supermarket-app .
```

Run container (interactive mode required for user input):

```bash
docker run -it supermarket-app
```

---

## 📦 Docker Configuration

This project uses:

```
eclipse-temurin:17-jdk
```

Docker ensures the system runs in a consistent environment regardless of OS.

---

## 👨‍💻 Main Features Flow

1. User enters product details
2. System validates input
3. Product is created using `ProductFactory`
4. Customer details are collected
5. Order is created
6. Sale is processed using `Sellable` interface
7. System outputs:

   * Product details
   * Customer details
   * Order summary

---

## 🧪 Error Handling

The system is designed to handle:

* Invalid inputs
* Empty fields
* Incorrect formats
* Runtime exceptions

It ensures continuous prompting until valid input is provided.

---

## 👨‍🎓 Author

* GitHub: [IREMBERE](https://github.com/IREMBERE)
* Project: Advanced Supermarket Management System
* Institution: AUCA
* Course: Object-Oriented Programming (Java)

---

## 📌 Submission Details

This project includes:
✔ Java OOP implementation
✔ Docker containerization
✔ GitHub version control
✔ Full system simulation of a supermarket

---

## 🏁 Conclusion

This system demonstrates a complete application of advanced OOP principles in Java combined with modern development practices like Docker and GitHub version control. It simulates real-world business logic in a structured and scalable way.

```

---
```
