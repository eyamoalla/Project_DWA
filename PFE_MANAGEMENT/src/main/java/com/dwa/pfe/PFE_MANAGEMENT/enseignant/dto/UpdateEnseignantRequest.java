package com.dwa.pfe.PFE_MANAGEMENT.enseignant.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter

public class UpdateEnseignantRequest {

    @NotBlank(message = "Le nom  est obligatoire.")
    private String nom;

    @NotBlank(message = "Le prénom est obligatoire.")
    private String prenom;

    @NotNull(message = "Le nbMaxPFE est obligatoire.")
    @Min(value = 1, message = "Le nombre maximum de PFE doit être au moins 1.")
    private Integer nbMaxPFE;

}
