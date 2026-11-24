package com.dwa.pfe.PFE_MANAGEMENT.user;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepo repository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
    		UserRepo repository,
            PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public User creerUtilisateur(
            String username,
            String rawPassword,
            Role role) {

        if (repository.existsByUsername(username)) {
            throw new IllegalArgumentException(
                "Ce nom d'utilisateur existe déjà."
            );
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(
            passwordEncoder.encode(rawPassword)
        );
        user.setRole(role);
        user.setEnabled(true);

        return repository.save(user);
    }
}