package com.example.crud.controller;

import com.example.crud.model.Role;
import com.example.crud.model.User;
import com.example.crud.service.RoleService;
import com.example.crud.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.Set;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final UserService userService;
    private final RoleService roleService;

    @Autowired
    public AdminController(UserService userService, RoleService roleService) {
        this.userService = userService;
        this.roleService = roleService;
    }

    @GetMapping("/users")
    public String listUsers(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "admin/user-list";
    }

    @GetMapping("/users/new")
    public String showAddForm(Model model) {
        model.addAttribute("user", new User());
        model.addAttribute("allRoles", roleService.getAllRoles());
        return "admin/user-form";
    }

    @PostMapping("/users")
    public String addUser(@ModelAttribute User user, @RequestParam(value = "roles", required = false) Long[] roleIds) {
        Set<Role> roles = new HashSet<>();
        if (roleIds != null) {
            for (Long id : roleIds) {
                Role role = roleService.getAllRoles().stream().filter(r -> r.getId().equals(id)).findFirst().orElse(null);
                if (role != null) roles.add(role);
            }
        }
        userService.addUser(user, roles);
        return "redirect:/admin/users";
    }

    @GetMapping("/users/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        User user = userService.getUserById(id);
        model.addAttribute("user", user);
        model.addAttribute("allRoles", roleService.getAllRoles());
        return "admin/user-form";
    }

    @PostMapping("/users/update")
    public String updateUser(@ModelAttribute User user, @RequestParam(value = "roles", required = false) Long[] roleIds) {
        Set<Role> roles = new HashSet<>();
        if (roleIds != null) {
            for (Long id : roleIds) {
                Role role = roleService.getAllRoles().stream().filter(r -> r.getId().equals(id)).findFirst().orElse(null);
                if (role != null) roles.add(role);
            }
        }
        userService.updateUser(user, roles);
        return "redirect:/admin/users";
    }

    @GetMapping("/users/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return "redirect:/admin/users";
    }
}