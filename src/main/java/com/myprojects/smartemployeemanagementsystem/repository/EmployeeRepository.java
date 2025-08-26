package com.myprojects.smartemployeemanagementsystem.repository;

import com.myprojects.smartemployeemanagementsystem.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee,Integer> {
}
