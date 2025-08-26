package com.myprojects.smartemployeemanagementsystem.rest;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.myprojects.smartemployeemanagementsystem.entity.Employee;
import com.myprojects.smartemployeemanagementsystem.service.EmployeeService;

@RestController
@RequestMapping("/api")
public class EmployeeRestController {

    private EmployeeService employeeService;

    @Autowired
    public EmployeeRestController(EmployeeService employeeService){
        this.employeeService = employeeService;
    }

    @GetMapping("/employees")
    public List<Employee> findAll(){
        return employeeService.findAll();
    }

    @GetMapping("/employees/{id}")
    public Employee findById(@PathVariable int id){
        Employee emp = employeeService.findById(id);
        if (emp == null) {
            throw new RuntimeException("Employee not found with id - " + id);
        }
        return emp;
    }
    @PostMapping("/employees")
    public void add(@RequestBody Employee employee){
        employeeService.save(employee);
    }

    @PutMapping("/employees")
    public void edit(@RequestBody Employee employee){
        Employee emp = employeeService.findById(employee.getId());
        if (emp == null) {
            throw new RuntimeException("Employee not found with id - " + employee.getId());
        }
        
        employeeService.update(employee);
    }
    @DeleteMapping("/employees/{id}")
    public void delete(@PathVariable int id){
        Employee emp = employeeService.findById(id);
        if (emp == null) {
            throw new RuntimeException("Employee not found with id - " + id);
        }
         employeeService.deleteById(id);
    }
    
    @PutMapping("/employees/link")
    public Employee linkEmployeeToMember(@RequestBody Map<String, String> request) {
        int id = Integer.parseInt(request.get("id"));
        String userId = request.get("userId");
        return employeeService.linkEmployeeToMember(id, userId);
    }
}
