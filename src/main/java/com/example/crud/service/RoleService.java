package com.example.crud.service;

import com.example.crud.model.Role;
import java.util.List;

public interface RoleService {
    List<Role> getAllRoles();
    Role findByName(String name);
}