package com.myprojects.smartemployeemanagementsystem.service;

import com.myprojects.smartemployeemanagementsystem.entity.Role;

import java.util.List;

public interface RoleService {

    List<Role> findAll();

    Role findById(int roleId);

//    List<Role> findByUserId(String userId);

    void save(Role role);

    void deleteById(int roleId);

    void update(Role role);
}
