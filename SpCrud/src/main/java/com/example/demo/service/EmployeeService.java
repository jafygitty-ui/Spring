package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Employee;

public interface EmployeeService {
  public List<Employee> findAll();
  public Employee findById(int theid);
  public void save(Employee theEmployee);
  public void deleteById(int theid);
  public long getEmployeeCount();
  public String updatefirstname(int id,String name);
}
