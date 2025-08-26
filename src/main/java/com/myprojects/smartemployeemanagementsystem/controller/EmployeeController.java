package com.myprojects.smartemployeemanagementsystem.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.myprojects.smartemployeemanagementsystem.entity.Employee;
import com.myprojects.smartemployeemanagementsystem.entity.Member;
import com.myprojects.smartemployeemanagementsystem.service.EmployeeService;
import com.myprojects.smartemployeemanagementsystem.service.MemberService;



@Controller
public class EmployeeController {

    EmployeeService employeeService;
    MemberService memberService;

    public EmployeeController (EmployeeService employeeService, MemberService memberService){
        this.employeeService=employeeService;
        this.memberService=memberService;
    }

    // show list for employees

    @GetMapping("/employees/list")
    public String listEmployees(Model model){
        
        List<Employee> employees = employeeService.findAll();
        
        model.addAttribute("employees",employees);

        return "list-employees";
    }

    @GetMapping("/employees/add")
    public String addForm(Model theModel) {
        
        Employee employee = new Employee();

        theModel.addAttribute("employee", employee);

        return "add-employee-form";
    }

    @GetMapping("/employees/edit/{id}")
    public String editForm(@PathVariable int id, Model theModel) {
        
        Employee employee = employeeService.findById(id);

        theModel.addAttribute("employee", employee);
        
        return "add-employee-form";
    }

    @PostMapping("/employees/save")
public String saveEmployee(@ModelAttribute("employee") Employee emp,
                         @RequestParam(required = false) String userId) {
    
    if (userId != null && !userId.trim().isEmpty()) {
        Member member = memberService.findByUserId(userId);
//

        if (member != null) {
            // allow linking only if this member has no employee,
            // or is already linked to the same employee being saved
            if (member.getEmployee() == null || member.getEmployee().getId() == emp.getId()) {

                emp.setMember(member);
            }
        }

    }
    
    employeeService.save(emp);
    return "redirect:/employees/list";
}
    
    
}
