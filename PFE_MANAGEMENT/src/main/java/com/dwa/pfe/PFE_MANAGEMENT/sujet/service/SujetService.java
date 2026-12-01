package com.dwa.pfe.PFE_MANAGEMENT.sujet.service;

import com.dwa.pfe.PFE_MANAGEMENT.PFE.entity.EtatPFE;
import com.dwa.pfe.PFE_MANAGEMENT.PFE.entity.PFE;
import com.dwa.pfe.PFE_MANAGEMENT.PFE.repository.PFERepository;
import com.dwa.pfe.PFE_MANAGEMENT.etudiant.entity.Etudiant;
import com.dwa.pfe.PFE_MANAGEMENT.etudiant.entity.Niveau;
import com.dwa.pfe.PFE_MANAGEMENT.etudiant.repository.EtudiantRepository;
import com.dwa.pfe.PFE_MANAGEMENT.sujet.dto.CreateSujetRequest;
import com.dwa.pfe.PFE_MANAGEMENT.sujet.dto.SujetResponse;
import com.dwa.pfe.PFE_MANAGEMENT.sujet.dto.UpdateSujetRequest;
import com.dwa.pfe.PFE_MANAGEMENT.sujet.entity.Sujet;
import com.dwa.pfe.PFE_MANAGEMENT.sujet.repository.SujetRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SujetService {

    private final SujetRepository sujetRepo;
    private final PFERepository pfeRepo;
    private final EtudiantRepository etudiantRepo;

    public SujetService(SujetRepository sujetRepo, PFERepository pfeRepo, EtudiantRepository etudiantRepo) {
        this.sujetRepo = sujetRepo;
        this.pfeRepo = pfeRepo;
        this.etudiantRepo = etudiantRepo;
    }

    @PreAuthorize("hasRole('ETUDIANT')")
    @Transactional
    public void deposer(CreateSujetRequest r, String username) {
        Etudiant etudiant = etudiantRepo.findByUserUsername(username).orElseThrow();
        if (etudiant.getPfe() != null) {
            throw new IllegalStateException("Vous avez déjà un PFE.");
        }
        Sujet s = new Sujet();
        s.setTitre(r.getTitre());
        s.setDescription(r.getDescription());
        s.setTechnologies(r.getTechnologies());
        s.setEntrepriseAcceuil(r.getEntrepriseAccueil());
        s.setEncadProEv(r.getEncadrantPro());
        sujetRepo.save(s);
        PFE pfe = new PFE();
        pfe.setEtat(EtatPFE.DEPOSE);
        pfe.setSujet(s);
        if (etudiant.getNiveau() == Niveau.LICENCE) {
            pfe.setBinomeInvite(trouverBinome(r.getMatriculeBinome(), etudiant));
        }
        pfeRepo.save(pfe);
        etudiant.setPfe(pfe);
    }

    private Etudiant trouverBinome(String matricule, Etudiant moi) {
        if (matricule == null || matricule.isBlank()) {
            throw new IllegalStateException("Le matricule du binôme est obligatoire.");
        }
        Etudiant b = etudiantRepo.findByMatricule(matricule).orElseThrow(
                () -> new IllegalStateException("Matricule du binôme introuvable."));
        if (b.getId().equals(moi.getId()) || b.getNiveau() != Niveau.LICENCE
                || b.getPfe() != null) {
            throw new IllegalStateException("Cet étudiant ne peut pas être votre binôme.");
        }
        return b;
    }

    @PreAuthorize("hasRole('ETUDIANT')")
    public boolean estLicence(String username) {
        return etudiantRepo.findByUserUsername(username)
                .orElseThrow().getNiveau() == Niveau.LICENCE;
    }

    private SujetResponse versReponse(PFE p) {
        Sujet s = p.getSujet();
        return new SujetResponse(p.getId(), s.getTitre(), s.getDescription(),
                s.getTechnologies(), s.getEntrepriseAcceuil(),
                s.getEncadProEv(), p.getEtat());
    }

    @PreAuthorize("hasRole('ADMINISTRATEUR')")
    @Transactional(readOnly = true)
    public List<SujetResponse> listerSujets() {
        return pfeRepo.findAll().stream().map(this::versReponse).toList();
    }

    @PreAuthorize("hasRole('ADMINISTRATEUR')")
    @Transactional(readOnly = true)
    public SujetResponse trouverSujet(Integer pfeId) {
        return versReponse(pfeRepo.findById(pfeId).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND)));
    }

    @PreAuthorize("hasRole('ETUDIANT')")
    @Transactional(readOnly = true)
    public SujetResponse monSujet(String username) {
        PFE pfe = etudiantRepo.findByUserUsername(username).orElseThrow().getPfe();
        return pfe == null ? null : versReponse(pfe);
    }

    private Sujet monSujetModifiable(String username) {
        PFE pfe = etudiantRepo.findByUserUsername(username).orElseThrow().getPfe();
        if (pfe == null || pfe.getEtat() != EtatPFE.DEPOSE) {
            throw new IllegalStateException("Aucun sujet modifiable.");
        }
        return pfe.getSujet();
    }

    @PreAuthorize("hasRole('ETUDIANT')")
    @Transactional(readOnly = true)
    public UpdateSujetRequest preparerModification(String username) {
        Sujet s = monSujetModifiable(username);
        UpdateSujetRequest r = new UpdateSujetRequest();
        r.setTitre(s.getTitre());
        r.setDescription(s.getDescription());
        r.setTechnologies(s.getTechnologies());
        r.setEntrepriseAccueil(s.getEntrepriseAcceuil());
        r.setEncadrantPro(s.getEncadProEv());
        return r;
    }

    @PreAuthorize("hasRole('ETUDIANT')")
    @Transactional
    public void modifier(UpdateSujetRequest r, String username) {
        Sujet s = monSujetModifiable(username);
        s.setTitre(r.getTitre());
        s.setDescription(r.getDescription());
        s.setTechnologies(r.getTechnologies());
        s.setEntrepriseAcceuil(r.getEntrepriseAccueil());
        s.setEncadProEv(r.getEncadrantPro());
    }
}