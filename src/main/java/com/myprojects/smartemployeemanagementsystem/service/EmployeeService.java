package com.myprojects.smartemployeemanagementsystem.service;

import java.util.List;

import com.myprojects.smartemployeemanagementsystem.entity.Employee;


public interface EmployeeService {

    public List<Employee> findAll();

    public Employee findById(int id);

    public void save(Employee employee);

    public void deleteById(int id);

    public void update(Employee employee);
    
    // New method for linking employee to member
    Employee linkEmployeeToMember(int id, String userId);
}
