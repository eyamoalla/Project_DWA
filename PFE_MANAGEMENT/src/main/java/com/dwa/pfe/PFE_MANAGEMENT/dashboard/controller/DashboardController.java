package com.dwa.pfe.PFE_MANAGEMENT.dashboard.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.security.access.prepost.PreAuthorize;

@Controller
public class DashboardController {

    @GetMapping("/admin/dashboard")
    @PreAuthorize("hasRole('ADMINISTRATEUR')")
    public String admin() {
        return "admin/dashboard";
    }

    @GetMapping("/enseignant/dashboard")
    @PreAuthorize("hasRole('ENSEIGNANT')")
    public String enseignant() {
        return "enseignant/dashboard";
    }

    @GetMapping("/etudiant/dashboard")
    @PreAuthorize("hasRole('ETUDIANT')")
    public String etudiant() {
        return "etudiant/dashboard";
    }
}
