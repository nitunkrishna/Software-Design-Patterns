# Adapter Design Pattern in Java

A beginner-friendly Java implementation of the **Adapter Design Pattern** using two different Weather APIs: OpenWeather and AccuWeather.

## 1. Introduction

The **Adapter Design Pattern** is a Structural Design Pattern that allows two incompatible interfaces to work together.

In simple words, an Adapter acts as a bridge between two classes that have different interfaces.

Imagine that an application wants to collect weather information from multiple weather services. However, each service provides its data differently:

- OpenWeather uses `getData()`.
- AccuWeather uses `fetchData()`.

Our application expects a common method called `getWeather()`.

Since these methods have different names and return data in different formats, we use the Adapter Pattern to make them compatible.

## 2. Why Do We Need the Adapter Pattern?

Suppose our application uses this interface:

```java
interface WeatherService
{
    String getWeather();
}
```

But our existing weather services do not implement this interface.

For example:

**OpenWeather**

```java
class OpenWeather
{
    public String getData()
    {
        return "Dhaka, 30.5°C, 70%";
    }
}
```

**AccuWeather**

```java
class AccuWeather
{
    public String fetchData()
    {
        return "Dhaka | 32.0°C | 65%";
    }
}
```

There are two problems:

1. Both services use different method names.
2. Both services return weather information in different formats.

We cannot directly use both services through the `WeatherService` interface.

The solution is to create an Adapter for each service.

## 3. Reference Diagram

### UML Class Diagram

```mermaid
classDiagram
    class WeatherService {
        <<interface>>
        +getWeather() String
    }

    class OpenWeather {
        +getData() String
    }

    class AccuWeather {
        +fetchData() String
    }

    class OpenWeatherAdapter {
        -OpenWeather open
        +OpenWeatherAdapter(OpenWeather)
        +getWeather() String
    }

    class AccuWeatherAdapter {
        -AccuWeather accu
        +AccuWeatherAdapter(AccuWeather)
        +getWeather() String
    }

    class AdapterPattern {
        +main(String[] args)
    }

    WeatherService <|.. OpenWeatherAdapter
    WeatherService <|.. AccuWeatherAdapter
    OpenWeatherAdapter --> OpenWeather : adapts
    AccuWeatherAdapter --> AccuWeather : adapts
    AdapterPattern --> WeatherService : uses
```

### How the Adapter Works

```mermaid
flowchart TD
    A["Weather Application"] --> B["WeatherService Interface"]
    B --> C["OpenWeatherAdapter"]
    B --> D["AccuWeatherAdapter"]
    C --> E["OpenWeather API"]
    D --> F["AccuWeather API"]
    E --> G["Common Weather Output"]
    F --> G
```

Both adapters provide the same `getWeather()` method to the application, even though the original APIs work differently.

## 4. Program Structure

This project can be implemented in a single Java file.

```text
AdapterPattern/
│
├── AdapterPattern.java
└── README.md
```

## 5. Implementation Details

### Step 1: Create the Target Interface

```java
interface WeatherService
{
    String getWeather();
}
```

This is the common interface that our application understands.

Every adapter must implement the `getWeather()` method.

### Step 2: Create the Existing Weather APIs

**OpenWeather**

```java
class OpenWeather
{
    public String getData()
    {
        return "Dhaka, 30.5°C, 70%";
    }
}
```

OpenWeather provides weather information through the `getData()` method.

**AccuWeather**

```java
class AccuWeather
{
    public String fetchData()
    {
        return "Dhaka | 32.0°C | 65%";
    }
}
```

AccuWeather provides weather information through the `fetchData()` method.

Notice that both classes have different method names and data formats.

These classes represent the existing services that need to be adapted.

### Step 3: Create OpenWeatherAdapter

```java
class OpenWeatherAdapter implements WeatherService
{
    OpenWeather open;

    OpenWeatherAdapter(OpenWeather open)
    {
        this.open = open;
    }

    @Override
    public String getWeather()
    {
        return open.getData();
    }
}
```

**Explanation:**

- `implements WeatherService` means this adapter follows the common interface.
- `OpenWeather open` stores a reference to an OpenWeather object.
- The constructor receives an OpenWeather object.
- `this.open = open` stores that object inside the adapter.
- `getWeather()` calls the original API's `getData()` method.

The adapter makes OpenWeather compatible with our application's expected interface.

### Step 4: Create AccuWeatherAdapter

```java
class AccuWeatherAdapter implements WeatherService
{
    AccuWeather accu;

    AccuWeatherAdapter(AccuWeather accu)
    {
        this.accu = accu;
    }

    @Override
    public String getWeather()
    {
        String data = accu.fetchData();
        String[] values = data.split("\\|");

        return values[0].trim() + ", "
             + values[1].trim() + ", "
             + values[2].trim();
    }
}
```

**Explanation:**

- `implements WeatherService` makes the adapter compatible with the common interface.
- `AccuWeather accu` stores a reference to the AccuWeather object.
- The constructor receives and stores the object.
- `accu.fetchData()` retrieves the original weather data.
- `split("\\|")` separates the data using the pipe (`|`) character.
- `trim()` removes unnecessary spaces from each value.
- Finally, the adapter returns the data in a common comma-separated format.

For example:

Original data:

```text
Dhaka | 32.0°C | 65%
```

After splitting:

```text
values[0] = "Dhaka "
values[1] = " 32.0°C "
values[2] = " 65%"
```

After formatting:

```text
Dhaka, 32.0°C, 65%
```

**Note:** The `|` character has a special meaning in regular expressions. That is why we use `"\\|"` in Java's `split()` method.

### Step 5: Main Method

```java
public class AdapterPattern
{
    public static void main(String[] args)
    {
        WeatherService weather;

        OpenWeather open = new OpenWeather();
        weather = new OpenWeatherAdapter(open);

        System.out.println("OpenWeather:");
        System.out.println(weather.getWeather());

        AccuWeather accu = new AccuWeather();
        weather = new AccuWeatherAdapter(accu);

        System.out.println("\nAccuWeather:");
        System.out.println(weather.getWeather());
    }
}
```

**How it works:**

1. `WeatherService weather;` declares a reference variable of the common interface.
2. `new OpenWeather()` creates an OpenWeather object.
3. `new OpenWeatherAdapter(open)` creates an adapter and passes the OpenWeather object to it.
4. `weather` now refers to the OpenWeatherAdapter object.
5. `weather.getWeather()` calls the adapter's method, which internally calls `open.getData()`.
6. Next, an AccuWeather object is created.
7. A new AccuWeatherAdapter object is assigned to the same `weather` reference.
8. `weather.getWeather()` now calls the AccuWeatherAdapter's method.

This demonstrates **Runtime Polymorphism**: the method implementation is selected according to the actual object referenced by `weather`.

## 6. Expected Output

```text
OpenWeather:
Dhaka, 30.5°C, 70%

AccuWeather:
Dhaka, 32.0°C, 65%
```

Both weather services now provide information through the same `getWeather()` method and a common output format.

## 7. Key Concepts Used

| Concept               | Purpose                                                       |
| --------------------- | ------------------------------------------------------------- |
| Interface             | Defines a common method for all adapters                      |
| Adapter Class         | Connects an incompatible API to the common interface          |
| Object Composition    | Adapter contains a reference to the original API object       |
| Constructor Injection | Passes the API object into the adapter                        |
| Method Delegation     | Adapter calls the original API's method                       |
| Data Transformation   | Converts AccuWeather's format into a common format            |
| Runtime Polymorphism  | Allows the same interface reference to use different adapters |

## 8. Advantages of Adapter Pattern

1. **Reusability:** Existing classes can be reused without modifying their source code.
2. **Compatibility:** Incompatible interfaces can work together.
3. **Maintainability:** API-specific conversion logic stays inside the adapter.
4. **Flexibility:** New services can be integrated by creating new adapters.
5. **Loose Coupling:** The main application depends on the common interface rather than individual API implementations.

## 9. What If We Add Another Weather API?

Suppose we introduce a third service:

```java
class WeatherAPI
{
    public String getCurrentWeather()
    {
        return "Tangail / 29°C / 75%";
    }
}
```

We do not need to modify the existing `WeatherService`, `OpenWeather`, or `AccuWeather` classes.

We only need to create a new `WeatherAPIAdapter` that implements `WeatherService` and converts the third API's data into the common format.

This is one of the main benefits of the Adapter Pattern.

## 10. Final Summary

The Adapter Design Pattern allows incompatible classes to work together through a common interface.

In this project:

- `WeatherService` is the Target Interface.
- `OpenWeather` and `AccuWeather` are the existing Adaptee classes.
- `OpenWeatherAdapter` and `AccuWeatherAdapter` are the Adapter classes.
- `AdapterPattern` is the client application.

**Final Verdict:** The application does not need to know how each weather API works internally. It only needs to call `getWeather()`. The adapters handle the differences between the APIs.

This is the main purpose of the Adapter Design Pattern.