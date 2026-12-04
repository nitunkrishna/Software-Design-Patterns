# Builder Design Pattern – Car Manufacturing System

## 1. Introduction

The **Builder Design Pattern** is a Creational Design Pattern used to construct complex objects step by step.

It separates the construction of an object from its representation. This allows us to create different configurations of an object using the same construction process.

In this project, we implement the Builder Design Pattern using Java to simulate a car manufacturing system.

A user can customize a car by providing:
- Car Model
- Engine Type
- Sunroof Option

The program then constructs a Car object based on the user's choices.

## 2. Problem Statement

A car manufacturing company needs to manage the production of different car models with varying features and options.

The company wants to separate the construction of complex car objects from their representation and build different configurations of cars using the same construction process.

To solve this problem, we use the **Builder Design Pattern**.

## 3. Objectives

- To understand the Builder Design Pattern.
- To construct objects step by step.
- To separate object construction from object representation.
- To use Method Chaining for cleaner code.
- To create customized car objects based on user input.

## 4. How Does the Builder Pattern Work?

The Builder Pattern works by dividing the object creation process into several steps.

In this project, there are two main classes:

**1. Car (Product Class)**

The Car class represents the final object. It contains the properties of a car, such as model, engine, and sunroof.

**2. CarBuilder (Builder Class)**

The CarBuilder class is responsible for setting the car's properties and constructing the final Car object.

It provides the following methods:

| Method | Purpose |
|---|---|
| `setModel()` | Sets the car model |
| `setEngine()` | Sets the engine type |
| `setSunroof()` | Sets the sunroof option |
| `build()` | Creates and returns the final Car object |

## 5. Class Diagram

The following diagram illustrates the relationship between the Car and CarBuilder classes.

```mermaid
classDiagram
    class Car {
        +String model
        +String engine
        +boolean sunroof
        +Car(CarBuilder builder)
        +display()
    }

    class CarBuilder {
        +String model
        +String engine
        +boolean sunroof
        +setModel(String model) CarBuilder
        +setEngine(String engine) CarBuilder
        +setSunroof(boolean sunroof) CarBuilder
        +build() Car
    }

    CarBuilder ..> Car : Creates
    Car --> CarBuilder : Receives configuration
```

## 6. Program Workflow

The program follows these steps:

1. The program asks the user to enter the car model.
2. The user enters the engine type.
3. The program asks whether the user wants a sunroof.
4. The user selects `1` for Yes or `2` for No.
5. The `CarBuilder` object receives the user's choices.
6. The `build()` method creates a new Car object.
7. The `display()` method displays the final car configuration.

### Flowchart

```mermaid
flowchart TD
    A([Start]) --> B[Take Car Model]
    B --> C[Take Engine Type]
    C --> D[Ask for Sunroof Option]
    D --> E{User Choice}
    E -->|1 - Yes| F[Set Sunroof = true]
    E -->|2 - No| G[Set Sunroof = false]
    F --> H[Create CarBuilder Object]
    G --> H
    H --> I[Set Car Properties]
    I --> J[Call build Method]
    J --> K[Create Car Object]
    K --> L[Display Car Details]
    L --> M([End])
```

## 7. Important Concepts Used

### A. Method Chaining

Method Chaining allows us to call multiple methods on the same object in a single statement.

Example:

```java
Car c1=new CarBuilder()
        .setModel(model)
        .setEngine(engine)
        .setSunroof(sunroof)
        .build();
```

Instead of calling each method separately, we can call them one after another.

### B. return this

The `return this` statement returns the current Builder object.

Example:

```java
CarBuilder setModel(String model)
{
    this.model=model;
    return this;
}
```

It allows us to use Method Chaining.

### C. build() Method

The `build()` method creates the final Car object.

```java
Car build()
{
    return new Car(this);
}
```

Here, `this` refers to the current CarBuilder object.

### D. Constructor with Builder Parameter

The Car constructor receives the CarBuilder object and copies its values into the Car object.

```java
Car(CarBuilder builder)
{
    this.model=builder.model;
    this.engine=builder.engine;
    this.sunroof=builder.sunroof;
}
```

This separates the construction process from the final Car representation.

## 8. Example Input

```text
Enter Car Model: SUV
Enter Engine Type: Diesel
Do you want Sunroof?:
1. Yes
2. No
Enter your choice: 1
```

## 9. Expected Output

```text
Model: SUV
Engine: Diesel
Sunroof: true
-------------------
```

Another example:

**Input:**

```text
Enter Car Model: Sedan
Enter Engine Type: Petrol
Do you want Sunroof?:
1. Yes
2. No
Enter your choice: 2
```

**Output:**

```text
Model: Sedan
Engine: Petrol
Sunroof: false
-------------------
```

## 10. Advantages of Builder Pattern

- Simplifies the creation of complex objects.
- Improves code readability and maintainability.
- Supports different configurations of the same object.
- Reduces the need for multiple constructors.
- Makes it easier to handle optional properties.

## 11. Technologies Used

- Programming Language: Java
- IDE: Apache NetBeans
- Design Pattern: Builder Design Pattern

## 12. Conclusion

In this project, we successfully implemented the Builder Design Pattern using Java.

We created a Car object step by step using the CarBuilder class. The program accepts user input and constructs a customized car based on the selected features.

This implementation demonstrates how the Builder Design Pattern separates object construction from object representation and makes the object creation process more flexible and organized.