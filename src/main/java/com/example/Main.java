package com.example;

import com.example.entity.*;

import java.sql.SQLException;

import com.dao.EmployeeDaoImpl;
import com.dao.Employeedao;

public class Main {

	public static void main(String[] args) throws SQLException {
		
		Employee e = new Employee(3, "Yogesh", "Male", 80000);
		
		Employeedao edao = new EmployeeDaoImpl();
		
//		edao.saveEmployee(e);
//		edao.deleteEmployeeById(5);
//		edao.updateEmployee(e);

//		SQL INJECTION
//		edao.printEmployeeByName("jkl' or 1=1");
		
			
		System.out.println("Congrats..........");
		

	}

}
