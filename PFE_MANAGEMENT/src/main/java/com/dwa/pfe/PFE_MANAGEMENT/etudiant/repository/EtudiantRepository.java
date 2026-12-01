package com.dwa.pfe.PFE_MANAGEMENT.etudiant.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dwa.pfe.PFE_MANAGEMENT.etudiant.entity.Etudiant;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
    Optional<Etudiant> findByUserUsername(String username);
    boolean existsByMatricule(String matricule);
    Optional<Etudiant> findByMatricule(String matricule);
}