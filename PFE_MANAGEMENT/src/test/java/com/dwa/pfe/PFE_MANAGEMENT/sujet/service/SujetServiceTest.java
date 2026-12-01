package com.dwa.pfe.PFE_MANAGEMENT.sujet.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.dwa.pfe.PFE_MANAGEMENT.PFE.entity.EtatPFE;
import com.dwa.pfe.PFE_MANAGEMENT.PFE.entity.PFE;
import com.dwa.pfe.PFE_MANAGEMENT.PFE.repository.PFERepository;
import com.dwa.pfe.PFE_MANAGEMENT.etudiant.entity.Etudiant;
import com.dwa.pfe.PFE_MANAGEMENT.etudiant.entity.Niveau;
import com.dwa.pfe.PFE_MANAGEMENT.etudiant.repository.EtudiantRepository;
import com.dwa.pfe.PFE_MANAGEMENT.sujet.dto.CreateSujetRequest;
import com.dwa.pfe.PFE_MANAGEMENT.sujet.dto.UpdateSujetRequest;
import com.dwa.pfe.PFE_MANAGEMENT.sujet.entity.Sujet;
import com.dwa.pfe.PFE_MANAGEMENT.sujet.repository.SujetRepository;

@ExtendWith(MockitoExtension.class)
class SujetServiceTest {
    @Mock
    SujetRepository sujetRepo;
    @Mock
    PFERepository pfeRepo;
    @Mock
    EtudiantRepository etudiantRepo;
    @InjectMocks
    SujetService service;

    private Etudiant etudiant(Niveau niveau) {
        Etudiant e = new Etudiant();
        e.setNiveau(niveau);
        when(etudiantRepo.findByUserUsername("etu")).thenReturn(Optional.of(e));
        return e;
    }

    private Sujet donnerPfe(Etudiant e, EtatPFE etat) {
        Sujet s = new Sujet();
        s.setTitre("Ancien titre");
        PFE pfe = new PFE();
        pfe.setEtat(etat);
        pfe.setSujet(s);
        e.setPfe(pfe);
        return s;
    }

    @Test
    void creationValide() {
        Etudiant e = etudiant(Niveau.INGENIEUR);
        service.deposer(new CreateSujetRequest(), "etu");
        verify(sujetRepo).save(any(Sujet.class));
        verify(pfeRepo).save(any(PFE.class));
        assertEquals(EtatPFE.DEPOSE, e.getPfe().getEtat());
    }

    @Test
    void refuseDeuxiemePfe() {
        donnerPfe(etudiant(Niveau.INGENIEUR), EtatPFE.DEPOSE);
        assertThrows(IllegalStateException.class,
                () -> service.deposer(new CreateSujetRequest(), "etu"));
        verify(pfeRepo, never()).save(any());
    }

    @Test
    void refuseLicenceSansMatriculeBinome() {
        etudiant(Niveau.LICENCE);
        assertThrows(IllegalStateException.class,
                () -> service.deposer(new CreateSujetRequest(), "etu"));
        verify(pfeRepo, never()).save(any());
    }

    @Test
    void modificationValide() {
        Sujet s = donnerPfe(etudiant(Niveau.INGENIEUR), EtatPFE.DEPOSE);
        UpdateSujetRequest r = new UpdateSujetRequest();
        r.setTitre("Nouveau titre");
        service.modifier(r, "etu");
        assertEquals("Nouveau titre", s.getTitre());
    }

    @Test
    void refuseModificationApresValidation() {
        Sujet s = donnerPfe(etudiant(Niveau.INGENIEUR), EtatPFE.VALIDE);
        assertThrows(IllegalStateException.class,
                () -> service.modifier(new UpdateSujetRequest(), "etu"));
        assertEquals("Ancien titre", s.getTitre());
    }

    @Test
    void consultationDeMonSujet() {
        donnerPfe(etudiant(Niveau.INGENIEUR), EtatPFE.DEPOSE);
        assertEquals("Ancien titre", service.monSujet("etu").getTitre());
    }
}