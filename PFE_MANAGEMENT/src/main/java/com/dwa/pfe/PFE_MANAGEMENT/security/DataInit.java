package com.dwa.pfe.PFE_MANAGEMENT.security;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.dwa.pfe.PFE_MANAGEMENT.user.Role;
import com.dwa.pfe.PFE_MANAGEMENT.user.User;
import com.dwa.pfe.PFE_MANAGEMENT.user.UserRepo;
import com.dwa.pfe.PFE_MANAGEMENT.enseignant.entity.Enseignant;
import com.dwa.pfe.PFE_MANAGEMENT.enseignant.repository.EnseignantRepository;
@Component
public class DataInit implements CommandLineRunner {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private EnseignantRepository enseignantRepo;

    @Override
    public void run(String... args) {
        if (userRepo.count() == 0) {
            creer("admin", "admin123", Role.ADMINISTRATEUR);
            creer("prof1", "prof123", Role.ENSEIGNANT);
        }
        if (enseignantRepo.findByUserUsername("prof1").isEmpty()) {
            Enseignant e = new Enseignant();
            e.setNom("Ben Ali");
            e.setPrenom("Sami");
            e.setNbMaxPFE(5);
            e.setUser(userRepo.findByUsername("prof1").orElseThrow());
            enseignantRepo.save(e);
}
       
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