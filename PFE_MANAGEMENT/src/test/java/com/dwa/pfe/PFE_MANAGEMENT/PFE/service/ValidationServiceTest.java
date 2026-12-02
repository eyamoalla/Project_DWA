package com.dwa.pfe.PFE_MANAGEMENT.PFE.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.Spy;
import com.dwa.pfe.PFE_MANAGEMENT.PFE.entity.EtatPFE;
import com.dwa.pfe.PFE_MANAGEMENT.PFE.entity.PFE;
import com.dwa.pfe.PFE_MANAGEMENT.PFE.repository.PFERepository;
import com.dwa.pfe.PFE_MANAGEMENT.etudiant.entity.Etudiant;
import com.dwa.pfe.PFE_MANAGEMENT.etudiant.entity.Niveau;

@ExtendWith(MockitoExtension.class)
class ValidationServiceTest {
    @Mock
    PFERepository pfeRepo;
    @Spy
    PfeWorkflowService workflow = new PfeWorkflowService();
    @InjectMocks
    ValidationService service;

    private PFE preparer(EtatPFE etat, Niveau niveau) {
        Etudiant e = new Etudiant();
        e.setNiveau(niveau);
        PFE pfe = new PFE();
        pfe.setEtat(etat);
        pfe.getEtudiants().add(e);
        when(pfeRepo.findById(1)).thenReturn(Optional.of(pfe));
        return pfe;
    }

    @Test
    void valideUnPfeIngenieur() {
        PFE pfe = preparer(EtatPFE.DEPOSE, Niveau.INGENIEUR);
        service.valider(1);
        assertEquals(EtatPFE.VALIDE, pfe.getEtat());
    }

    @Test
    void refuseLicenceSansBinome() {
        preparer(EtatPFE.DEPOSE, Niveau.LICENCE);
        assertThrows(IllegalStateException.class, () -> service.valider(1));
    }

    @Test
    void refusePfeDejaValide() {
        preparer(EtatPFE.VALIDE, Niveau.INGENIEUR);
        assertThrows(IllegalStateException.class, () -> service.valider(1));
    }
}