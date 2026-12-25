## Day 10 - Collections Framework API

### Collections Implemented

- Map: HashMap-based generic patient repository.
- Set: LinkedHashSet-based unique specialization storage.
- Sorted List: ArrayList-based appointment scheduling.

### Features

- Custom generic repository interface.
- Patient lookup by ID.
- Duplicate specialization prevention.
- Automatic appointment sorting by date and time.
- Input validation and exception handling.
- JUnit tests for normal and edge cases.

### Execution Time

Measured execution time: **15.330 ms**

### Run the Application

Open the project in IntelliJ IDEA and run:

`mvn clean compile exec:java`

Maven must be installed or available through the IDE.

### Run Tests

`mvn clean test`
## Run the Project

### Requirements
- Java JDK 25 or later
- No separate Maven installation required

### Run with One Command

Windows:
```powershell
.\mvnw.cmd clean compile exec:java