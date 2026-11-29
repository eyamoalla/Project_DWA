package com.dwa.pfe.PFE_MANAGEMENT.enseignant.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dwa.pfe.PFE_MANAGEMENT.enseignant.entity.Enseignant;

public interface EnseignantRepository extends JpaRepository<Enseignant, Long> {
    Optional<Enseignant> findByUserUsername(String username);
}