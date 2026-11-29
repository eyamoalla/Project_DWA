package com.dwa.pfe.PFE_MANAGEMENT.dashboard.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @GetMapping("/admin/dashboard")
    public String admin() {
        return "admin/dashboard";
    }

    @GetMapping("/enseignant/dashboard")
    public String enseignant() {
        return "enseignant/dashboard";
    }

    @GetMapping("/etudiant/dashboard")
    public String etudiant() {
        return "etudiant/dashboard";
    }
}
