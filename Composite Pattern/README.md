# Composite Design Pattern – Workflow Management System

## 1. Introduction

The **Composite Design Pattern** is a Structural Design Pattern that allows us to treat individual objects and groups of objects uniformly through a common interface.

It is useful when we need to represent objects in a tree-like structure, where an object can contain individual objects as well as other groups of objects.

### Real-Life Example

Consider a computer file system:

- A Folder can contain Files.
- A Folder can also contain other Folders.
- Those nested Folders can contain more Files and Folders.

Similarly, in this project, a Software Development Workflow contains multiple tasks and groups of tasks.

---

## 2. Objective of This Project

The objective is to implement a simple Workflow Management System using the Composite Design Pattern.

The system represents a software development process as a tree-like structure.

The workflow contains:

1. Planning
   - Requirement Analysis
   - Project Design
2. Development
   - Backend Development
   - Frontend Development
3. Testing
4. Deployment

All tasks can be executed through a common interface.

---

## 3. Composite Pattern Structure

The Composite Pattern has three main components:

### 3.1 Component

A common interface that defines the operations for both individual objects and groups of objects.

In this project:

`Task` is the Component interface.

### 3.2 Leaf

A Leaf represents an individual object that does not contain other objects.

In this project:

`SimpleTask` is the Leaf class.

Examples:
- Requirement Analysis
- Project Design
- Backend Development
- Testing

### 3.3 Composite

A Composite represents a group of objects. It can contain both Leaf objects and other Composite objects.

In this project:

`TaskGroup` is the Composite class.

Examples:
- Planning
- Development
- Software Development

---

## 4. Reference Diagram

### 4.1 UML Class Diagram

```mermaid
classDiagram
    class Task {
        <<interface>>
        +execute() void
    }

    class SimpleTask {
        -String name
        +SimpleTask(name)
        +execute() void
    }

    class TaskGroup {
        -String name
        -List~Task~ tasks
        +TaskGroup(name)
        +add(Task t) void
        +execute() void
    }

    Task <|.. SimpleTask
    Task <|.. TaskGroup
    TaskGroup o-- Task : contains
```

### 4.2 Workflow Tree Diagram

The following diagram represents the actual structure created in the program.

```text
             Software Development
                      |
          +-----------+-----------+
          |           |           |
       Planning   Development   Testing
          |           |           
       +--+--+     +--+--+        
       |     |     |     |        
   Requirement Project Backend Frontend
    Analysis  Design  Dev.    Dev.
                      
                      |
                  Deployment
```

The root node is `Software Development`.

It contains two Composite objects (`Planning` and `Development`) and two individual Leaf objects (`Testing` and `Deployment`).

---

## 5. Project Structure

```text
CompositePattern/
│
├── CompositePattern.java
└── README.md
```

---

## 6. Code Explanation

### Step 1: Import ArrayList and List

```java
import java.util.*;
```

This imports Java utility classes required to use `List` and `ArrayList`.

### Step 2: Create the Component Interface

```java
interface Task
{
    void execute();
}
```

The `Task` interface defines a common method named `execute()`.

Both `SimpleTask` and `TaskGroup` implement this interface.

Therefore, both individual tasks and groups of tasks can be handled through the same interface.

### Step 3: Create the Leaf Class

```java
class SimpleTask implements Task
{
    String name;

    SimpleTask(String name)
    {
        this.name=name;
    }

    public void execute()
    {
        System.out.println("Executing: " + name);
    }
}
```

`SimpleTask` represents an individual task.

It stores the task name and prints it when the `execute()` method is called.

A SimpleTask cannot contain other tasks.

### Step 4: Create the Composite Class

```java
class TaskGroup implements Task
{
    String name;

    List<Task> tasks=new ArrayList<>();
}
```

`TaskGroup` represents a collection of tasks.

The most important part is:

```java
List<Task> tasks=new ArrayList<>();
```

This List can store both:

- SimpleTask objects.
- TaskGroup objects.

This is possible because both classes implement the `Task` interface.

### Step 5: Add Tasks to a Group

```java
void add(Task t)
{
    tasks.add(t);
}
```

The `add()` method adds a Task object to the current TaskGroup.

For example:

```java
plan.add(new SimpleTask("Requirement Analysis"));
```

This adds an individual task to the Planning group.

We can also add an entire TaskGroup:

```java
task.add(plan);
```

This adds the complete Planning group to the main workflow.

### Step 6: Execute the Tasks

```java
public void execute()
{
    System.out.println("\n" + name);

    for(int i=0; i<tasks.size(); i++)
    {
        tasks.get(i).execute();
    }
}
```

This is the most important part of the Composite Pattern implementation.

First, the name of the current TaskGroup is printed.

Then a normal `for` loop iterates through all its child objects.

```java
tasks.get(i).execute();
```

If the current object is a `SimpleTask`, its `execute()` method prints the task name.

If the current object is another `TaskGroup`, its `execute()` method runs and processes its own child tasks.

This process continues until all nested tasks have been executed.

This is an example of **Recursion and Runtime Polymorphism**.

---

## 7. Understanding the Main Method

### Step 1: Create the Main Workflow

```java
TaskGroup task=new TaskGroup("Software Development");
```

Creates the root TaskGroup.

Its name is `Software Development`.

### Step 2: Create the Planning Group

```java
TaskGroup plan=new TaskGroup("Planning");

plan.add(new SimpleTask("Requirement Analysis"));
plan.add(new SimpleTask("Project Design"));
```

Creates a Planning group and adds two individual tasks.

### Step 3: Create the Development Group

```java
TaskGroup develop=new TaskGroup("Development");

develop.add(new SimpleTask("Backend Development"));
develop.add(new SimpleTask("Frontend Development"));
```

Creates a Development group and adds two individual tasks.

### Step 4: Add Everything to the Main Workflow

```java
task.add(plan);
task.add(develop);
task.add(new SimpleTask("Testing"));
task.add(new SimpleTask("Deployment"));
```

The main workflow now contains four objects:

| Index | Object | Type |
|---|---|---|
| 0 | Planning | TaskGroup |
| 1 | Development | TaskGroup |
| 2 | Testing | SimpleTask |
| 3 | Deployment | SimpleTask |

Notice that `Software Development` is the name of the root TaskGroup, not an element inside its List.

### Step 5: Execute the Complete Workflow

```java
task.execute();
```

This single method call executes the entire workflow, including all nested tasks.

---

## 8. Program Execution Flow

The execution starts from:

```java
task.execute();
```

The following sequence takes place:

```text
MAIN METHOD
    |
    |-- task.execute()
    |
    |-- Print: Software Development
    |
    |-- Main Loop (i = 0)
    |       |
    |       |-- plan.execute()
    |       |       |
    |       |       |-- Print: Planning
    |       |       |-- Requirement Analysis
    |       |       |-- Project Design
    |
    |-- Main Loop (i = 1)
    |       |
    |       |-- develop.execute()
    |       |       |
    |       |       |-- Print: Development
    |       |       |-- Backend Development
    |       |       |-- Frontend Development
    |
    |-- Main Loop (i = 2)
    |       |
    |       |-- Testing
    |
    |-- Main Loop (i = 3)
            |
            |-- Deployment
```

### Important Concept: Why Does Software Development Print First?

When `task.execute()` is called, the `execute()` method of the root `TaskGroup` runs first.

Inside this method, the first statement is:

```java
System.out.println("\n" + name);
```

Since the root object's name is `Software Development`, it is printed before the loop starts.

After that, the loop executes its child objects one by one.

---

## 9. Expected Output

```text
Software Development

Planning
Executing: Requirement Analysis
Executing: Project Design

Development
Executing: Backend Development
Executing: Frontend Development

Executing: Testing
Executing: Deployment
```

---

## 10. Why Use the Composite Pattern?

The Composite Pattern provides several benefits:

1. **Uniformity:** Individual tasks and groups of tasks can be handled using the same interface.
2. **Flexibility:** New tasks can easily be added to existing groups.
3. **Extensibility:** New TaskGroups can be created without changing the existing interface.
4. **Tree Structure:** Complex hierarchical workflows can be represented naturally.
5. **Code Reusability:** The same `execute()` method can handle both individual and grouped tasks.

### Limitations of This Implementation

This program executes tasks in a predefined order. It does not implement actual dependency checking, task status tracking, parallel execution, or failure handling.

Those features can be added to build a more advanced workflow management system.

---

## 11. Conclusion

In this project, the Composite Design Pattern is implemented to represent a Software Development Workflow as a tree-like structure.

The `Task` interface acts as the Component, `SimpleTask` acts as the Leaf, and `TaskGroup` acts as the Composite.

By using a common interface and nested TaskGroups, the program can execute individual tasks and groups of tasks uniformly.

**The main purpose of the Composite Pattern is to treat individual objects and compositions of objects uniformly.**