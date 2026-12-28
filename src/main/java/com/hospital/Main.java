
package com.hospital;

import com.hospital.model.*;
import com.hospital.service.HospitalService;

import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {

        HospitalService service = new HospitalService();

        try {
            // Add Patients
            service.addPatient(new Patient(101, "Sanjay", 22));
            service.addPatient(new Patient(102, "Arun", 24));

            // Add Doctors
            service.addDoctor(new Doctor(201, "Dr. Kumar", "Cardiology"));
            service.addDoctor(new Doctor(202, "Dr. Priya", "Neurology"));

            // Book Appointment
            service.bookAppointment(
                    301, 101, 201,
                    LocalDateTime.now().plusDays(1)
            );

            service.bookAppointment(
                    302, 102, 202,
                    LocalDateTime.now().plusDays(2)
            );

            // Display Patients
            System.out.println("\n===== PATIENTS =====");
            service.getAllPatients().forEach(System.out::println);

            // Display Doctors
            System.out.println("\n===== DOCTORS =====");
            service.getAllDoctors().forEach(System.out::println);

            // Display Appointments
            System.out.println("\n===== APPOINTMENTS =====");
            service.getAllAppointments().forEach(System.out::println);

            // Cancel Appointment
            System.out.println("\n===== CANCELLATION =====");
            System.out.println(
                    service.cancelAppointment(301)
                            ? "Appointment cancelled successfully"
                            : "Appointment not found"
            );

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
