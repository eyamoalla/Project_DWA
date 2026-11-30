package com.dwa.pfe.PFE_MANAGEMENT.enseignant.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
public class CreateEnseignantRequest {
    @NotBlank(message = "Le nom d'utilisateur est obligatoire.")
    private String username;

    @NotBlank(message = "Le mot de passe est obligatoire.")
    @Size(min = 8, message = "Le mot de passe doit contenir au moins 8 caractères.")
    private String password;

    @NotBlank(message = "Le nom est obligatoire.")
    private String nom; 

    @NotBlank (message = "Le prénom est obligatoire.")
    private String prenom;

    @NotNull (message = "Le nbMaxPFE est obligatoire.")
    @Min(value = 1, message = "Le nombre maximum de PFE doit être au moins 1.")
    private Integer nbMaxPFE;
}
