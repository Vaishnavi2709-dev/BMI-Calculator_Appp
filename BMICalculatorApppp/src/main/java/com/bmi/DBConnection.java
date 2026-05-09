package com.bmi;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection
{
    private static Connection con = null;

    public static Connection getConnection()
    {
        try
        {
            // Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create Connection
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/bmi_db?useSSL=false&serverTimezone=UTC",
                    "root",
                    "Vaishnavi@2709"
            );

            // Success Message
            System.out.println("Database Connected Successfully");

        }
        catch(Exception e)
        {
            System.out.println("Database Connection Error");
            e.printStackTrace();
        }

        return con;
    }
}