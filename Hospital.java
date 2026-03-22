/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject2;

/**
 *
 * @author Dunia
 */
//class hospital; objects:(Doctors, name, location); Methods:(addDoctor, DisplayDoc, DisplayHosp)
//Class doctor; Objects:(name, specialization, experience); Methods:(addPatient, DisplayInfo)
class Doctor {
    String name;
    String specialization;
    int experience;
    String[] patients = new String[3]; 
    int patientCount = 0;
    Doctor(String name, String specialization, int exp) {
        this.name = name;
        this.specialization = specialization;
        this.experience = exp;
    }
    void addPatient(String patientName) {
        if (patientCount < 10) {
            patients[patientCount] = patientName;
            patientCount++;
        } else {
            System.out.println("Patient list is full for " + name);
        }
    }
    void showDoctorInfo() {
        System.out.println("Doctor: " + name);
        System.out.println("Specialization: " + specialization);
        System.out.println("Experience: " + experience + " years");
        System.out.print("   Patients: ");
        if (patientCount == 0) {
            System.out.println("No patients assigned.");
        } else {
            for (int i = 0; i < patientCount; i++) {
                System.out.print(patients[i] + (i == patientCount - 1 ? "" : ", "));
            }
            System.out.println();
        }
    }
}

class Hosp {
    String hospitalName;
    String location;
    Doctor[] doctors = new Doctor[3]; 
    int doctorCount = 0;

    Hosp(String name, String loc) {
        this.hospitalName = name;
        this.location = loc;
    }

    void addDoctor(Doctor doc) {
        if (doctorCount < 10) {
            doctors[doctorCount] = doc;
            doctorCount++;
        } else {
            System.out.println("Hospital is at full capacity for doctors.");
        }
    }
    void displayHospitalInfo() {
        System.out.println("Hospital Information");
        System.out.println("Hospital: " + hospitalName);
        System.out.println("Location: " + location);
    }
}
public class Hospital {
    public static void main(String[] args) {
        Doctor d1 = new Doctor("Dr. Ali", "Cardiologist", 12);
        d1.addPatient("Jane Smith");
        Hosp h1 = new Hosp("Riphah Care", "Islamabad");
        h1.addDoctor(d1);
        h1.displayHospitalInfo();
        d1.showDoctorInfo();
    }
}