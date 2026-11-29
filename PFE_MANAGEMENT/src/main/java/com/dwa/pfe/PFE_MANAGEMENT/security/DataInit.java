package com.dwa.pfe.PFE_MANAGEMENT.security;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.dwa.pfe.PFE_MANAGEMENT.user.Role;
import com.dwa.pfe.PFE_MANAGEMENT.user.User;
import com.dwa.pfe.PFE_MANAGEMENT.user.UserRepo;

@Component
public class DataInit implements CommandLineRunner {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepo.count() > 0) {
            return; // users already created
        }
        creer("admin", "admin123", Role.ADMINISTRATEUR);
        creer("prof1", "prof123", Role.ENSEIGNANT);
        creer("etudiant1", "etud123", Role.ETUDIANT);
    }

    private void creer(String username, String password, Role role) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(role);
        user.setEnabled(true);
        userRepo.save(user);
    }
}