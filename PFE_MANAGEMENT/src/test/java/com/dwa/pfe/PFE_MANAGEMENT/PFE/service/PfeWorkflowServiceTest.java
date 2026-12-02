package com.dwa.pfe.PFE_MANAGEMENT.PFE.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.dwa.pfe.PFE_MANAGEMENT.PFE.entity.EtatPFE;
import com.dwa.pfe.PFE_MANAGEMENT.PFE.entity.PFE;
import com.dwa.pfe.PFE_MANAGEMENT.user.Role;

class PfeWorkflowServiceTest {
    PfeWorkflowService service = new PfeWorkflowService();

    private PFE pfe(EtatPFE etat) {
        PFE p = new PFE();
        p.setEtat(etat);
        return p;
    }

    @Test
    void adminValideUnPfeDepose() {
        PFE p = pfe(EtatPFE.DEPOSE);
        service.changerEtat(p, EtatPFE.VALIDE, Role.ADMINISTRATEUR);
        assertEquals(EtatPFE.VALIDE, p.getEtat());
    }

    @Test
    void enseignantEncadreUnPfeValide() {
        PFE p = pfe(EtatPFE.VALIDE);
        service.changerEtat(p, EtatPFE.ENCADRE, Role.ENSEIGNANT);
        assertEquals(EtatPFE.ENCADRE, p.getEtat());
    }

    @Test
    void desistementRamenePfeAValide() {
        PFE p = pfe(EtatPFE.ENCADRE);
        service.changerEtat(p, EtatPFE.VALIDE, Role.ENSEIGNANT);
        assertEquals(EtatPFE.VALIDE, p.getEtat());
    }

    @Test
    void refuseUneEtapeSautee() {
        PFE p = pfe(EtatPFE.DEPOSE);
        assertThrows(IllegalStateException.class,
                () -> service.changerEtat(p, EtatPFE.ENCADRE, Role.ENSEIGNANT));
        assertEquals(EtatPFE.DEPOSE, p.getEtat());
    }

    @Test
    void refuseUnMauvaisRole() {
        PFE p = pfe(EtatPFE.DEPOSE);
        assertThrows(IllegalStateException.class,
                () -> service.changerEtat(p, EtatPFE.VALIDE, Role.ETUDIANT));
    }

    @Test
    void refuseUnRetourEnArriere() {
        PFE p = pfe(EtatPFE.SOUTENU);
        assertThrows(IllegalStateException.class,
                () -> service.changerEtat(p, EtatPFE.ENCADRE, Role.ADMINISTRATEUR));
    }
}