package com.dwa.pfe.PFE_MANAGEMENT.PFE.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

import com.dwa.pfe.PFE_MANAGEMENT.PFE.entity.EtatPFE;
import com.dwa.pfe.PFE_MANAGEMENT.PFE.entity.PFE;

public interface PFERepository extends JpaRepository<PFE, Integer> {
    List<PFE> findByEncadrantId(Long encadrantId);

    long countByEncadrantId(Long encadrantId);

    List<PFE> findByEtatAndEncadrantIsNull(EtatPFE etat);

    List<PFE> findByBinomeInviteId(Long etudiantId);
}