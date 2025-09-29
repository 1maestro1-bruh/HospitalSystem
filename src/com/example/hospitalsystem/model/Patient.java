package com.example.hospitalsystem.model;

public class Patient {
    private final int id;
    private final String fullName;
    private final String diagnosis;

    public Patient(int id, String fullName, String diagnosis) {
        this.id = id;
        this.fullName = fullName;
        this.diagnosis = diagnosis;
    }

    public int getId() { return id; }
    public String getFullName() { return fullName; }
    public String getDiagnosis() { return diagnosis; }

    @Override
    public String toString() {
        return "Пациент {ID=" + id + ", ФИО='" + fullName + "', Диагноз='" + diagnosis + "'}";
    }
}