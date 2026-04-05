package HOTEL.MANAGMENT.SYSTEM;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;


public class DBConnection {
     Connection c;
     Statement statement;

    public DBConnection() {
        try {
           // Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/hoteldata","root","GEFORCERTX2050@");
            statement = c.createStatement();
        System.out.println("Database Connected ✅");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void main(String[] args) {
        new DBConnection();
    }
    
}
