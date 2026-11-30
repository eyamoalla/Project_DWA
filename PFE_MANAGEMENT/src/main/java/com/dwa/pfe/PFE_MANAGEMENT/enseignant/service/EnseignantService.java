package com.dwa.pfe.PFE_MANAGEMENT.enseignant.service;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.dwa.pfe.PFE_MANAGEMENT.enseignant.dto.CreateEnseignantRequest;
import com.dwa.pfe.PFE_MANAGEMENT.enseignant.dto.EnseignantResponse;
import com.dwa.pfe.PFE_MANAGEMENT.enseignant.entity.Enseignant;
import com.dwa.pfe.PFE_MANAGEMENT.enseignant.repository.EnseignantRepository;
import com.dwa.pfe.PFE_MANAGEMENT.user.Role;
import com.dwa.pfe.PFE_MANAGEMENT.user.User;
import com.dwa.pfe.PFE_MANAGEMENT.user.UserService;
import com.dwa.pfe.PFE_MANAGEMENT.enseignant.dto.UpdateEnseignantRequest;
import java.util.List;

@Service
public class EnseignantService {

    private final EnseignantRepository enseignantRepo;
    private final UserService userService;

    public EnseignantService(EnseignantRepository enseignantRepo, UserService userService) {
        this.enseignantRepo = enseignantRepo;
        this.userService = userService;
    }

    @PreAuthorize("hasRole('ADMINISTRATEUR')")
    @Transactional
    public Enseignant creerEnseignant(CreateEnseignantRequest request) {
        User user = userService.creerUtilisateur(
                request.getUsername(), request.getPassword(), Role.ENSEIGNANT);
        Enseignant enseignant = new Enseignant();
        enseignant.setNom(request.getNom());
        enseignant.setPrenom(request.getPrenom());
        enseignant.setNbMaxPFE(request.getNbMaxPFE());
        enseignant.setUser(user);
        return enseignantRepo.save(enseignant);
    }

    @PreAuthorize("hasRole('ADMINISTRATEUR')")
    public List<EnseignantResponse> listerEnseignants() {
    return enseignantRepo.findAll().stream()
            .map(e -> new EnseignantResponse(
                    e.getId(), e.getNom(), e.getPrenom(), e.getNbMaxPFE()))
            .toList();
}

    @PreAuthorize("hasRole('ADMINISTRATEUR')")
    public EnseignantResponse trouverEnseignant(Long id) {
        Enseignant e = enseignantRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        return new EnseignantResponse(
                e.getId(), e.getNom(), e.getPrenom(), e.getNbMaxPFE());
    }

    @PreAuthorize("hasRole('ADMINISTRATEUR')")
    @Transactional
    public void modifierEnseignant(Long id, UpdateEnseignantRequest request) {
        Enseignant e = enseignantRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        e.setNom(request.getNom());
        e.setPrenom(request.getPrenom());
        e.setNbMaxPFE(request.getNbMaxPFE());
    }
}