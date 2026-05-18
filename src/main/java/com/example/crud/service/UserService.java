package com.example.crud.service;

import com.example.crud.model.Role;
import com.example.crud.model.User;
import java.util.List;
import java.util.Set;

public interface UserService {
    List<User> getAllUsers();
    User getUserById(Long id);
    User getUserByEmail(String email);
    void addUser(User user, Set<Role> roles);
    void updateUser(User user, Set<Role> roles);
    void deleteUser(Long id);
    List<Role> getAllRoles();
}