package com.dwa.pfe.PFE_MANAGEMENT.soutenance.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.dwa.pfe.PFE_MANAGEMENT.soutenance.entity.MembreJury;

public interface MembreJuryRepository extends JpaRepository<MembreJury, Long> {
    List<MembreJury> findByEnseignantId(Long enseignantId);
}