package com.dwa.pfe.PFE_MANAGEMENT.sujet.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateSujetRequest {
    @NotBlank(message = "Le titre est obligatoire.")
    @Size(max = 255, message = "Le titre est trop long.")
    private String titre;

    @NotBlank(message = "Les technologies sont obligatoires.")
    @Size(max = 255, message = "Les technologies sont trop longues.")
    private String technologies;

    @NotBlank(message = "L'entreprise est obligatoire.")
    @Size(max = 255, message = "L'entreprise est trop longue.")
    private String entrepriseAccueil;

    @NotBlank(message = "La description est obligatoire.")
    private String description;

    @Size(max = 255, message = "Nom encadrant pro est trop long.")
    private String encadrantPro;

    private String matriculeBinome;
}
