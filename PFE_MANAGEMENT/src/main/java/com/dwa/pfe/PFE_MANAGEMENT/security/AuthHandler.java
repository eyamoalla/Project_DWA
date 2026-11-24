package com.dwa.pfe.PFE_MANAGEMENT.security;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

@Component
public class AuthHandler
        implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(
            HttpServletRequest request,
            HttpServletResponse response,
            Authentication authentication)
            throws IOException, ServletException {

        String redirectUrl = "/";

        if (authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority()
                    .equals("ROLE_ADMINISTRATEUR"))) {
            redirectUrl = "/admin/dashboard";

        } else if (authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority()
                    .equals("ROLE_ENSEIGNANT"))) {
            redirectUrl = "/enseignant/dashboard";

        } else if (authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority()
                    .equals("ROLE_ETUDIANT"))) {
            redirectUrl = "/etudiant/dashboard";
        }

        response.sendRedirect(
            request.getContextPath() + redirectUrl
        );
    }
}