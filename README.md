# Hospital Appointment Booking – Spring Boot REST API

A Spring Boot REST API for managing hospital appointments, featuring query parameters, input validation, centralized error handling, and configurable CORS.

## Technologies
- Java 25
- Spring Boot 4.2.1
- Spring MVC
- Maven
- JUnit 5 and MockMvc

## Run the application

**Windows (PowerShell):**
```powershell
.\mvnw.cmd spring-boot:run
```

**Run the packaged JAR:**
```powershell
java -jar target/Hospital-Appointment-Booking-1.0-SNAPSHOT.jar
```

The API runs at `http://localhost:8080`.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/appointments/health` | Health check |
| GET | `/api/appointments` | List appointments |
| GET | `/api/appointments?patientName=Arun` | Filter by patient |
| GET | `/api/appointments?doctorName=Kumar` | Filter by doctor |
| POST | `/api/appointments` | Create appointment |

## Example POST request

```json
{
  "patientName": "Sujay",
  "doctorName": "Dr. Kumar",
  "appointmentTime": "2027-01-01T10:00:00"
}
```

## Error Handling
- Blank patient or doctor names are rejected.
- Invalid appointment details return HTTP 400.
- Unexpected errors return HTTP 500 with a safe error message.

## CORS Configuration

Configure the allowed frontend origin in `src/main/resources/application.properties`:

```properties
app.cors.allowed-origin=http://localhost:3000
server.port=8080
```

## Run Tests

```powershell
.\mvnw.cmd clean test
```

## Build the Executable JAR

```powershell
.\mvnw.cmd clean package
```

## Design Notes
- REST endpoints are separated from application startup.
- Request data uses a Java record.
- Global exception handling keeps error responses consistent.
- CORS settings are maintained outside Java code.
- Automated tests verify successful and invalid requests.