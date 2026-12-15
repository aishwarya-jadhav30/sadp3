# Slip 03 — Weather Station using `java.util.Observable` (Observer Pattern)

## Question
Write a JAVA Program to implement built-in support (java.util.Observable) Weather station with members temperature, humidity, pressure and methods `mesurmentsChanged()`, `setMesurment()`, `getTemperature()`, `getHumidity()`, `getPressure()`.

## Assumptions
- Preserved the exact method spellings requested in the exam slip: `mesurmentsChanged()` and `setMesurment()`.
- `java.util.Observable` and `java.util.Observer` were deprecated in Java 9, so `@SuppressWarnings("deprecation")` is applied for clean Java 17 compilation.

## Design Pattern Used
- **Pattern Name:** Observer Pattern (Behavioral)
- **Intent:** Define a one-to-many dependency between objects so that when one object changes state, all its dependents are notified automatically.
- **Why this pattern:** Decouples the `WeatherData` subject from display observers so new displays can be added without modifying `WeatherData`.

## Participants
- **Subject (Observable):** `WeatherData` (in `WeatherStation.java`) extends `java.util.Observable`
- **Observer Interface:** `java.util.Observer` and `DisplayElement` (in `WeatherStation.java`)
- **Concrete Observer:** `CurrentConditionsDisplay` (in `WeatherStation.java`)
- **Client:** `WeatherStation` (`WeatherStation.java`)

## UML Class Diagram
```mermaid
classDiagram
    class Observable {
        +addObserver(Observer o)
        #setChanged()
        +notifyObservers()
    }
    class Observer {
        <<interface>>
        +update(Observable o, Object arg)
    }
    class DisplayElement {
        <<interface>>
        +display()
    }
    class WeatherData {
        -float temperature
        -float humidity
        -float pressure
        +mesurmentsChanged() void
        +setMesurment(t, h, p) void
        +getTemperature() float
        +getHumidity() float
        +getPressure() float
    }
    class CurrentConditionsDisplay {
        +update(Observable o, Object arg) void
        +display() void
    }
    Observable <|-- WeatherData
    Observer <|.. CurrentConditionsDisplay
    DisplayElement <|.. CurrentConditionsDisplay
    CurrentConditionsDisplay --> WeatherData : pulls state
```

## How to Run
```bash
cd PracticalSlips/SADP_Java/Slip03
javac WeatherStation.java
java WeatherStation
```

## Verified Output
```text
=== Weather Station Updates (java.util.Observable) ===
Current conditions: 28.5C, 65.0% humidity, 1012.3 hPa pressure
Current conditions: 30.2C, 70.0% humidity, 1009.8 hPa pressure
Current conditions: 26.0C, 82.0% humidity, 1005.4 hPa pressure
```

## Viva Questions & Answers
1. **Why do we call `setChanged()` before `notifyObservers()`?**
   `Observable` checks an internal `changed` flag; without `setChanged()`, `notifyObservers()` does nothing. This allows filtering minor fluctuations before notifying.
2. **Is this Push or Pull model?**
   This uses the **Pull model** (`notifyObservers()` sends no data argument; observers call `getTemperature()`, `getHumidity()`, `getPressure()`).
3. **Why was `java.util.Observable` deprecated in Java 9?**
   `Observable` is a class (limiting single inheritance), is not serializable, and offers minimal event context; `PropertyChangeListener` or `java.util.concurrent.Flow` are preferred in modern Java.
4. **What happens if two observers are registered?**
   Both are notified automatically whenever `setMesurment()` invokes `mesurmentsChanged()`.
