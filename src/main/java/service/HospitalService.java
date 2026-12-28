
package com.hospital.service;

import com.hospital.model.*;
import com.hospital.repository.GenericRepository;
import com.hospital.repository.AppointmentRepository;

import java.time.LocalDateTime;
import java.util.List;

public class HospitalService {

    private final GenericRepository<Patient, Integer> patientRepository =
            new GenericRepository<>();

    private final GenericRepository<Doctor, Integer> doctorRepository =
            new GenericRepository<>();

    private final AppointmentRepository appointmentRepository =
            new AppointmentRepository();

    // Register Patient
    public void addPatient(Patient patient) {
        if (patient == null || patient.getPatientId() <= 0
                || patient.getName() == null
                || patient.getName().isBlank()
                || patient.getAge() <= 0 || patient.getAge() > 120) {
            throw new IllegalArgumentException("Invalid patient details");
        }

        if (patientRepository.existsById(patient.getPatientId())) {
            throw new IllegalArgumentException("Patient already exists");
        }

        patientRepository.save(patient.getPatientId(), patient);
    }

    // Register Doctor
    public void addDoctor(Doctor doctor) {
        if (doctor == null || doctor.getDoctorId() <= 0
                || doctor.getName() == null
                || doctor.getName().isBlank()
                || doctor.getSpecialization() == null
                || doctor.getSpecialization().isBlank()) {
            throw new IllegalArgumentException("Invalid doctor details");
        }

        if (doctorRepository.existsById(doctor.getDoctorId())) {
            throw new IllegalArgumentException("Doctor already exists");
        }

        doctorRepository.save(doctor.getDoctorId(), doctor);
    }

    // Book Appointment
    public void bookAppointment(int appointmentId, int patientId,
                                int doctorId, LocalDateTime time) {

        if (appointmentId <= 0 || time == null ||
                !time.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Invalid appointment details");
        }

        if (!patientRepository.existsById(patientId)) {
            throw new IllegalArgumentException("Patient not found");
        }

        if (!doctorRepository.existsById(doctorId)) {
            throw new IllegalArgumentException("Doctor not found");
        }

        Appointment appointment = new Appointment(
                appointmentId, patientId, doctorId, time);

        appointmentRepository.save(appointment);
    }

    // View Appointments
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAllSorted();
    }

    // Cancel Appointment
    public boolean cancelAppointment(int appointmentId) {
        return appointmentRepository.deleteById(appointmentId);
    }

    // View Patients
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    // View Doctors
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }
}
