package com.dwa.pfe.PFE_MANAGEMENT.PFE.controller;

import com.dwa.pfe.PFE_MANAGEMENT.PFE.service.AffectationService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.ui.Model;
import org.springframework.security.core.Authentication;

@Controller
public class EnseignantSujetController {
    private final AffectationService affectationService;

    public EnseignantSujetController(AffectationService affectationService) {
        this.affectationService = affectationService;
    }

    @GetMapping("/enseignant/sujets")
    public String lister(Model model) {
        model.addAttribute("sujets", affectationService.listerDisponibles());
        return "enseignant/sujets";
    }

    @PostMapping("/enseignant/sujets/{id}/choisir")
    public String choisir(@PathVariable Integer id, Authentication authentication,
            RedirectAttributes redirect) {
        try {
            affectationService.choisirPfe(id, authentication.getName());
            redirect.addFlashAttribute("successMessage", "Sujet choisi.");
        } catch (IllegalStateException e) {
            redirect.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/enseignant/sujets";
    }

    @GetMapping("/enseignant/pfes")
    public String mesPfes(Authentication auth, Model model) {
        model.addAttribute("pfes", affectationService.mesPfes(auth.getName()));
        return "enseignant/pfes";
    }

    @PostMapping("/enseignant/pfes/{id}/desister")
    public String desister(@PathVariable Integer id, Authentication auth,
            RedirectAttributes redirect) {
        try {
            affectationService.seDesister(id, auth.getName());
            redirect.addFlashAttribute("successMessage", "Désistement enregistré.");
        } catch (IllegalStateException e) {
            redirect.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/enseignant/pfes";
    }

}
