package com.example.crud.dao;

import com.example.crud.model.Role;
import java.util.List;

public interface RoleDao {
    List<Role> findAll();
    Role findByName(String name);
    void save(Role role);
}