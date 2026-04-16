package Hosiptal_Application.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.*;

public class DBConnection {

    private static final String url = "jdbc:mysql://localhost:3306/hospitaldb";
    private static final String username = "root";
    private static final String password = "1117";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }


    public static Connection getConnection(){
        Connection con = null;
        try{
            con = DriverManager.getConnection(url,username,password);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}

//package Hospital_Application.util;
//
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.SQLException;
//
//public class DBConnection {
//
//    private static final String url = "jdbc:mysql://localhost:3306/hospitaldb";
//    private static final String username = "root";
//    private static final String password = "1117";
//
//    // Static block to load driver
//    static {
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
//        } catch (ClassNotFoundException e) {
//            e.printStackTrace();
//        }
//    }
//
//    public static Connection getConnection() {
//        Connection con = null;
//        try {
//            con = DriverManager.getConnection(url, username, password);
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return con;
//    }
//}
