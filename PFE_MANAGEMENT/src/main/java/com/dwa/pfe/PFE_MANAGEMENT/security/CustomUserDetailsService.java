package com.dwa.pfe.PFE_MANAGEMENT.security;

import com.dwa.pfe.PFE_MANAGEMENT.user.User;
import com.dwa.pfe.PFE_MANAGEMENT.user.UserRepo;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService
        implements UserDetailsService {

    private final UserRepo repository;

    public CustomUserDetailsService(
            UserRepo repository) {
        this.repository = repository;
    }

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        User utilisateur = repository
            .findByUsername(username)
            .orElseThrow(() ->
                new UsernameNotFoundException(
                    "Utilisateur introuvable"
                )
            );

        return  org.springframework.security.core.userdetails.User.builder()
            .username(utilisateur.getUsername())
            .password(utilisateur.getPassword())
            .roles(utilisateur.getRole().name())
            .disabled(!utilisateur.isEnabled())
            .build();
    }
}