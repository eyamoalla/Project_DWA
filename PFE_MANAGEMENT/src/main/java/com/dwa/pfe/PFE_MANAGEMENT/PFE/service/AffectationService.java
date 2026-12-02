package com.dwa.pfe.PFE_MANAGEMENT.PFE.service;

import com.dwa.pfe.PFE_MANAGEMENT.PFE.entity.EtatPFE;
import com.dwa.pfe.PFE_MANAGEMENT.PFE.entity.PFE;
import com.dwa.pfe.PFE_MANAGEMENT.PFE.repository.PFERepository;
import com.dwa.pfe.PFE_MANAGEMENT.enseignant.entity.Enseignant;
import com.dwa.pfe.PFE_MANAGEMENT.enseignant.repository.EnseignantRepository;
import com.dwa.pfe.PFE_MANAGEMENT.enseignant.service.QuotaService;
import com.dwa.pfe.PFE_MANAGEMENT.sujet.dto.SujetResponse;
import com.dwa.pfe.PFE_MANAGEMENT.user.Role;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Value;
import java.time.LocalDate;
import java.util.List;
import com.dwa.pfe.PFE_MANAGEMENT.PFE.dto.SujetDispoResponse;

@Service
public class AffectationService {
    private final PFERepository pfeRepo;
    private final QuotaService quotaService;
    private final EnseignantRepository enseignantRepo;
    private final LocalDate dateLimite;
    private final PfeWorkflowService workflowService;

    @PreAuthorize("hasRole('ENSEIGNANT')")
    @Transactional
    public void choisirPfe(Integer pfeId, String username) {
        Enseignant e = enseignantRepo.findByUserUsername(username).orElseThrow();
        PFE pfe = pfeRepo.findById(pfeId).orElseThrow();
        if (pfe.getEtat() != EtatPFE.VALIDE || pfe.getEncadrant() != null) {
            throw new IllegalStateException("Ce PFE n'est pas disponible.");
        }
        quotaService.verifierQuota(e.getId());
        pfe.setEncadrant(e);
        workflowService.changerEtat(pfe, EtatPFE.ENCADRE, Role.ENSEIGNANT);

    }

    @PreAuthorize("hasRole('ENSEIGNANT')")
    @Transactional(readOnly = true)
    public List<SujetDispoResponse> listerDisponibles() {
        return pfeRepo.findByEtatAndEncadrantIsNull(EtatPFE.VALIDE).stream()
                .map(p -> new SujetDispoResponse(
                        p.getId(), p.getSujet().getTitre(),
                        p.getSujet().getTechnologies(),
                        p.getSujet().getEntrepriseAcceuil()))
                .toList();
    }

    public AffectationService(PFERepository pfeRepo, QuotaService quotaService,
            EnseignantRepository enseignantRepo, PfeWorkflowService workflowService,
            @Value("${pfe.desistement.date-limite}") String dateLimite) {
        this.pfeRepo = pfeRepo;
        this.quotaService = quotaService;
        this.enseignantRepo = enseignantRepo;
        this.workflowService = workflowService;
        this.dateLimite = LocalDate.parse(dateLimite);
    }

    @PreAuthorize("hasRole('ENSEIGNANT')")
    @Transactional
    public void seDesister(Integer pfeId, String username) {
        seDesister(pfeId, username, LocalDate.now());
    }

    void seDesister(Integer pfeId, String username, LocalDate aujourdhui) {
        Enseignant e = enseignantRepo.findByUserUsername(username).orElseThrow();
        PFE pfe = pfeRepo.findById(pfeId).orElseThrow();
        if (pfe.getEncadrant() == null || !pfe.getEncadrant().getId().equals(e.getId())
                || pfe.getEtat() != EtatPFE.ENCADRE) {
            throw new IllegalStateException("Désistement impossible pour ce PFE.");
        }
        if (aujourdhui.isAfter(dateLimite)) {
            throw new IllegalStateException("La date limite de désistement est dépassée.");
        }
        pfe.setEncadrant(null);
        workflowService.changerEtat(pfe, EtatPFE.VALIDE, Role.ENSEIGNANT);

    }

    @PreAuthorize("hasRole('ENSEIGNANT')")
    @Transactional(readOnly = true)
    public List<SujetResponse> mesPfes(String username) {
        Enseignant e = enseignantRepo.findByUserUsername(username).orElseThrow();
        return pfeRepo.findByEncadrantId(e.getId()).stream()
                .map(p -> new SujetResponse(p.getId(), p.getSujet().getTitre(),
                        p.getSujet().getDescription(), p.getSujet().getTechnologies(),
                        p.getSujet().getEntrepriseAcceuil(),
                        p.getSujet().getEncadProEv(), p.getEtat()))
                .toList();
    }

}
