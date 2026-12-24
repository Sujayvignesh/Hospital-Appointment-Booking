## Execution Time

The application execution time was measured using
`System.nanoTime()`.

Measured Execution Time: **7.385 ms**

## OOP Concepts Demonstrated

- **Inheritance:** Patient and Doctor extend Person.
- **Encapsulation:** Private fields with public getter methods.
- **Polymorphism:** Method overriding and interface reference.
- **Abstraction:** Person abstract class and AppointmentOperations interface.

## Design Notes

- HospitalAppointmentService handles appointment booking.
- Input validation prevents invalid patient and doctor details.
- IllegalArgumentException handles invalid inputs.
- JUnit tests cover valid and invalid scenarios.