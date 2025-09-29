package com.example.hospitalsystem;

import com.example.hospitalsystem.model.Appointment;
import com.example.hospitalsystem.model.Doctor;
import com.example.hospitalsystem.model.Patient;
import com.example.hospitalsystem.service.HospitalService;
import com.example.hospitalsystem.ui.ConsoleUI;

import java.time.LocalDateTime;

public class Application {

    public static void main(String[] args) {
        System.out.println("--- Запуск Больничной Системы ---");

        HospitalService service = new HospitalService();
        ConsoleUI ui = new ConsoleUI(service);

        setupInitialData(service);

        Doctor therapistToFind = new Doctor(1, "Иванов Иван Иванович", "Терапевт");
        ui.showAppointmentsForDoctor(therapistToFind);
        ui.showPatientsByDiagnosis("ОРВИ");
    }

    private static void setupInitialData(HospitalService service) {
        Doctor therapist = new Doctor(1, "Иванов Иван Иванович", "Терапевт");
        Doctor surgeon = new Doctor(2, "Петров Петр Петрович", "Хирург");
        service.addDoctor(therapist);
        service.addDoctor(surgeon);

        Patient patient1 = new Patient(101, "Сидоров Алексей", "ОРВИ");
        Patient patient2 = new Patient(102, "Кузнецова Елена", "Грипп");
        Patient patient3 = new Patient(103, "Васильев Дмитрий", "Перелом");
        service.addPatient(patient1);
        service.addPatient(patient2);
        service.addPatient(patient3);

        service.addAppointment(new Appointment(1001, patient1, therapist, LocalDateTime.of(2025, 9, 15, 10, 0)));
        service.addAppointment(new Appointment(1002, patient3, surgeon, LocalDateTime.of(2025, 9, 16, 12, 30)));
        service.addAppointment(new Appointment(1003, patient2, therapist, LocalDateTime.of(2025, 9, 15, 11, 0)));
    }
}