package com.myprojects.smartemployeemanagementsystem.repository;

import com.myprojects.smartemployeemanagementsystem.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


public interface RoleRepository extends JpaRepository<Role,Integer>  {

}
