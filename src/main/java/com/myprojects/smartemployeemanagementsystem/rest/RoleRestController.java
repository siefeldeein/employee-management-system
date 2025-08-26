package com.myprojects.smartemployeemanagementsystem.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.myprojects.smartemployeemanagementsystem.entity.Role;
import com.myprojects.smartemployeemanagementsystem.service.RoleService;

@RestController
@RequestMapping("/api")
public class RoleRestController {

    private RoleService roleService;

    @Autowired
    public RoleRestController(RoleService roleService) {
        this.roleService = roleService;
    }

    @GetMapping("/roles")
    public List<Role> findAll() {
        return roleService.findAll();
    }

    @GetMapping("/roles/{roleId}")
    public Role findById(@PathVariable int roleId) {
        Role role = roleService.findById(roleId);
        if (role == null) {
            throw new RuntimeException("Role not found with roleId - " + roleId);
        }
        return role;
    }

    @PostMapping("/roles")
    public void add(@RequestBody Role role) {
        roleService.save(role);
    }

    @PutMapping("/roles")
    public void edit(@RequestBody Role role) {
        Role existingRole = roleService.findById(role.getRoleId());
        if (existingRole == null) {
            throw new RuntimeException("Role not found with roleId - " + role.getRoleId());
        }
        roleService.update(role);
    }

    @DeleteMapping("/roles/{roleId}")
    public void delete(@PathVariable int roleId) {
        Role role = roleService.findById(roleId);
        if (role == null) {
            throw new RuntimeException("Role not found with roleId - " + roleId);
        }
        roleService.deleteById(roleId);
    }
}
