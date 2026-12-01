package com.dwa.pfe.PFE_MANAGEMENT.enseignant.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.dwa.pfe.PFE_MANAGEMENT.PFE.repository.PFERepository;
import com.dwa.pfe.PFE_MANAGEMENT.enseignant.dto.CreateEnseignantRequest;
import com.dwa.pfe.PFE_MANAGEMENT.enseignant.entity.Enseignant;
import com.dwa.pfe.PFE_MANAGEMENT.enseignant.repository.EnseignantRepository;
import com.dwa.pfe.PFE_MANAGEMENT.soutenance.repository.MembreJuryRepository;
import com.dwa.pfe.PFE_MANAGEMENT.user.UserService;

@ExtendWith(MockitoExtension.class)
class EnseignantServiceTest {
    @Mock
    EnseignantRepository enseignantRepo;
    @Mock
    UserService userService;
    @Mock
    PFERepository pfeRepo;
    @Mock
    MembreJuryRepository membreJuryRepo;
    @InjectMocks
    EnseignantService service;

    private CreateEnseignantRequest requete() {
        CreateEnseignantRequest r = new CreateEnseignantRequest();
        r.setUsername("prof2");
        r.setPassword("motdepasse");
        r.setNbMaxPFE(3);
        return r;
    }

    @Test
    void creationValide() {
        service.creerEnseignant(requete());
        verify(enseignantRepo).save(any(Enseignant.class));
    }

    @Test
    void refuseUsernameExistant() {
        when(userService.creerUtilisateur(any(), any(), any()))
                .thenThrow(new IllegalArgumentException("existe"));
        assertThrows(IllegalArgumentException.class,
                () -> service.creerEnseignant(requete()));
        verify(enseignantRepo, never()).save(any());
    }
}