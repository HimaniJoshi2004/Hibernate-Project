package com.employee.main;

import com.emloyee.dao.EmployeeDAO;
import com.employeeimpl.dao.EmployeeDAOImp;

public class Main {
    public static void main(String[] args) {
		EmployeeDAO empdao=new EmployeeDAOImp() ;
		empdao.printAllEmployee();
		
			
		
		}
	}

