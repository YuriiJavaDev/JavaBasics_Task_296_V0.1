# Virtual Pet: Inheritance Fundamentals (JavaBasics_Task_296_V0.1)

## 📖 Description
The core of Object-Oriented Programming is the ability to build specific objects based on general templates. This project demonstrates **Basic Inheritance** by modeling a virtual pet. The `Animal` class provides the foundational structure—a name and a feeding action—while the `Dog` class inherits these capabilities. This ensures that any `Dog` object is automatically an `Animal`, possessing all its data and logic without redundant declarations.

## 📋 Requirements Compliance
- **Superclass Definition**: Established `Animal` with a `petName` field and an `eat()` method.
- **Subclass Extension**: Created `Dog` using the `extends` keyword to inherit from `Animal`.
- **Field Access**: Demonstrated direct assignment to an inherited field from a subclass instance.
- **Method Invocation**: Verified that calling an inherited method correctly uses the subclass's state.
- **Clean Architecture**: Followed professional package decomposition for improved maintainability.

## 🚀 Architectural Stack
- Java 8+ (Inheritance, Class Hierarchies, Field Access)

## 🏗️ Implementation Details
- **Animal**: The base template for all pets in the system.
- **Dog**: A specific implementation of a pet.
- **PetLauncherApp**: The entry point for interacting with the virtual dog.

## 📋 Expected result
```text
Bobik eats.
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_296/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── app/
    │                 │   └── PetLauncherApp.java
    │                 └── animal/
    │                     ├── dog/
    │                     │   └── Dog.java
    │                     └── Animal.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.animal.dog.Dog;

public class PetLauncherApp {

    public static void main(String[] args) {

        Dog bobik = new Dog();

        bobik.petName = "Bobik";

        bobik.eat();
    }
}
```
```java
package com.yurii.pavlenko.animal;

public class Animal {

    public String petName;

    public void eat() {
        System.out.println(petName + " eats.");
    }
}
```
```java
package com.yurii.pavlenko.animal.dog;

import com.yurii.pavlenko.animal.Animal;

public class Dog extends Animal {
    // Inherits petName and eat() automatically
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
