package com.dwa.pfe.PFE_MANAGEMENT.etudiant.service;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.Test;
import com.dwa.pfe.PFE_MANAGEMENT.etudiant.dto.InscriptionEtudiantDTO;
import com.dwa.pfe.PFE_MANAGEMENT.etudiant.repository.EtudiantRepository;
import com.dwa.pfe.PFE_MANAGEMENT.user.UserService;
import com.dwa.pfe.PFE_MANAGEMENT.user.Role;
import com.dwa.pfe.PFE_MANAGEMENT.etudiant.entity.Etudiant;

class EtudiantServiceTest {

    @Test
    void refuseMatriculeDejaUtilise() {
        EtudiantRepository repo = mock(EtudiantRepository.class);
        UserService userService = mock(UserService.class);
        EtudiantService service = new EtudiantService(repo, userService);
        InscriptionEtudiantDTO dto = new InscriptionEtudiantDTO();
        dto.setMatricule("A1");
        when(repo.existsByMatricule("A1")).thenReturn(true);
        assertThrows(IllegalArgumentException.class, () -> service.inscrireEtudiant(dto));
        verifyNoInteractions(userService); // no User was created
    }

    @Test
    void inscriptionValide() {
        EtudiantRepository repo = mock(EtudiantRepository.class);
        UserService userService = mock(UserService.class);
        InscriptionEtudiantDTO dto = new InscriptionEtudiantDTO();
        dto.setUsername("sami");
        dto.setPassword("password123");
        dto.setMatricule("A2");
        new EtudiantService(repo, userService).inscrireEtudiant(dto);
        verify(userService).creerUtilisateur("sami", "password123", Role.ETUDIANT);
        verify(repo).save(any(Etudiant.class));
    }

}