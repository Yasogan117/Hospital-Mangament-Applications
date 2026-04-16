package Hosiptal_Application.Main;

import Hosiptal_Application.Service.DoctorService;
import Hosiptal_Application.Service.PatientService;
import Hosiptal_Application.model.Doctor;
import Hosiptal_Application.model.Patient;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        PatientService ps = new PatientService();
        DoctorService ds = new DoctorService();

        while(true){
            System.out.println("\n1. Add Doctor");
            System.out.println("2. View Doctor");
            System.out.println("3. Add Patient");
            System.out.println("4. View Patients");
            System.out.println("5. Update Patient");
            System.out.println("6. Delete Patient");
            System.out.println("7. Exit");

            int choice = sc.nextInt();

            switch (choice){
                case 1:
                Doctor d = new Doctor();
                sc.nextLine();

                System.out.println("Name");
                d.setDoctorName(sc.nextLine());

                System.out.println("Sepcialization");
                d.setSpecialization(sc.nextLine());

                ds.addDoctor(d);
                break;

                case 2:
                    ds.viewDoctors();
                    break;

                case 3:
                    Patient p = new Patient();
                    sc.nextLine();

                    System.out.println("Name:");
                    p.setPatientName(sc.nextLine());

                    System.out.println("Age:");
                    p.setAge(sc.nextInt());

                    sc.nextLine();
                    System.out.println("Disease:");
                    p.setDisease(sc.nextLine());

                    System.out.println("Doctor ID:");
                    p.setDoctorid(sc.nextInt());

                    ps.addPatient(p);
                    break;

                case 4:
                    ps.viewpatients();
                    break;

                case 5:
                    System.out.println("Enter Patient Id:");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.println("New Disease");
                    String disease = sc.nextLine();

                    ps.updatePatient(id,disease);
                    break;
                case 6:
                    System.out.println("Enter Patient ID:");
                    int del = sc.nextInt();
                    ps.deletePaient(del);
                    break;

                case 7:
                    System.exit(0);

            }
        }

    }
}
