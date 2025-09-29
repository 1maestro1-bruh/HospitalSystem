package com.example.hospitalsystem.ui;

import com.example.hospitalsystem.model.Appointment;
import com.example.hospitalsystem.model.Doctor;
import com.example.hospitalsystem.model.Patient;
import com.example.hospitalsystem.service.HospitalService;

import java.util.List;

public class ConsoleUI {
    private final HospitalService service;

    public ConsoleUI(HospitalService service) {
        this.service = service;
    }

    public void showAppointmentsForDoctor(Doctor doctor) {
        System.out.println("\n--- Поиск записей по врачу: " + doctor.getFullName() + " ---");
        List<Appointment> appointments = service.findAppointmentsByDoctor(doctor);
        if (appointments.isEmpty()) {
            System.out.println("Записей не найдено.");
        } else {
            appointments.forEach(System.out::println);
        }
    }

    public void showPatientsByDiagnosis(String diagnosis) {
        System.out.println("\n--- Фильтрация пациентов по диагнозу: '" + diagnosis + "' ---");
        List<Patient> patients = service.filterPatientsByDiagnosis(diagnosis);
        if (patients.isEmpty()) {
            System.out.println("Пациенты с таким диагнозом не найдены.");
        } else {
            patients.forEach(System.out::println);
        }
    }
}