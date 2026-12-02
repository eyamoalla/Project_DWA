package com.dwa.pfe.PFE_MANAGEMENT.PFE.service;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.dwa.pfe.PFE_MANAGEMENT.PFE.entity.EtatPFE;
import com.dwa.pfe.PFE_MANAGEMENT.PFE.entity.PFE;
import com.dwa.pfe.PFE_MANAGEMENT.PFE.repository.PFERepository;
import com.dwa.pfe.PFE_MANAGEMENT.etudiant.entity.Niveau;
import com.dwa.pfe.PFE_MANAGEMENT.user.Role;

@Service
public class ValidationService {
    private final PfeWorkflowService workflow;
    private final PFERepository pfeRepo;

    public ValidationService(PFERepository pfeRepo, PfeWorkflowService workflow) {
        this.pfeRepo = pfeRepo;
        this.workflow = workflow;
    }

    @PreAuthorize("hasRole('ADMINISTRATEUR')")
    @Transactional
    public void valider(Integer pfeId) {
        PFE pfe = pfeRepo.findById(pfeId).orElseThrow();
        if (pfe.getEtat() != EtatPFE.DEPOSE) {
            throw new IllegalStateException("Seul un PFE déposé peut être validé.");
        }
        boolean licence = pfe.getEtudiants().stream()
                .anyMatch(e -> e.getNiveau() == Niveau.LICENCE);
        if (licence && pfe.getEtudiants().size() != 2) {
            throw new IllegalStateException("Le binôme n'a pas encore confirmé.");
        }
        workflow.changerEtat(pfe, EtatPFE.VALIDE, Role.ADMINISTRATEUR);
        ;
    }
}
