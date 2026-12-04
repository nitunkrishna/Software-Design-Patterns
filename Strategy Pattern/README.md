# Strategy Design Pattern in Java

A simple Java implementation of the **Strategy Design Pattern** using a Payment Processing System.

This program demonstrates how different payment methods can be implemented and selected dynamically at runtime without changing the payment processor's internal code.

---

## 1. What is the Strategy Design Pattern?

The **Strategy Pattern** is a behavioral design pattern that enables selecting an algorithm's behavior at runtime. Instead of implementing a single algorithm directly, code receives run-time instructions as to which in a family of algorithms to use.

For example, in an online payment system, a customer may choose different payment methods:

- Credit Card
- PayPal
- Cryptocurrency

Although all these methods perform the same general task (making a payment), their internal implementations are different.

Instead of writing all payment logic inside one class, Strategy Pattern separates each payment method into its own class.

### Why do we use Strategy Pattern?

Without Strategy Pattern, we might use multiple `if-else` or `switch` statements inside a single class to handle different payment methods.

As the number of payment methods increases, the code becomes more complicated and difficult to maintain.

Strategy Pattern solves this problem by:

- Separating different algorithms into individual classes.
- Making algorithms interchangeable.
- Reducing complex conditional statements inside the main business logic.
- Improving code reusability and maintainability.
- Following the Open/Closed Principle.

### Key Components of the Strategy Design Pattern

1. **Strategy (Interface)**
   - **Role:** Declares a common method signature for all interchangeable algorithms, allowing the Context to call any implementation uniformly without knowing its internal details.
   - **In this program:** `PaymentStrategy` (defines `void pay(double amount);`).

2. **Concrete Strategies**
   - **Role:** Individual classes that implement the Strategy interface, each encapsulating a distinct algorithm or behavior.
   - **In this program:** `CreditCardPayment`, `PayPalPayment`, and `CryptoPayment`.

3. **Context**
   - **Role:** Holds a reference to a Strategy object, receives it via constructor or setter injection, and delegates execution to the strategy rather than hardcoding conditional (`if-else` or `switch`) logic internally.
   - **In this program:** `PaymentProcessor` (stores `private PaymentStrategy strategy` and invokes `strategy.pay(amount)` inside `processPayment()`).

4. **Client**
   - **Role:** Decides which Concrete Strategy to use at runtime, instantiates it, and passes it to the Context.
   - **In this program:** `StrategyPattern` (`main` method), which reads the user's `choice`, creates the corresponding payment object, and injects it into `new PaymentProcessor(...)`.

---

## 2. Program Overview

This project implements a simple Payment Processing System using Java.

The program allows users to:

1. Enter a payment amount.
2. Select a payment method.
3. Process the payment using the selected strategy.
4. Display the payment confirmation message.

### Available Payment Methods

| Option | Payment Method |
|---|---|
| 1 | Credit Card |
| 2 | PayPal |
| 3 | Cryptocurrency |

---

## 3. Program Structure

The program contains the following components:

| Component | Responsibility |
|---|---|
| `PaymentStrategy` | Defines the common payment interface. |
| `CreditCardPayment` | Implements payment using a Credit Card. |
| `PayPalPayment` | Implements payment using PayPal. |
| `CryptoPayment` | Implements payment using Cryptocurrency. |
| `PaymentProcessor` | Executes the selected payment strategy. |
| `StrategyPattern` | Contains the main method and handles user input. |

---

## 4. UML Class Diagram

The following diagram represents the structure and relationships between the classes used in this project.

```mermaid
classDiagram
    class PaymentStrategy {
        <<interface>>
        +pay(double amount) void
    }

    class CreditCardPayment {
        +pay(double amount) void
    }

    class PayPalPayment {
        +pay(double amount) void
    }

    class CryptoPayment {
        +pay(double amount) void
    }

    class PaymentProcessor {
        -PaymentStrategy strategy
        +PaymentProcessor(PaymentStrategy strategy)
        +processPayment(double amount) void
    }

    class StrategyPattern {
        +main(String[] args) void
    }

    PaymentStrategy <|.. CreditCardPayment
    PaymentStrategy <|.. PayPalPayment
    PaymentStrategy <|.. CryptoPayment

    PaymentProcessor o--> PaymentStrategy : uses
    StrategyPattern ..> PaymentProcessor : creates
```

### Understanding the Diagram

- `PaymentStrategy` is an interface that defines a common payment method.
- `CreditCardPayment`, `PayPalPayment`, and `CryptoPayment` implement the `PaymentStrategy` interface.
- `PaymentProcessor` maintains a reference to the `PaymentStrategy` interface.
- `StrategyPattern` creates the appropriate payment strategy based on the user's choice.

All payment methods follow the same interface, but each class provides its own implementation.

---

## 5. How Does the Program Work?

The program follows these steps:

### Step 1: Define the Strategy Interface

```java
interface PaymentStrategy
{
    void pay(double amount);
}
```

The `PaymentStrategy` interface defines a common method called `pay()`.

Every payment method must implement this method.

This ensures that all payment strategies follow the same structure.

### Step 2: Implement Concrete Strategies

Three different classes implement the `PaymentStrategy` interface.

**CreditCardPayment**

```java
class CreditCardPayment implements PaymentStrategy
{
    @Override
    public void pay(double amount)
    {
        System.out.println("Paid " + amount + " using Credit Card.");
    }
}
```

**PayPalPayment**

```java
class PayPalPayment implements PaymentStrategy
{
    @Override
    public void pay(double amount)
    {
        System.out.println("Paid " + amount + " using PayPal.");
    }
}
```

**CryptoPayment**

```java
class CryptoPayment implements PaymentStrategy
{
    @Override
    public void pay(double amount)
    {
        System.out.println("Paid " + amount + " using Cryptocurrency.");
    }
}
```

Each class provides its own implementation of the `pay()` method.

Therefore, the same method behaves differently depending on the selected strategy.

### Step 3: Create the PaymentProcessor Class

```java
class PaymentProcessor
{
    private PaymentStrategy strategy;

    public PaymentProcessor(PaymentStrategy strategy)
    {
        this.strategy = strategy;
    }

    public void processPayment(double amount)
    {
        strategy.pay(amount);
    }
}
```

This is the most important part of the Strategy Pattern implementation.

- `strategy` is a reference variable of the `PaymentStrategy` interface.
- The constructor receives a concrete payment strategy.
- `processPayment()` calls the `pay()` method of the selected strategy.

Notice that `PaymentProcessor` does not need to know whether the payment is made through Credit Card, PayPal, or Cryptocurrency.

It only knows that the selected object implements `PaymentStrategy`.

This is called **programming to an interface rather than an implementation**.

### Step 4: Select the Payment Strategy

Inside the `main()` method, the user selects a payment method.

```java
if(choice==1)
    processor=new PaymentProcessor(new CreditCardPayment());

else if(choice==2)
    processor=new PaymentProcessor(new PayPalPayment());

else if(choice==3)
    processor=new PaymentProcessor(new CryptoPayment());
```

Depending on the user's choice, a different payment strategy object is created and passed to the `PaymentProcessor` constructor.

### Step 5: Execute the Selected Strategy

```java
processor.processPayment(amount);
```

This statement executes the selected payment strategy.

Internally:

```java
strategy.pay(amount);
```

Java uses runtime polymorphism to call the overridden `pay()` method of the actual strategy object.

---

## 6. Program Workflow Diagram

The following flowchart illustrates the complete execution process.

```mermaid
flowchart TD
    A([Start]) --> B[/Enter Payment Amount/]
    B --> C[/Select Payment Method/]
    C --> D{User Choice}

    D -->|1| E[Create CreditCardPayment]
    D -->|2| F[Create PayPalPayment]
    D -->|3| G[Create CryptoPayment]
    D -->|Invalid| H[Display Error Message]

    E --> I[Pass Strategy to PaymentProcessor]
    F --> I
    G --> I

    I --> J[Call processPayment]
    J --> K[Execute Selected pay Method]
    K --> L[Display Payment Confirmation]
    L --> M([End])

    H --> M
```

---

## 7. Example Output

### Example 1: Credit Card Payment

```text
Enter payment amount: 1500

Select Payment Method:
1. Credit Card
2. PayPal
3. Cryptocurrency
Enter your choice: 1

Paid 1500.0 using Credit Card.
```

### Example 2: PayPal Payment

```text
Enter payment amount: 2500

Select Payment Method:
1. Credit Card
2. PayPal
3. Cryptocurrency
Enter your choice: 2

Paid 2500.0 using PayPal.
```

### Example 3: Cryptocurrency Payment

```text
Enter payment amount: 5000

Select Payment Method:
1. Credit Card
2. PayPal
3. Cryptocurrency
Enter your choice: 3

Paid 5000.0 using Cryptocurrency.
```

### Example 4: Invalid Payment Method

```text
Enter payment amount: 1000

Select Payment Method:
1. Credit Card
2. PayPal
3. Cryptocurrency
Enter your choice: 5

Enter Correct Method
```

---

## 8. Key Concepts Used in This Project

| Concept | Explanation |
|---|---|
| Interface | Defines a common structure for all payment strategies. |
| Encapsulation | Each payment algorithm is separated into its own class. |
| Polymorphism | Different implementations execute through the same interface. |
| Composition | `PaymentProcessor` contains a reference to a payment strategy. |
| Runtime Strategy Selection | The payment method is selected dynamically based on user input. |

---

## 9. Advantages of Strategy Pattern

1. **Flexibility:** Different strategies can be selected at runtime.
2. **Maintainability:** Each payment method has its own implementation.
3. **Extensibility:** New payment methods can be added without modifying the existing payment implementations.
4. **Code Reusability:** The same `PaymentProcessor` can work with different payment strategies.
5. **Loose Coupling:** The payment processor depends on an interface rather than concrete payment classes.

### Example: Adding a New Payment Method

Suppose we want to add a new payment method called `BankTransferPayment`.

We only need to implement the existing interface:

```java
class BankTransferPayment implements PaymentStrategy
{
    @Override
    public void pay(double amount)
    {
        System.out.println("Paid " + amount + " using Bank Transfer.");
    }
}
```

The new strategy can then be passed to the existing `PaymentProcessor`.

The internal payment processing logic does not need to change.

---

## 10. Conclusion

This project demonstrates how the **Strategy Design Pattern** can be used to implement a flexible payment processing system in Java.

By defining a common interface and implementing different payment strategies, the program allows users to select and execute different payment methods without changing the internal logic of the `PaymentProcessor` class.