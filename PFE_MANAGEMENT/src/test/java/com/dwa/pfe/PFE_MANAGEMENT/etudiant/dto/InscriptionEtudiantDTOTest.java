package com.dwa.pfe.PFE_MANAGEMENT.etudiant.dto;

import static org.junit.jupiter.api.Assertions.assertFalse;
import jakarta.validation.Validation;
import org.junit.jupiter.api.Test;

class InscriptionEtudiantDTOTest {
    @Test
    void matriculeObligatoire() {
        var validator = Validation.buildDefaultValidatorFactory().getValidator();
        var dto = new InscriptionEtudiantDTO();
        dto.setMatricule("");
        assertFalse(validator.validateProperty(dto, "matricule").isEmpty());
    }
}