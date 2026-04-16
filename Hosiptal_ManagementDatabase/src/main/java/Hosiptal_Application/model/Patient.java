package Hosiptal_Application.model;

public class Patient {

    private int  patientid ;
    private String patientName;
    private int age;
    private  String disease;
    private  int doctorid;


    public int getPatientid()
    {
        return patientid;
    }

    public void setPatientid(int patientid)
    {
        this.patientid = patientid;
    }

    public String getPatientName()
    {
        return patientName;
    }

    public void setPatientName(String patientName)
    {
        this.patientName = patientName;
    }

    public int getAge()
    {
        return age;
    }

    public void setAge(int age)
    {
        this.age = age;
    }

    public String getDisease()
    {
        return disease;
    }

    public void setDisease(String disease)
    {
        this.disease = disease;
    }

    public int getDoctorid()
    {
        return doctorid;
    }

    public void setDoctorid(int doctorid)
    {
        this.doctorid = doctorid;
    }
}
