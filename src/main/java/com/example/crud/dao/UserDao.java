package com.example.crud.dao;

import com.example.crud.model.User;
import java.util.List;

public interface UserDao {
    List<User> findAll();
    User findById(Long id);
    User findByEmail(String email);
    void save(User user);
    void update(User user);
    void delete(Long id);
}