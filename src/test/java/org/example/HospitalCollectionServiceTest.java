package org.example;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class HospitalCollectionServiceTest {

    @Test
    void shouldRegisterAndFindPatient() {
        HospitalCollectionService service = new HospitalCollectionService();
        Patient patient = new Patient("Arun", 25, "P101");

        service.registerPatient(patient);

        assertEquals("Arun", service.findPatient("P101").getName());
    }

    @Test
    void shouldRejectUnknownPatient() {
        HospitalCollectionService service = new HospitalCollectionService();

        assertThrows(
                IllegalArgumentException.class,
                () -> service.findPatient("UNKNOWN")
        );
    }

    @Test
    void shouldStoreUniqueSpecializations() {
        HospitalCollectionService service = new HospitalCollectionService();

        service.addSpecialization("Cardiology");
        service.addSpecialization("Neurology");
        service.addSpecialization("Cardiology");

        Set<String> specializations = service.getSpecializations();

        assertEquals(2, specializations.size());
        assertTrue(specializations.contains("Cardiology"));
    }

    @Test
    void shouldSortAppointmentsByTime() {
        HospitalCollectionService service = new HospitalCollectionService();

        Appointment later = new Appointment(
                "Arun", "Dr. Kumar",
                LocalDateTime.now().plusDays(3)
        );

        Appointment earlier = new Appointment(
                "Ravi", "Dr. Priya",
                LocalDateTime.now().plusDays(1)
        );

        service.addAppointment(later);
        service.addAppointment(earlier);

        List<Appointment> appointments =
                service.getAppointmentsSortedByTime();

        assertEquals(earlier, appointments.get(0));
        assertEquals(later, appointments.get(1));
    }
    @Test
    void shouldRejectNullPatient() {
        HospitalCollectionService service = new HospitalCollectionService();

        assertThrows(
                NullPointerException.class,
                () -> service.registerPatient(null)
        );
    }

    @Test
    void shouldRejectNullSpecialization() {
        HospitalCollectionService service = new HospitalCollectionService();

        assertThrows(
                NullPointerException.class,
                () -> service.addSpecialization(null)
        );
    }

    @Test
    void shouldReturnEmptyAppointmentsInitially() {
        HospitalCollectionService service = new HospitalCollectionService();

        assertTrue(service.getAppointmentsSortedByTime().isEmpty());
    }
}