package Hosiptal_Application.dao;

import Hosiptal_Application.model.Doctor;
import Hosiptal_Application.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class DoctorDAO {

    public void addDoctor(Doctor d){
        try{
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO doctor(doctorName ,Specialization) VALUES(?,?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,d.getDoctorName());
            ps.setString(2,d.getSpecialization());

            ps.executeUpdate();
            System.out.println("Doctor Added");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewDoctors(){
        try{
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM doctor";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while(rs.next()){
                        int doctorid = rs.getInt("doctorid");
                        String doctorName = rs.getString("doctorName");
                        String specialization = rs.getString("specialization");
                        System.out.println(doctorid + " " + doctorName + " " + specialization);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


