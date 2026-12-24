public class HospitalAppointmentBooking {

    public static void main(String[] args) {

        long startTime = System.nanoTime();

        System.out.println("Hospital Appointment Booking System");
        System.out.println("Application started successfully!");
        System.out.println("JDK Tooling Setup: Completed.");

        long endTime = System.nanoTime();

        double executionTime = (endTime - startTime) / 1_000_000.0;

        System.out.println("Execution Time: " + executionTime + " ms");
    }
}