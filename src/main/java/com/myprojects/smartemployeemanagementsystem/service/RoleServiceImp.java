package com.myprojects.smartemployeemanagementsystem.service;

import com.myprojects.smartemployeemanagementsystem.entity.Role;
import com.myprojects.smartemployeemanagementsystem.repository.RoleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoleServiceImp implements RoleService{

    private RoleRepository roleRepository;

    public RoleServiceImp(RoleRepository roleRepository){
        this.roleRepository=roleRepository;
    }

    @Override
    public List<Role> findAll() {
        return roleRepository.findAll();
    }

    @Override
    public Role findById(int roleId) {
        Optional<Role> result = roleRepository.findById(roleId);
        return result.orElse(null);
    }

//    @Override
//    public List<Role> findByUserId(String userId) {
//        return roleRepository.(userId);
//    }

    @Override
    public void save(Role role) {
        roleRepository.save(role);
    }

    @Override
    public void deleteById(int roleId) {
        roleRepository.deleteById(roleId);
    }

    @Override
    public void update(Role role) {
        roleRepository.save(role);
    }
}

