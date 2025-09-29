package com.example.hospitalsystem.service;

import com.example.hospitalsystem.model.Appointment;
import com.example.hospitalsystem.model.Doctor;
import com.example.hospitalsystem.model.Patient;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class HospitalService {
    private final List<Patient> patients = new ArrayList<>();
    private final List<Doctor> doctors = new ArrayList<>();
    private final List<Appointment> appointments = new ArrayList<>();

    public void addPatient(Patient patient) { this.patients.add(patient); }
    public void addDoctor(Doctor doctor) { this.doctors.add(doctor); }
    public void addAppointment(Appointment appointment) { this.appointments.add(appointment); }

    public List<Appointment> findAppointmentsByDoctor(Doctor doctor) {
        return appointments.stream()
                .filter(appointment -> appointment.getDoctor().getId() == doctor.getId())
                .collect(Collectors.toList());
    }

    public List<Patient> filterPatientsByDiagnosis(String diagnosis) {
        return patients.stream()
                .filter(patient -> patient.getDiagnosis().equalsIgnoreCase(diagnosis))
                .collect(Collectors.toList());
    }
}