# Builder Design Pattern in Java

A simple Java implementation of the **Builder Design Pattern** using a Car Manufacturing System.

This program demonstrates how complex objects can be constructed step by step by separating the object construction process from its final representation.

Users can customize a car by selecting its model, engine type, and sunroof option without directly handling the internal object construction process.

---

## 1. What is the Builder Design Pattern?

The **Builder Pattern** is a creational design pattern that separates the construction of a complex object from its representation. It allows the same construction process to create different representations of an object.

For example, in a car manufacturing system, different customers may want different car configurations:

- Different Car Models
- Different Engine Types
- With or Without Sunroof

Instead of creating multiple constructors for every possible combination of car features, the Builder Pattern allows us to construct objects step by step.

### Why do we use Builder Pattern?

Without Builder Pattern, we might use multiple constructors or directly assign values to an object's properties.

As the number of properties increases, object construction becomes more complicated and difficult to maintain.

Builder Pattern solves this problem by:

- Separating object construction from object representation.
- Allowing complex objects to be constructed step by step.
- Supporting different configurations of the same object.
- Reducing the need for multiple constructors.
- Improving code readability and maintainability.
- Making optional properties easier to handle.

### Key Components of the Builder Design Pattern

1. **Product**
   - **Role:** Represents the final object that needs to be constructed. It contains the properties and behaviors of the object.
   - **In this program:** `Car` (contains `model`, `engine`, and `sunroof` properties and provides a `display()` method).

2. **Builder (Interface)**
   - **Role:** Defines the common methods required to construct the Product. It provides a standard interface for different Concrete Builders.
   - **In this program:** `CarBuilder` (declares `setModel()`, `setEngine()`, `setSunroof()`, and `build()` methods).

3. **Concrete Builder**
   - **Role:** Implements the Builder interface and provides the actual implementation of the object construction methods. It maintains the object's configuration and creates the final Product.
   - **In this program:** `ConcreteCarBuilder` (stores the car properties, implements the setter methods, and creates the final Car object through `build()`).

4. **Director**
   - **Role:** Controls the sequence of construction steps. It uses the Builder interface to define how the Product should be constructed without knowing the internal implementation of the Concrete Builder.
   - **In this program:** `CarDirector` (calls `setModel()`, `setEngine()`, `setSunroof()`, and `build()` in sequence through `constructCar()`).

5. **Client**
   - **Role:** Initiates the construction process. It creates the Concrete Builder and Director, provides the required input, and requests the Director to construct the Product.
   - **In this program:** `BuilderPattern` (`main` method), which takes user input, creates the builder and director objects, and receives the final Car object).

---

## 2. Program Overview

This program implements a simple Car Manufacturing System using Java and the Builder Design Pattern.

The program allows users to:

1. Enter a car model.
2. Enter an engine type.
3. Select whether the car should have a sunroof.
4. Construct a customized Car object using the Builder Pattern.
5. Display the final car configuration.

### Available Car Options

| Property | Description |
|---|---|
| Model | Name or type of the car |
| Engine | Type of engine |
| Sunroof | Whether the car has a sunroof |

---

## 3. Program Structure

The program contains the following components:

| Component | Responsibility |
|---|---|
| `Car` | Represents the final Product. |
| `CarBuilder` | Defines the common interface for constructing a Car. |
| `ConcreteCarBuilder` | Implements the Builder interface and constructs the Car object. |
| `CarDirector` | Controls the sequence of the construction process. |
| `BuilderPattern` | Contains the main method and handles user input. |

---

## 4. UML Class Diagram

The following diagram represents the structure and relationships between the five components used in this program.

```mermaid
classDiagram
    class Car {
        +String model
        +String engine
        +boolean sunroof
        +Car(ConcreteCarBuilder builder)
        +display() void
    }

    class CarBuilder {
        <<interface>>
        +setModel(String model) CarBuilder
        +setEngine(String engine) CarBuilder
        +setSunroof(boolean sunroof) CarBuilder
        +build() Car
    }

    class ConcreteCarBuilder {
        +String model
        +String engine
        +boolean sunroof
        +setModel(String model) CarBuilder
        +setEngine(String engine) CarBuilder
        +setSunroof(boolean sunroof) CarBuilder
        +build() Car
    }

    class CarDirector {
        +constructCar(CarBuilder builder, String model, String engine, boolean sunroof) Car
    }

    class BuilderPattern {
        +main(String[] args) void
    }

    CarBuilder <|.. ConcreteCarBuilder : implements
    ConcreteCarBuilder ..> Car : creates
    CarDirector --> CarBuilder : uses
    BuilderPattern --> ConcreteCarBuilder : creates
    BuilderPattern --> CarDirector : creates
    BuilderPattern ..> Car : receives
```

### Understanding the Diagram

- `Car` represents the final Product that will be constructed.
- `CarBuilder` is an interface that defines the required construction methods.
- `ConcreteCarBuilder` implements the `CarBuilder` interface and provides the actual construction logic.
- `CarDirector` uses the Builder interface to control the construction sequence.
- `BuilderPattern` acts as the Client and initiates the object construction process.

The Client does not construct the Car object directly. Instead, it requests the Director to construct the object using the Builder.

---

## 5. How Does the Program Work?

The program follows these steps:

### Step 1: Create the Product Class

```java
class Car
{
    String model;
    String engine;
    boolean sunroof;

    Car(ConcreteCarBuilder builder)
    {
        this.model = builder.model;
        this.engine = builder.engine;
        this.sunroof = builder.sunroof;
    }

    void display()
    {
        System.out.println("Model: " + model);
        System.out.println("Engine: " + engine);
        System.out.println("Sunroof: " + sunroof);
    }
}
```

The `Car` class represents the final Product.

- It contains the properties of a car.
- Its constructor receives a `ConcreteCarBuilder` object.
- It copies the configured values from the builder into the final Car object.
- The `display()` method shows the car's details.

### Step 2: Define the Builder Interface

```java
interface CarBuilder
{
    CarBuilder setModel(String model);
    CarBuilder setEngine(String engine);
    CarBuilder setSunroof(boolean sunroof);
    Car build();
}
```

The `CarBuilder` interface defines the methods required to construct a Car object.

It provides four methods:

| Method | Purpose |
|---|---|
| `setModel()` | Sets the car model. |
| `setEngine()` | Sets the engine type. |
| `setSunroof()` | Sets the sunroof option. |
| `build()` | Creates and returns the final Car object. |

The interface does not provide the actual implementation of these methods. The Concrete Builder implements them.

### Step 3: Implement the Concrete Builder

```java
class ConcreteCarBuilder implements CarBuilder
{
    String model;
    String engine;
    boolean sunroof;

    public CarBuilder setModel(String model)
    {
        this.model = model;
        return this;
    }

    public CarBuilder setEngine(String engine)
    {
        this.engine = engine;
        return this;
    }

    public CarBuilder setSunroof(boolean sunroof)
    {
        this.sunroof = sunroof;
        return this;
    }

    public Car build()
    {
        return new Car(this);
    }
}
```

The `ConcreteCarBuilder` class implements the `CarBuilder` interface.

Its responsibilities include:

- Storing the car's configuration.
- Setting the model, engine, and sunroof properties.
- Returning the current builder object using `return this`.
- Creating the final Car object using the `build()` method.

The `build()` method passes the current Concrete Builder object to the Car constructor and returns the completed Car object.

### Step 4: Create the Director Class

```java
class CarDirector
{
    Car constructCar(CarBuilder builder, String model,
                     String engine, boolean sunroof)
    {
        return builder
            .setModel(model)
            .setEngine(engine)
            .setSunroof(sunroof)
            .build();
    }
}
```

The `CarDirector` class controls the object construction process.

It receives a Builder object and the required car configuration.

The `constructCar()` method performs the following operations:

1. Calls `setModel()` to set the car model.
2. Calls `setEngine()` to set the engine type.
3. Calls `setSunroof()` to configure the sunroof.
4. Calls `build()` to create the final Car object.
5. Returns the completed Car object.

The Director does not create the Product directly. It delegates the construction process to the Builder.

### Step 5: Implement the Client Class

```java
public class BuilderPattern
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Car Model: ");
        String model = sc.nextLine();

        System.out.print("Enter Engine Type: ");
        String engine = sc.nextLine();

        System.out.println("Do you want Sunroof?:\n1. Yes\n2. No");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        boolean sunroof = (choice == 1);

        CarBuilder builder = new ConcreteCarBuilder();

        CarDirector director = new CarDirector();

        Car c1 = director.constructCar(
            builder, model, engine, sunroof
        );

        c1.display();

        sc.close();
    }
}
```

The `BuilderPattern` class acts as the Client.

Its responsibilities include:

- Taking car configuration details from the user.
- Creating a `ConcreteCarBuilder` object.
- Creating a `CarDirector` object.
- Passing the Builder and user-provided values to the Director.
- Receiving the final Car object.
- Displaying the car's details.

The Client interacts with the Director to initiate the construction process rather than manually constructing the Car object.

---

## 6. Program Workflow Diagram

The following flowchart illustrates the complete execution process.

```mermaid
flowchart TD
    A([Start]) --> B[/Enter Car Model/]
    B --> C[/Enter Engine Type/]
    C --> D[/Select Sunroof Option/]

    D --> E{User Choice}
    E -->|1 - Yes| F[Set Sunroof = true]
    E -->|2 - No| G[Set Sunroof = false]

    F --> H[Create ConcreteCarBuilder]
    G --> H

    H --> I[Create CarDirector]
    I --> J[Call constructCar]
    J --> K[Set Model]
    K --> L[Set Engine]
    L --> M[Set Sunroof]
    M --> N[Call build Method]
    N --> O[Create Car Object]
    O --> P[Return Car Object to Client]
    P --> Q[Display Car Details]
    Q --> R([End])
```

---

## 7. Important Concepts Used in This Program

| Concept | Explanation |
|---|---|
| Interface | Defines a common structure for the Builder implementation. |
| Encapsulation | Keeps the object construction process separate from the final Product representation. |
| Abstraction | The Client and Director interact with the Builder interface without depending on its internal implementation. |
| Polymorphism | The Concrete Builder implements the common Builder interface and can be referenced through it. |
| Method Chaining | Allows multiple builder methods to be called sequentially in a single statement. |
| `return this` | Returns the current builder object to support Method Chaining. |
| Object Composition | The Product receives its configuration from the Builder object during construction. |
| Separation of Concerns | Each component has a specific responsibility in the object construction process. |

---

## 8. Example Output

### Example 1: Car with Sunroof

```text
Enter Car Model: SUV
Enter Engine Type: Diesel
Do you want Sunroof?:
1. Yes
2. No
Enter your choice: 1

Model: SUV
Engine: Diesel
Sunroof: true
-------------------
```

### Example 2: Car without Sunroof

```text
Enter Car Model: Sedan
Enter Engine Type: Petrol
Do you want Sunroof?:
1. Yes
2. No
Enter your choice: 2

Model: Sedan
Engine: Petrol
Sunroof: false
-------------------
```

---

## 9. Advantages of Builder Pattern

1. **Step-by-Step Construction:** Complex objects can be constructed gradually by setting individual properties.

2. **Separation of Concerns:** The construction process is separated from the final Product representation.

3. **Flexibility:** Different configurations of the same object can be created using the same Builder interface.

4. **Maintainability:** Each component has a specific responsibility, making the code easier to understand and maintain.

5. **Method Chaining:** Multiple configuration methods can be called in a single statement, improving code readability.

6. **Reusability:** The same construction process can be reused to create different configurations of an object.

7. **Optional Properties:** Optional properties can be configured without requiring multiple constructors.

---

## 10. Technologies Used

- Programming Language: Java
- IDE: Apache NetBeans
- Design Pattern: Builder Design Pattern

---

## 11. Conclusion

This program demonstrates how the **Builder Design Pattern** can be implemented in Java using a Car Manufacturing System.

We implemented five main components: Product, Builder, Concrete Builder, Director, and Client.

The Client collects user input and requests the Director to construct a Car object. The Director controls the construction sequence through the Builder interface, while the Concrete Builder performs the actual object construction.

This implementation demonstrates how the Builder Design Pattern separates object construction from object representation and provides a flexible, organized, and maintainable approach to creating complex objects.

---