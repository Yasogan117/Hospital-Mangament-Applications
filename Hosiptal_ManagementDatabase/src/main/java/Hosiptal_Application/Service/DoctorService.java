package Hosiptal_Application.Service;

import Hosiptal_Application.dao.DoctorDAO;
import Hosiptal_Application.model.Doctor;

public class DoctorService {

    DoctorDAO dao = new DoctorDAO();

    public void addDoctor(Doctor d)
    {
        dao.addDoctor(d);
    }
    public void viewDoctors()

    {
        dao.viewDoctors();
    }

}
