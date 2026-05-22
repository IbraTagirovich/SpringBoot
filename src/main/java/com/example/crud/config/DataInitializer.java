package com.example.crud.config;

import com.example.crud.dao.RoleDao;
import com.example.crud.model.Role;
import com.example.crud.model.User;
import com.example.crud.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RoleDao roleDao;
    private final UserService userService;

    @Autowired
    public DataInitializer(RoleDao roleDao, UserService userService) {
        this.roleDao = roleDao;
        this.userService = userService;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        Role roleAdmin = roleDao.findByName("ROLE_ADMIN");
        if (roleAdmin == null) {
            roleAdmin = new Role("ROLE_ADMIN");
            roleDao.save(roleAdmin);
        }
        Role roleUser = roleDao.findByName("ROLE_USER");
        if (roleUser == null) {
            roleUser = new Role("ROLE_USER");
            roleDao.save(roleUser);
        }

        if (userService.getUserByEmail("admin@example.com") == null) {
            Set<Role> roles = new HashSet<>();
            roles.add(roleAdmin);
            roles.add(roleUser);
            User admin = new User("Admin", "admin@example.com", "admin123", roles);
            userService.addUser(admin, roles);
            System.out.println("Создан администратор: admin@example.com / admin123");
        }

        if (userService.getUserByEmail("user@example.com") == null) {
            Set<Role> roles = new HashSet<>();
            roles.add(roleUser);
            User user = new User("User", "user@example.com", "user123", roles);
            userService.addUser(user, roles);
            System.out.println("Создан пользователь: user@example.com / user123");
        }
    }
}