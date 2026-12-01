package com.dwa.pfe.PFE_MANAGEMENT.sujet.controller;

import com.dwa.pfe.PFE_MANAGEMENT.sujet.service.SujetService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.ui.Model;
import org.springframework.security.core.Authentication;
import com.dwa.pfe.PFE_MANAGEMENT.PFE.service.ValidationService;

@Controller
public class AdminSujetController {

    private final SujetService sujetService;
    private final ValidationService validationService;

    public AdminSujetController(SujetService sujetService, ValidationService validationService) {
        this.sujetService = sujetService;
        this.validationService = validationService;
    }

    @GetMapping("/admin/sujets")
    public String lister(Model model) {
        model.addAttribute("sujets", sujetService.listerSujets());
        return "sujet/liste";
    }

    @GetMapping("/admin/sujets/{id}")
    public String details(@PathVariable Integer id, Model model) {
        model.addAttribute("sujet", sujetService.trouverSujet(id));
        model.addAttribute("retour", "/admin/sujets");
        return "sujet/details";
    }

    @PostMapping("/admin/sujets/{id}/valider")
    public String valider(@PathVariable Integer id, RedirectAttributes redirect) {
        try {
            validationService.valider(id);
            redirect.addFlashAttribute("successMessage", "Sujet validé.");
        } catch (IllegalStateException e) {
            redirect.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/admin/sujets";
    }
}
