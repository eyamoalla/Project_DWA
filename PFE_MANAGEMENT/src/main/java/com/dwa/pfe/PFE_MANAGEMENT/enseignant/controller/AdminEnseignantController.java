package com.dwa.pfe.PFE_MANAGEMENT.enseignant.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.dwa.pfe.PFE_MANAGEMENT.enseignant.dto.CreateEnseignantRequest;
import com.dwa.pfe.PFE_MANAGEMENT.enseignant.dto.EnseignantResponse;
import com.dwa.pfe.PFE_MANAGEMENT.enseignant.service.EnseignantService;
import com.dwa.pfe.PFE_MANAGEMENT.enseignant.dto.UpdateEnseignantRequest;
import jakarta.validation.Valid;

@Controller
public class AdminEnseignantController {
    private final EnseignantService enseignantService;

    public AdminEnseignantController(EnseignantService enseignantService) {
        this.enseignantService = enseignantService;
    }

    @GetMapping("/admin/enseignants/nouveau")
    public String nouveau(Model model) {
        model.addAttribute("enseignantRequest", new CreateEnseignantRequest());
        return "enseignant/nouveau";
    }

    @PostMapping("/admin/enseignants")
    public String creer(
            @Valid @ModelAttribute("enseignantRequest") CreateEnseignantRequest request,
            BindingResult result, Model model, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "enseignant/nouveau";
        }
        try {
            enseignantService.creerEnseignant(request);
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "enseignant/nouveau";
        }
        redirectAttributes.addFlashAttribute("successMessage", "Enseignant créé avec succès.");
        return "redirect:/admin/enseignants/nouveau";
    }

    @GetMapping("/admin/enseignants")
    public String lister(Model model) {
        model.addAttribute("enseignants", enseignantService.listerEnseignants());
        return "enseignant/liste";
    }

    @GetMapping("/admin/enseignants/{id}")
    public String details(@PathVariable Long id, Model model) {
        model.addAttribute("enseignant", enseignantService.trouverEnseignant(id));
        model.addAttribute("pfesEncadres", enseignantService.listerPfesEncadres(id));
        model.addAttribute("soutenancesJury", enseignantService.listerSoutenances(id));
        return "enseignant/details";

    }

    @GetMapping("/admin/enseignants/{id}/modifier")
    public String modifier(@PathVariable Long id, Model model) {
        EnseignantResponse enseignant = enseignantService.trouverEnseignant(id);
        UpdateEnseignantRequest request = new UpdateEnseignantRequest();
        request.setNom(enseignant.getNom());
        request.setPrenom(enseignant.getPrenom());
        request.setNbMaxPFE(enseignant.getNbMaxPFE());
        model.addAttribute("modifierRequest", request);
        model.addAttribute("id", id);
        return "enseignant/modifier";
    }

    @PostMapping("/admin/enseignants/{id}/modifier")
    public String enregistrer(@PathVariable Long id,
            @Valid @ModelAttribute("modifierRequest") UpdateEnseignantRequest request,
            BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "enseignant/modifier";
        }
        try {
            enseignantService.modifierEnseignant(id, request);
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "enseignant/modifier";
        }
        return "redirect:/admin/enseignants/" + id;
    }

}