package com.dao;

import java.sql.SQLException;
import java.util.List;

import com.example.entity.Employee;

public interface Employeedao {
	
	public void saveEmployee(Employee e);
	public void updateEmployee(Employee e)throws SQLException;
	public Employee deleteEmployeeById(int id);
	public Employee getEmployeeById(int id)throws SQLException;
	public void printEmployeeByName(String name) throws SQLException ;
	public Employee getEmployeeByName(String name) throws SQLException ;
	public void printAllEmployee() throws SQLException;
	public List<Employee> getAllEmployee()throws SQLException;
	

}
