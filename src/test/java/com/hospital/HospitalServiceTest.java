
package com.hospital;

import com.hospital.model.*;
import com.hospital.service.HospitalService;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class HospitalServiceTest {

    @Test
    void testAddPatient() {
        HospitalService service = new HospitalService();

        service.addPatient(new Patient(101, "Sanjay", 22));

        assertEquals(1, service.getAllPatients().size());
    }

    @Test
    void testAddDoctor() {
        HospitalService service = new HospitalService();

        service.addDoctor(
                new Doctor(201, "Kumar", "Cardiology"));

        assertEquals(1, service.getAllDoctors().size());
    }

    @Test
    void testBookAppointment() {
        HospitalService service = new HospitalService();

        service.addPatient(new Patient(101, "Sanjay", 22));
        service.addDoctor(new Doctor(201, "Kumar", "Cardiology"));

        service.bookAppointment(
                301, 101, 201,
                LocalDateTime.now().plusDays(1));

        assertEquals(1, service.getAllAppointments().size());
    }

    @Test
    void testInvalidPatient() {
        HospitalService service = new HospitalService();

        assertThrows(IllegalArgumentException.class,
                () -> service.addPatient(
                        new Patient(101, "", 22)));
    }

    @Test
    void testDuplicatePatient() {
        HospitalService service = new HospitalService();

        service.addPatient(new Patient(101, "Sanjay", 22));

        assertThrows(IllegalArgumentException.class,
                () -> service.addPatient(
                        new Patient(101, "Arun", 24)));
    }

    @Test
    void testCancelAppointment() {
        HospitalService service = new HospitalService();

        service.addPatient(new Patient(101, "Sanjay", 22));
        service.addDoctor(new Doctor(201, "Kumar", "Cardiology"));

        service.bookAppointment(
                301, 101, 201,
                LocalDateTime.now().plusDays(1));

        assertTrue(service.cancelAppointment(301));
        assertFalse(service.cancelAppointment(301));
    }

    @Test
    void testDoctorNotFound() {
        HospitalService service = new HospitalService();

        service.addPatient(new Patient(101, "Sanjay", 22));

        assertThrows(IllegalArgumentException.class,
                () -> service.bookAppointment(
                        301, 101, 999,
                        LocalDateTime.now().plusDays(1)));
    }
}
