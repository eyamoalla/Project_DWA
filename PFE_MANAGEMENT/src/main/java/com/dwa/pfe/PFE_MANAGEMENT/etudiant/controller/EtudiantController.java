package com.dwa.pfe.PFE_MANAGEMENT.etudiant.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.dwa.pfe.PFE_MANAGEMENT.etudiant.dto.InscriptionEtudiantDTO;
import com.dwa.pfe.PFE_MANAGEMENT.etudiant.entity.Niveau;
import com.dwa.pfe.PFE_MANAGEMENT.etudiant.service.EtudiantService;

import jakarta.validation.Valid;

@Controller
public class EtudiantController {
    private final EtudiantService etudiantService;

    public EtudiantController(EtudiantService etudiantService) {
        this.etudiantService = etudiantService;
    }

    @GetMapping("/inscription")
    public String afficherInscription(Model model) {

        model.addAttribute("inscriptionDTO", new InscriptionEtudiantDTO());
        model.addAttribute("niveaux", Niveau.values());

        return "etudiant/inscription";
    }

    @PostMapping("/inscription")
    public String inscrire(
            @Valid @ModelAttribute("inscriptionDTO") InscriptionEtudiantDTO inscriptionDTO,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (!inscriptionDTO.getPassword()
                .equals(inscriptionDTO.getConfirmPassword())) {
            result.rejectValue(
                    "confirmPassword",
                    "error.confirmPassword",
                    "Les mots de passe ne correspondent pas.");
        }

        if (result.hasErrors()) {
            model.addAttribute("niveaux", Niveau.values());
            return "etudiant/inscription";
        }

        try {
            etudiantService.inscrireEtudiant(inscriptionDTO);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Votre compte a été créé avec succès. Vous pouvez vous connecter.");

            return "redirect:/login";

        } catch (IllegalArgumentException e) {
            model.addAttribute("niveaux", Niveau.values());
            model.addAttribute("errorMessage", e.getMessage());

            return "etudiant/inscription";
        }
    }
}
