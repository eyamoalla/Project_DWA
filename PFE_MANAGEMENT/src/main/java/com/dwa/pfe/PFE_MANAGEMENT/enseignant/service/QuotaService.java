package com.dwa.pfe.PFE_MANAGEMENT.enseignant.service;

import org.springframework.stereotype.Service;

import com.dwa.pfe.PFE_MANAGEMENT.enseignant.entity.Enseignant;
import com.dwa.pfe.PFE_MANAGEMENT.enseignant.repository.EnseignantRepository;
import lombok.Getter;
import com.dwa.pfe.PFE_MANAGEMENT.PFE.repository.PFERepository;

@Service
public class QuotaService {
    private final EnseignantRepository enseignantRepo;
    private final PFERepository pfeRepo;

    public QuotaService(EnseignantRepository enseignantRepo, PFERepository pfeRepo) {
        this.enseignantRepo = enseignantRepo;
        this.pfeRepo = pfeRepo;
    }

    public long compterPfes(Long id) {
        return pfeRepo.countByEncadrantId(id);
    }

    public long placesRestantes(Long id) {
        Enseignant e = enseignantRepo.findById(id).orElseThrow();
        return Math.max(0, e.getNbMaxPFE() - compterPfes(id));
    }

    public void verifierQuota(Long id) {
        if (placesRestantes(id) == 0) {
            throw new IllegalStateException("Quota atteint pour cet enseignant.");
        }
    }
}
