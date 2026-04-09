package com.battery99.service;
 
import com.battery99.model.Admin;
import com.battery99.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AdminService {

    @Autowired
    private AdminRepository repo;

    public boolean login(String email, String password) {
        Optional<Admin> admin = repo.findByEmail(email);
        return admin.isPresent() && admin.get().getPassword().equals(password);
    }
    
    

    public void signup(Admin admin) {

        // ✅ check if email already exists
        Optional<Admin> existing = repo.findByEmail(admin.getEmail());

        if (existing.isPresent()) {
            throw new RuntimeException("Email already registered");
        }

        repo.save(admin);
    }
}