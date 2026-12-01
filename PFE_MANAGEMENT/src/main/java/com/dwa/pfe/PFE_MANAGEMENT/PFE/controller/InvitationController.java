package com.dwa.pfe.PFE_MANAGEMENT.PFE.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.ui.Model;
import org.springframework.security.core.Authentication;
import com.dwa.pfe.PFE_MANAGEMENT.PFE.service.BinomeService;

@Controller
public class InvitationController {
    private final BinomeService binomeService;

    public InvitationController(BinomeService binomeService) {
        this.binomeService = binomeService;
    }

    @GetMapping("/etudiant/invitations")
    public String lister(Authentication auth, Model model) {
        model.addAttribute("invitations", binomeService.listerInvitations(auth.getName()));
        return "etudiant/invitations";
    }

    @PostMapping("/etudiant/invitations/{id}")
    public String accepter(@PathVariable Integer id, Authentication auth,
            RedirectAttributes redirect) {
        try {
            binomeService.accepter(id, auth.getName());
            redirect.addFlashAttribute("successMessage", "Binôme confirmé.");
        } catch (IllegalStateException e) {
            redirect.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/etudiant/invitations";
    }
    }
