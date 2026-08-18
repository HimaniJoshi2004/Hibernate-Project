package com.himanimaven.project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static String driver_path = "com.mysql.cj.jdbc.Driver";
    private static String database_url = "jdbc:mysql://localhost:3306/himaniproject";
    private static String userName = "root";
    private static String password = "root";
    
    private static Connection connection = null;
    
    public static Connection openConnection() {
        try {
            Class.forName(driver_path);
            connection = DriverManager.getConnection(database_url, userName, password);
            System.out.println("Connection Open");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return connection;
    }
}
