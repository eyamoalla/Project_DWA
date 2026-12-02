package com.dwa.pfe.PFE_MANAGEMENT.PFE.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.time.LocalDate;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.dwa.pfe.PFE_MANAGEMENT.PFE.entity.EtatPFE;
import com.dwa.pfe.PFE_MANAGEMENT.PFE.entity.PFE;
import com.dwa.pfe.PFE_MANAGEMENT.PFE.repository.PFERepository;
import com.dwa.pfe.PFE_MANAGEMENT.enseignant.entity.Enseignant;
import com.dwa.pfe.PFE_MANAGEMENT.enseignant.repository.EnseignantRepository;
import com.dwa.pfe.PFE_MANAGEMENT.enseignant.service.QuotaService;

@ExtendWith(MockitoExtension.class)
class AffectationServiceTest {
    @Mock
    PFERepository pfeRepo;
    @Mock
    QuotaService quotaService;
    @Mock
    EnseignantRepository enseignantRepo;
    AffectationService service;
    Enseignant prof;

    @BeforeEach
    void init() {
        service = new AffectationService(pfeRepo, quotaService, enseignantRepo,
                new PfeWorkflowService(), "2027-01-31");
        prof = new Enseignant();
        prof.setId(1L);
        when(enseignantRepo.findByUserUsername("prof")).thenReturn(Optional.of(prof));
    }

    private PFE pfe(EtatPFE etat, Enseignant encadrant) {
        PFE p = new PFE();
        p.setEtat(etat);
        p.setEncadrant(encadrant);
        when(pfeRepo.findById(1)).thenReturn(Optional.of(p));
        return p;
    }

    @Test
    void sujetValidePeutEtreChoisi() {
        PFE p = pfe(EtatPFE.VALIDE, null);
        service.choisirPfe(1, "prof");
        assertEquals(EtatPFE.ENCADRE, p.getEtat());
        assertSame(prof, p.getEncadrant());
    }

    @Test
    void sujetNonValideRefuse() {
        pfe(EtatPFE.DEPOSE, null);
        assertThrows(IllegalStateException.class, () -> service.choisirPfe(1, "prof"));
    }

    @Test
    void sujetDejaAffecteRefuse() {
        pfe(EtatPFE.ENCADRE, new Enseignant());
        assertThrows(IllegalStateException.class, () -> service.choisirPfe(1, "prof"));
    }

    @Test
    void desistementAvantLaDateLimite() {
        PFE p = pfe(EtatPFE.ENCADRE, prof);
        service.seDesister(1, "prof", LocalDate.of(2027, 1, 31));
        assertNull(p.getEncadrant());
        assertEquals(EtatPFE.VALIDE, p.getEtat());
    }

    @Test
    void desistementApresLaDateLimiteRefuse() {
        pfe(EtatPFE.ENCADRE, prof);
        assertThrows(IllegalStateException.class,
                () -> service.seDesister(1, "prof", LocalDate.of(2027, 2, 1)));
    }

    @Test
    void desistementPfeDunAutreRefuse() {
        Enseignant autre = new Enseignant();
        autre.setId(2L);
        pfe(EtatPFE.ENCADRE, autre);
        assertThrows(IllegalStateException.class,
                () -> service.seDesister(1, "prof", LocalDate.of(2027, 1, 1)));
    }
}