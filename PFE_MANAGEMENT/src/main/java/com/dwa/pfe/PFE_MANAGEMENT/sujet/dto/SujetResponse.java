package com.dwa.pfe.PFE_MANAGEMENT.sujet.dto;

import com.dwa.pfe.PFE_MANAGEMENT.PFE.entity.EtatPFE;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class SujetResponse {
    private Integer pfeId;
    private String titre;
    private String description;
    private String technologies;
    private String entreprise;
    private String encadrantPro;
    private EtatPFE etat;
}