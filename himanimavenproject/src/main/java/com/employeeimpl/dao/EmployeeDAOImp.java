package com.employeeimpl.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.emloyee.dao.EmployeeDAO;
import com.himanimaven.project.DatabaseConnection;

public class EmployeeDAOImp  implements EmployeeDAO{
	 private static Connection connection = null;
	 
	    private static ResultSet rst = null;
	    private static PreparedStatement ps =null;
	    
	    public static void Closeconnection() {
	        try {
	        	if (ps != null) {
	                ps.close();
	                ps = null;
	            }
	        	if (rst != null) {
	                rst.close();
	                rst = null;
	            }
	        
	            if (connection != null) {
	                connection.close();
	                connection = null;
	            }
	            System.out.println("Connection Close ");

	        } catch (SQLException e) {
	            System.out.println(e);
	        }
	    }

	    @Override
	    public void printAllEmployee() {
	        String query = "SELECT * FROM employees";
	        try {
	            connection = DatabaseConnection.openConnection();
	            ps = connection.prepareStatement(query);
	            rst = ps.executeQuery();   // ✅ result assigned

	            while (rst.next()) {
	                System.out.println("......");
	                System.out.println("ID " + rst.getInt("id"));
	                System.out.println("Name " + rst.getString("name"));
	                System.out.println("Salary " + rst.getDouble("salary"));
	                System.out.println("Designation " + rst.getString("designation"));
	                System.out.println("Department ID " + rst.getInt("department_id"));
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        } finally {
	            Closeconnection();
	        }
	    }


}
