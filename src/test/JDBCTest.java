package test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JDBCTest {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        String url = "jdbc:mysql://localhost:3306/identityiqah";
        String uname = "RamSP";
        String pwd = "affa4eb813RY@CJ";
        Class.forName("com.mysql.cj.jdbc.Driver");

        try {
            Connection connection = DriverManager.getConnection(url, uname, pwd);
            System.out.println("Connection succeeded");
        }catch (Exception e){
            System.out.println("Error in getting connection:"+e.getMessage());
        }


    }
}
