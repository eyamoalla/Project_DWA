package com.dwa.pfe.PFE_MANAGEMENT.sujet.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.security.core.Authentication;
import com.dwa.pfe.PFE_MANAGEMENT.sujet.dto.CreateSujetRequest;
import com.dwa.pfe.PFE_MANAGEMENT.sujet.service.SujetService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import com.dwa.pfe.PFE_MANAGEMENT.sujet.dto.UpdateSujetRequest;

@Controller
public class EtudiantSujetController {

    private final SujetService sujetService;

    public EtudiantSujetController(SujetService sujetService) {
        this.sujetService = sujetService;
    }

    @GetMapping("/etudiant/sujet/nouveau")
    public String nouveau(Model model) {
        model.addAttribute("sujetRequest", new CreateSujetRequest());
        return "sujet/nouveau";
    }

    @PostMapping("/etudiant/sujet")
    public String deposer(
            @Valid @ModelAttribute("sujetRequest") CreateSujetRequest request,
            BindingResult result, Authentication authentication,
            Model model, RedirectAttributes redirect) {
        if (result.hasErrors()) {
            return "sujet/nouveau";
        }
        try {
            sujetService.deposer(request, authentication.getName());
        } catch (IllegalStateException e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "sujet/nouveau";
        }
        redirect.addFlashAttribute("successMessage", "Sujet déposé.");
        return "redirect:/etudiant/sujet/nouveau";
    }

    @ModelAttribute("estLicence")
    public boolean estLicence(Authentication authentication) {
        return sujetService.estLicence(authentication.getName());
    }

    @GetMapping("/etudiant/sujet")
    public String monSujet(Authentication auth, Model model) {
        model.addAttribute("sujet", sujetService.monSujet(auth.getName()));
        model.addAttribute("retour", "/etudiant/dashboard");
        return "sujet/details";
    }

    @GetMapping("/etudiant/sujet/modifier")
    public String modifier(Authentication auth, Model model, RedirectAttributes redirect) {
        try {
            model.addAttribute("modifierRequest",
                    sujetService.preparerModification(auth.getName()));
        } catch (IllegalStateException e) {
            redirect.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/etudiant/sujet";
        }
        return "sujet/modifier";
    }

    @PostMapping("/etudiant/sujet/modifier")
    public String enregistrer(
            @Valid @ModelAttribute("modifierRequest") UpdateSujetRequest request,
            BindingResult result, Authentication auth, RedirectAttributes redirect) {
        if (result.hasErrors()) {
            return "sujet/modifier";
        }
        try {
            sujetService.modifier(request, auth.getName());
            redirect.addFlashAttribute("successMessage", "Sujet modifié.");
        } catch (IllegalStateException e) {
            redirect.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/etudiant/sujet";
    }
}
