package com.dwa.pfe.PFE_MANAGEMENT.enseignant.service;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.dwa.pfe.PFE_MANAGEMENT.enseignant.dto.CreateEnseignantRequest;
import com.dwa.pfe.PFE_MANAGEMENT.enseignant.dto.EnseignantResponse;
import com.dwa.pfe.PFE_MANAGEMENT.enseignant.dto.PfeEncadreResponse;
import com.dwa.pfe.PFE_MANAGEMENT.enseignant.dto.SoutenanceJuryResponse;
import com.dwa.pfe.PFE_MANAGEMENT.enseignant.entity.Enseignant;
import com.dwa.pfe.PFE_MANAGEMENT.enseignant.repository.EnseignantRepository;
import com.dwa.pfe.PFE_MANAGEMENT.user.Role;
import com.dwa.pfe.PFE_MANAGEMENT.user.User;
import com.dwa.pfe.PFE_MANAGEMENT.user.UserService;
import com.dwa.pfe.PFE_MANAGEMENT.enseignant.dto.UpdateEnseignantRequest;
import java.util.List;
import com.dwa.pfe.PFE_MANAGEMENT.PFE.repository.PFERepository;
import com.dwa.pfe.PFE_MANAGEMENT.soutenance.repository.MembreJuryRepository;

@Service
public class EnseignantService {

    private final EnseignantRepository enseignantRepo;
    private final PFERepository pfeRepo;
    private final UserService userService;
    private final MembreJuryRepository membreJuryRepo;

    public EnseignantService(EnseignantRepository enseignantRepo, UserService userService, PFERepository pfeRepo,
            MembreJuryRepository membreJuryRepo) {
        this.enseignantRepo = enseignantRepo;
        this.userService = userService;
        this.pfeRepo = pfeRepo;
        this.membreJuryRepo = membreJuryRepo;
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
        if (request.getNbMaxPFE() < pfeRepo.countByEncadrantId(id)) {
            throw new IllegalArgumentException(
                "Le maximum est inférieur au nombre de PFE déjà encadrés.");
        }
        e.setNom(request.getNom());
        e.setPrenom(request.getPrenom());
        e.setNbMaxPFE(request.getNbMaxPFE());
    }

    @PreAuthorize("hasRole('ADMINISTRATEUR')")
    @Transactional(readOnly = true) // needed to read the sujet
    public List<PfeEncadreResponse> listerPfesEncadres(Long id) {
        return pfeRepo.findByEncadrantId(id).stream()
                .map(p -> new PfeEncadreResponse(
                        p.getSujet().getTitre(), p.getEtat()))
                .toList();
    }

    @PreAuthorize("hasRole('ADMINISTRATEUR')")
    @Transactional(readOnly = true)
    public List<SoutenanceJuryResponse> listerSoutenances(Long id) {
        return membreJuryRepo.findByEnseignantId(id).stream()
                .map(m -> new SoutenanceJuryResponse(
                        m.getSoutenance().getPfe().getSujet().getTitre(),
                        m.getSoutenance().getDate(), m.getSoutenance().getHeure(),
                        m.getSoutenance().getSalle(), m.getRole()))
                .toList();
    }
}