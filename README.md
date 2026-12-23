# Vehicle Management System

Assignment 2: Inheritance and Abstraction
Student: Zhigitzhanova Nazerke, group BDA-2601

## A. Project Overview
This is a small console program in Java that manages different vehicles and their drivers.

- **Inheritance:** `Car`, `Motorcycle` and `Truck` extend `Vehicle`.
- **Abstraction:** `Vehicle` is abstract and declares `startEngine()` and `stopEngine()`.
- **Association:** each vehicle holds a reference to a `Driver`, and one driver can have several vehicles. The drivers are created in `Main` and can exist without a vehicle, so in strict OOP terms this is aggregation.

## B. Class Hierarchy
```
Vehicle (abstract)
├── Car
│   └── ElectricCar
├── Motorcycle
└── Truck
```
- `Car`, `Motorcycle`, `Truck` are direct subclasses of `Vehicle`.
- `ElectricCar` is a direct subclass of `Car` and an indirect subclass of `Vehicle`.

**Overridden methods:** `startEngine()`, `stopEngine()` and `displayInfo()`. `ElectricCar` overrides `startEngine()` and `displayInfo()` and inherits `stopEngine()` from `Car`.

**Access modifiers:**
- `private`: fields such as `brand`, `driver`, `doors`
- `protected`: `year` and `getBrand()` in `Vehicle`
- default: `getName()` in `Driver`
- `public`: constructors and main methods of the classes

![UML diagram](docs/uml-diagram.png)

## C. How to Compile and Run
```
cd src
javac *.java
java Main
```

## D. Screenshots
![Program output](docs/screenshots/output.png)

## E. Reflection
Inheritance made the design simpler because the common data (brand, year, driver) is written only once in `Vehicle`. Each subclass adds only its own fields and calls `super(...)` in the constructor. Because all classes are vehicles, I could keep them in one `Vehicle[]` array and use one loop for all of them. Method overriding let every type start its engine and show information in its own way.

The difficult part was understanding the difference between `protected` and default access. Default members are visible only in the same package. Protected members are also visible in the same package, and additionally in subclasses from other packages. In this project all classes are in one package, so the difference is not visible in the output, and I had to think about how it would work with several packages.
