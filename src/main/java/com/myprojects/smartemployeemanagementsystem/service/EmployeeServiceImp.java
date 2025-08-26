package com.myprojects.smartemployeemanagementsystem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.myprojects.smartemployeemanagementsystem.entity.Employee;
import com.myprojects.smartemployeemanagementsystem.entity.Member;
import com.myprojects.smartemployeemanagementsystem.repository.EmployeeRepository;
import com.myprojects.smartemployeemanagementsystem.repository.MemberRepository;

@Service
public class EmployeeServiceImp implements EmployeeService {

    private EmployeeRepository employeeRepository;
    private MemberRepository memberRepository;

    @Autowired
    public EmployeeServiceImp(EmployeeRepository employeeRepository, MemberRepository memberRepository){
        this.memberRepository=memberRepository;
        this.employeeRepository = employeeRepository;
    }


    @Override
    public List<Employee> findAll() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee findById(int id) {
        Optional<Employee> res = employeeRepository.findById(id);
        return res.orElse(null);
    }

    @Override
    public void save(Employee employee) {
        employeeRepository.save(employee);
    }

    @Override
    public void deleteById(int id) {
        employeeRepository.deleteById(id);
    }

    @Override
    public void update(Employee employee) {
        employeeRepository.save(employee);
    }
    
    @Override
    public Employee linkEmployeeToMember(int id, String userId) {
        // Find the employee
        Employee employee = findById(id);
        if (employee == null) {
            throw new RuntimeException("Employee not found with id - " + id);
        }
        
        // Find the member
        Member member = memberRepository.findById(userId).orElse(null);
        if (member == null) {
            throw new RuntimeException("Member not found with userId - " + userId);
        }
        
        // Link them together
        employee.setMember(member);
        
        // Save and return the updated employee
        return employeeRepository.save(employee);
    }
}
