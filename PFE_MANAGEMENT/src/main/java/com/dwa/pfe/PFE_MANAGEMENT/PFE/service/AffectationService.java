package com.dwa.pfe.PFE_MANAGEMENT.PFE.service;

import com.dwa.pfe.PFE_MANAGEMENT.PFE.entity.EtatPFE;
import com.dwa.pfe.PFE_MANAGEMENT.PFE.entity.PFE;
import com.dwa.pfe.PFE_MANAGEMENT.PFE.repository.PFERepository;
import com.dwa.pfe.PFE_MANAGEMENT.enseignant.entity.Enseignant;
import com.dwa.pfe.PFE_MANAGEMENT.enseignant.repository.EnseignantRepository;
import com.dwa.pfe.PFE_MANAGEMENT.enseignant.service.QuotaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import com.dwa.pfe.PFE_MANAGEMENT.PFE.dto.SujetDispoResponse;

@Service
public class AffectationService {
    private final PFERepository pfeRepo;
    private final QuotaService quotaService;
    private final EnseignantRepository enseignantRepo;

    @Autowired
    public AffectationService(PFERepository pfeRepo, QuotaService quotaService, EnseignantRepository enseignantRepo) {
        this.pfeRepo = pfeRepo;
        this.quotaService = quotaService;
        this.enseignantRepo = enseignantRepo;
    }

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
        pfe.setEtat(EtatPFE.ENCADRE);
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

}
