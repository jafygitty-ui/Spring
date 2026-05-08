package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dao.EmployeeDAO;
import com.example.demo.entity.Employee;
@Service
public class EmployeeServiceImpl implements EmployeeService{
 @Autowired
 private EmployeeDAO employeeDAO;
	@Override
	public List<Employee> findAll() {
		// TODO Auto-generated method stub
		return employeeDAO.findAll();
	}

	@Override
	public Employee findById(int theid) {
		Employee e;
		try {
			e = employeeDAO.findById(theid).get();
		}
		catch(Exception e1) {
			return null;
		}
		return e;
	}

	@Override
	public void save(Employee theEmployee) {
		employeeDAO.save(theEmployee);
		
	}

	@Override
	public void deleteById(int theid) {
		employeeDAO.deleteById(theid);
		
		
		
	}

	@Override
	public long getEmployeeCount() {
		// TODO Auto-generated method stub
		return employeeDAO.count();
	}


	@Override
	public String updatefirstname(int id, String name) {
		// TODO Auto-generated method stub
		int i=employeeDAO.updatefirstname(id, name);
		if (i>0)
		return "EmployeeUpdated";
		else
			return "Employee not found";
	}
  
}
