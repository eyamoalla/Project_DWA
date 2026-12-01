package com.dwa.pfe.PFE_MANAGEMENT.enseignant.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.dwa.pfe.PFE_MANAGEMENT.PFE.repository.PFERepository;
import com.dwa.pfe.PFE_MANAGEMENT.enseignant.entity.Enseignant;
import com.dwa.pfe.PFE_MANAGEMENT.enseignant.repository.EnseignantRepository;

@ExtendWith(MockitoExtension.class)
class QuotaServiceTest {
    @Mock
    EnseignantRepository enseignantRepo;
    @Mock
    PFERepository pfeRepo;
    @InjectMocks
    QuotaService service;

    private void preparer(int max, long dejaEncadres) {
        Enseignant e = new Enseignant();
        e.setNbMaxPFE(max);
        when(enseignantRepo.findById(1L)).thenReturn(Optional.of(e));
        when(pfeRepo.countByEncadrantId(1L)).thenReturn(dejaEncadres);
    }

    @Test
    void calculePlacesRestantes() {
        preparer(5, 2);
        assertEquals(3, service.placesRestantes(1L));
    }

    @Test
    void accepteQuandPlaceLibre() {
        preparer(3, 2);
        assertDoesNotThrow(() -> service.verifierQuota(1L));
    }

    @Test
    void refuseQuandQuotaAtteint() {
        preparer(2, 2);
        assertThrows(IllegalStateException.class, () -> service.verifierQuota(1L));
    }
}