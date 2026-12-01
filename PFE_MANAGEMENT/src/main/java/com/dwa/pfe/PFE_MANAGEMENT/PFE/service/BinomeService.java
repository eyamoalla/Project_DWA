package com.dwa.pfe.PFE_MANAGEMENT.PFE.service;

import com.dwa.pfe.PFE_MANAGEMENT.PFE.dto.SujetDispoResponse;
import com.dwa.pfe.PFE_MANAGEMENT.PFE.entity.PFE;
import com.dwa.pfe.PFE_MANAGEMENT.PFE.repository.PFERepository;
import com.dwa.pfe.PFE_MANAGEMENT.etudiant.entity.Etudiant;
import com.dwa.pfe.PFE_MANAGEMENT.etudiant.service.EtudiantService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.dwa.pfe.PFE_MANAGEMENT.etudiant.repository.EtudiantRepository;
import java.util.List;

@Service
public class BinomeService {

    private final EtudiantRepository etudiantRepository;
    private final PFERepository pfeRepository;

    public BinomeService(EtudiantRepository etudiantRepository, PFERepository pfeRepository) {
        this.etudiantRepository = etudiantRepository;
        this.pfeRepository = pfeRepository;

    }

    private PFE monInvitation(Integer pfeId, Etudiant moi) {
        PFE pfe = pfeRepository.findById(pfeId).orElseThrow();
        if (pfe.getBinomeInvite() == null
                || !pfe.getBinomeInvite().getId().equals(moi.getId())) {
            throw new IllegalStateException("Invitation introuvable.");
        }
        return pfe;
    }

    @PreAuthorize("hasRole('ETUDIANT')")
    @Transactional
    public void accepter(Integer pfeId, String username) {
        Etudiant moi = etudiantRepository.findByUserUsername(username).orElseThrow();
        PFE pfe = monInvitation(pfeId, moi);
        if (moi.getPfe() != null) {
            throw new IllegalStateException("Vous avez déjà un PFE.");
        }
        moi.setPfe(pfe);
        pfe.setBinomeInvite(null);
    }

    @PreAuthorize("hasRole('ETUDIANT')")
    @Transactional(readOnly = true)
    public List<SujetDispoResponse> listerInvitations(String username) {
        Etudiant moi = etudiantRepository.findByUserUsername(username).orElseThrow();
        return pfeRepository.findByBinomeInviteId(moi.getId()).stream()
                .map(p -> new SujetDispoResponse(p.getId(), p.getSujet().getTitre(),
                        p.getSujet().getTechnologies(), p.getSujet().getEntrepriseAcceuil()))
                .toList();
    }
}
