package Hosiptal_Application.Service;

import Hosiptal_Application.dao.PatientDAO;
import Hosiptal_Application.model.Patient;

public class PatientService {
    PatientDAO pat = new PatientDAO();

    public void addPatient(Patient p){
        if(p.getAge()<=0){
            System.out.println("Invalid age");
            return;
        }
        pat.addPatient(p);
    }
    public void viewpatients()
    {
        pat.viewpatients();
    }
    public void updatePatient(int id , String disease)
    {
        pat.updatePatient(id , disease);
    }
    public void deletePaient(int id)
    {
        pat.deletePatient(id);
    }
}
