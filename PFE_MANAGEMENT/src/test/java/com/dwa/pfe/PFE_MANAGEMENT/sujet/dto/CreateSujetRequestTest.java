package com.dwa.pfe.PFE_MANAGEMENT.sujet.dto;

import static org.junit.jupiter.api.Assertions.assertEquals;

import jakarta.validation.Validation;
import org.junit.jupiter.api.Test;

class CreateSujetRequestTest {

    @Test
    void champsObligatoires() {
        var validator = Validation.buildDefaultValidatorFactory().getValidator();
        var erreurs = validator.validate(new CreateSujetRequest());
        assertEquals(4, erreurs.size()); // titre, description, technologies, entreprise
    }
}