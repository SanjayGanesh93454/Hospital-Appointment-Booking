
package com.hospital.repository;

import com.hospital.model.Appointment;

import java.time.LocalDateTime;
import java.util.*;

public class AppointmentRepository {

    private final Map<Integer, Appointment> appointments =
            new HashMap<>();

    private final Set<String> uniqueAppointments =
            new HashSet<>();

    private final List<Appointment> sortedAppointments =
            new ArrayList<>();

    // Book appointment
    public void save(Appointment appointment) {

        if (appointment == null) {
            throw new IllegalArgumentException(
                    "Appointment cannot be null");
        }

        String key = appointment.getDoctorId() + "_" +
                appointment.getAppointmentTime();

        if (appointments.containsKey(appointment.getAppointmentId())) {
            throw new IllegalArgumentException(
                    "Appointment ID already exists");
        }

        if (!uniqueAppointments.add(key)) {
            throw new IllegalArgumentException(
                    "Doctor already has an appointment at this time");
        }

        appointments.put(
                appointment.getAppointmentId(), appointment);

        sortedAppointments.add(appointment);

        sortedAppointments.sort(
                Comparator.comparing(Appointment::getAppointmentTime));
    }

    public List<Appointment> findAllSorted() {
        return new ArrayList<>(sortedAppointments);
    }

    public boolean deleteById(int id) {

        Appointment appointment = appointments.remove(id);

        if (appointment == null) {
            return false;
        }

        String key = appointment.getDoctorId() + "_" +
                appointment.getAppointmentTime();

        uniqueAppointments.remove(key);
        sortedAppointments.remove(appointment);

        return true;
    }

    public int count() {
        return appointments.size();
    }
}
