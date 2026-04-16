package Hosiptal_Application.dao;

import Hosiptal_Application.model.Patient;
import Hosiptal_Application.util.DBConnection;

import java.sql.*;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class PatientDAO {

    public void addPatient(Patient p) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO patient(patientName , age , disease , doctorid) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, p.getPatientName());
            ps.setInt(2, p.getAge());
            ps.setString(3, p.getDisease());
            ps.setInt(4, p.getDoctorid());


            ps.executeUpdate();
            System.out.println("Patient Added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewpatients(){
        try {
            Connection con = DBConnection.getConnection();

            String sql = "select * from patient";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while(rs.next()){

                int patientid = rs.getInt("patientid");
                String patientName = rs.getString("patientName");
                int age = rs.getInt("age");
                String disease = rs.getString("disease"); // match DB exactly
                int doctorid = rs.getInt("doctorid");

                System.out.println(patientid+" "+patientName+" "+age+" "+disease+" "+doctorid);
            }

        } catch(Exception e){
            e.printStackTrace();
        }
    }
    public void updatePatient(int patientid , String dieases)
    {
        try{
            Connection con = DBConnection.getConnection();
            String sql = "UPDATE patient SET disease=? WHERE patientid=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,dieases);
            ps.setInt(2,patientid);

            ps.executeUpdate();
            System.out.println("Updated the Patient Details ");
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }

    public void deletePatient(int patientid){
        try{
            Connection con = DBConnection.getConnection();
            String sql = "DELETE FROM patient WHERE patientid=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, patientid);
            ps.executeUpdate();
            System.out.println("Deleted The Details");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
