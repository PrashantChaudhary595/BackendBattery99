package com.battery99.controller;

import com.battery99.model.Admin;
import com.battery99.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin("*")
public class AdminController {

    @Autowired
    private AdminService service;

    @PostMapping("/login")
    public String login(@RequestBody Admin admin) {
        return service.login(admin.getEmail(), admin.getPassword()) ? "SUCCESS" : "FAIL";
    }
    
    // ✅ SIGNUP API
    @PostMapping("/signup")
    public String signup(@RequestBody Admin admin) {
        service.signup(admin);
        return "Admin registered successfully";
    }
}