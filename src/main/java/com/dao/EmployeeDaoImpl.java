package com.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.example.entity.Employee;

public class EmployeeDaoImpl implements Employeedao{
	
	public static final String INSERT_QUERY = "INSERT INTO EMPLOYEE(ID, NAME, GENDER, SALARY) VALUES(?,?,?,?)";
	public static final String UPDATE_QUERY = "UPDATE EMPLOYEE SET NAME = ?, SALARY = ? WHERE ID = ?";
	public static final String DELETE_QUERY = "DELETE FROM EMPLOYEE WHERE ID = ?";
	
	
private static Connection connection;
	
	static {
		 try {
			connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/ducat", "root", "Yogesh@123");
		 } catch (SQLException e) {
			e.printStackTrace();
		 }
	}

	@Override
	public void saveEmployee(Employee e) {
		try (PreparedStatement ps = connection.prepareStatement(INSERT_QUERY);){
			System.out.println("INSERT_QUERY");
			
			ps.setInt(1, e.getId());
			ps.setString(2, e.getName());
			ps.setString(3, e.getGender());
			ps.setInt(4, e.getSalary());
			
			ps.executeUpdate();
			
		} catch (SQLException e1) {
			e1.printStackTrace();
		}
		
	}

	@Override
	public void updateEmployee(Employee e) throws SQLException {
		try (PreparedStatement ps = connection.prepareStatement(UPDATE_QUERY);){
			
			System.out.println("UPDATE_QUERY)");
					
			ps.setString(1, e.getName());
			ps.setInt(2, e.getSalary());
			ps.setInt(3, e.getId());
			
			
			ps.executeUpdate();
			
		} catch (SQLException e1) {
			e1.printStackTrace();
		}
		
	}

	@Override
	public Employee deleteEmployeeById(int id) {
		
		try (PreparedStatement ps = connection.prepareStatement(DELETE_QUERY);){
			
			System.out.println("DELETE_QUERY, id");
			ps.setInt(1, id);
			ps.executeUpdate();
			
		} catch (SQLException e1) {
			e1.printStackTrace();
		}
		return null;
	}

	@Override
	public Employee getEmployeeById(int id) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void printEmployeeByName(String name) throws SQLException {
		
		PreparedStatement ps = connection.prepareStatement("SELECT * FROM EMPLOYEE WHERE NAME = ?");
		
		System.out.println("SELECT * FROM EMPLOYEE WHERE NAME = ?");
		
		ps.setString(1, name);
		
		ResultSet resultSet = ps.executeQuery();
		
		while(resultSet.next()) {
			
			System.out.println("Id = " +resultSet.getInt(1) +"\t Name = " +resultSet.getString(2) +"\t Gender = " +resultSet.getString(3)+"\t Salary = " +resultSet.getInt(4));
		}
		
	}

	@Override
	public Employee getEmployeeByName(String name) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void printAllEmployee() throws SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<Employee> getAllEmployee() throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}
	
}	

	
	
	
	
	


