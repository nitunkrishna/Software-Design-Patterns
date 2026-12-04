# Flyweight Design Pattern – Hotel Room Booking System

## 1. Introduction

The **Flyweight Design Pattern** is a Structural Design Pattern that minimizes memory usage by sharing common data among multiple objects instead of creating separate objects for each instance.

It is useful when an application needs to handle a large number of similar objects that share common information.

### Real-World Example

Consider an online hotel booking system where thousands of hotel rooms exist.

Many rooms may have the same:
- Room Type (Standard, Deluxe, Suite)
- Room Price

Instead of creating separate objects containing the same information for every room, the Flyweight Pattern allows multiple rooms to share a single object containing their common information.

Each room can still maintain its own unique information, such as:
- Room Number
- Availability Status

This reduces unnecessary object creation and memory consumption.

---

## 2. How Does the Flyweight Pattern Work?

The Flyweight Pattern separates object data into two categories:

### A. Intrinsic State

Intrinsic State refers to the common information shared among multiple objects.

In this project:
- Room Type
- Room Price

### B. Extrinsic State

Extrinsic State refers to the information that is unique to each object and is provided from outside the shared Flyweight object.

In this project:
- Room Number
- Availability Status

### Example

Suppose a hotel has two Standard rooms.

Both rooms share the same RoomType object:

- Room 101: Standard, 2000
- Room 102: Standard, 2000

However, their room numbers and availability statuses are different.

Therefore, they can share common information without sharing their individual room details.

---

## 3. Reference Diagram

### Flyweight Pattern Class Diagram

```mermaid
classDiagram
    class RoomType {
        +String type
        +double price
        +RoomType(type, price)
        +display(roomNumber, available)
    }

    class RoomFactory {
        +ArrayList~RoomType~ rooms
        +getRoom(type, price) RoomType
    }

    class FlyweightPattern {
        +main(args)
    }

    RoomFactory o--> RoomType : Stores and reuses
    FlyweightPattern --> RoomFactory : Creates and requests
    FlyweightPattern --> RoomType : Uses returned objects
```

### Object Sharing Diagram

```text
                 RoomFactory
                      |
                ArrayList rooms
                      |
          +-----------+-----------+
          |                       |
      Standard                  Deluxe
      Price: 2000              Price: 3500
          |                       |
      +---+---+                   |
      |       |                   |
     r1      r2                  r3
      |       |                   |
   Room 101 Room 102           Room 201
   Available Available         Available
     True     False               True
```

Here, `r1` and `r2` reference the same Standard RoomType object, while `r3` references a different Deluxe RoomType object.

---

## 4. Class Responsibilities

This project contains three classes.

| Class | Responsibility |
|---|---|
| RoomType | Stores common room information such as type and price. |
| RoomFactory | Searches for existing objects and reuses them. If no matching object exists, it creates a new one. |
| FlyweightPattern | Contains the main method and demonstrates the Flyweight Pattern. |

### RoomType Class

The `RoomType` class represents the Flyweight object.

It stores:
- `type`
- `price`

The `display()` method receives the room number and availability status as parameters and displays the complete room information.

### RoomFactory Class

The `RoomFactory` class manages the shared RoomType objects.

It uses an `ArrayList` to store previously created objects.

The `getRoom()` method performs two main operations:

1. Searches the ArrayList for an existing object with the same room type and price.
2. Returns the existing object if found. Otherwise, creates a new object, stores it in the ArrayList, and returns it.

This prevents unnecessary object creation.

### FlyweightPattern Class

The `FlyweightPattern` class contains the `main()` method.

It:
- Creates a RoomFactory object.
- Requests different room types.
- Displays room information.
- Verifies object sharing using the `==` operator.

---

## 5. Code Explanation

### Step 1: Creating RoomFactory

```java
RoomFactory factory=new RoomFactory();
```

An instance of RoomFactory is created to manage the shared RoomType objects.

### Step 2: Requesting Room Objects

```java
RoomType r1=factory.getRoom("Standard", 2000);
RoomType r2=factory.getRoom("Standard", 2000);
RoomType r3=factory.getRoom("Deluxe", 3500);
```

- `r1`: Creates a new Standard RoomType object because no matching object exists.
- `r2`: Reuses the existing Standard RoomType object.
- `r3`: Creates a new Deluxe RoomType object because it does not exist.

Therefore, only two RoomType objects are created instead of three.

### Step 3: Displaying Room Information

```java
r1.display(101, true);
r2.display(102, false);
r3.display(201, true);
```

Each call displays the shared room information along with individual room details.

Although `r1` and `r2` share the same RoomType object, they receive different room numbers and availability statuses.

### Step 4: Verifying Object Sharing

```java
System.out.println(r1==r2);
```

The `==` operator checks whether two reference variables point to the same object.

Since `r1` and `r2` reference the same Standard RoomType object, the result is:

```text
true
```

---

## 6. Dry Run

| Method Call | Action | Total Objects |
|---|---|---:|
| `getRoom("Standard", 2000)` | Creates Standard object | 1 |
| `getRoom("Standard", 2000)` | Reuses Standard object | 1 |
| `getRoom("Deluxe", 3500)` | Creates Deluxe object | 2 |

At the end:
- `r1` and `r2` reference the same object.
- `r3` references a different object.
- Total RoomType objects created: 2.

---

## 7. Expected Output

```text
Room: 101
Type: Standard
Price: 2000.0
Available: true

Room: 102
Type: Standard
Price: 2000.0
Available: false

Room: 201
Type: Deluxe
Price: 3500.0
Available: true

true
```

---

## 8. Advantages of Flyweight Pattern

1. Reduces memory consumption by sharing common data.
2. Avoids unnecessary object creation.
3. Improves memory efficiency when handling large numbers of similar objects.
4. Promotes object reusability.

## 9. Conclusion

The Flyweight Design Pattern is implemented in this hotel room booking system to reduce memory consumption by sharing common room information, such as room type and price.

The RoomFactory class searches for existing RoomType objects and reuses them whenever possible. If a matching object does not exist, it creates a new one.

Individual room information, such as room number and availability status, is passed separately.

As a result, the system avoids unnecessary object creation and demonstrates how the Flyweight Pattern improves memory efficiency through object sharing.