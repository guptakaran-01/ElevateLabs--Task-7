package org.example.connection;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionProvider {
    private static final String url="jdbc:mysql://localhost:3306/emp";
    private static final String username="root";
    private static final String password="1145";
    private static Connection con=null;

    public static Connection getConnection(){
        try{
            if(con==null){
                con= DriverManager.getConnection(url,username,password);
                System.out.println("Connection Achived ");
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return  con;
    }



}
