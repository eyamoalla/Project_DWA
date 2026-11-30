package com.dwa.pfe.PFE_MANAGEMENT.etudiant.service;

import org.springframework.stereotype.Service;

import com.dwa.pfe.PFE_MANAGEMENT.etudiant.dto.InscriptionEtudiantDTO;
import com.dwa.pfe.PFE_MANAGEMENT.etudiant.entity.Etudiant;
import com.dwa.pfe.PFE_MANAGEMENT.etudiant.entity.Niveau;
import com.dwa.pfe.PFE_MANAGEMENT.etudiant.repository.EtudiantRepository;
import com.dwa.pfe.PFE_MANAGEMENT.user.Role;
import com.dwa.pfe.PFE_MANAGEMENT.user.User;
import com.dwa.pfe.PFE_MANAGEMENT.user.UserService;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EtudiantService {
private final EtudiantRepository etudiantRepo;
private final UserService userService;

public EtudiantService( EtudiantRepository etudiantRepo, UserService userService) {
	this.etudiantRepo = etudiantRepo ;
	this.userService = userService;
}

@Transactional
public Etudiant inscrireEtudiant(InscriptionEtudiantDTO dto) {

    if (etudiantRepo.existsByMatricule(dto.getMatricule())) {
        throw new IllegalArgumentException(
            "Ce matricule est déjà utilisé."
        );
    }

    User user = userService.creerUtilisateur(
        dto.getUsername(),
        dto.getPassword(),
        Role.ETUDIANT
    );

    Etudiant etudiant = new Etudiant();
    etudiant.setMatricule(dto.getMatricule());
    etudiant.setNom(dto.getNom());
    etudiant.setPrenom(dto.getPrenom());
    etudiant.setNiveau(dto.getNiveau());
    etudiant.setFiliere(dto.getFiliere());
    etudiant.setUser(user);

    return etudiantRepo.save(etudiant);
}
}
