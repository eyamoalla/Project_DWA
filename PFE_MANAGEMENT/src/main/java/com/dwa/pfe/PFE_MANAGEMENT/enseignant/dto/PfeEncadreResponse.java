package com.dwa.pfe.PFE_MANAGEMENT.enseignant.dto;

import com.dwa.pfe.PFE_MANAGEMENT.PFE.entity.EtatPFE;
import lombok.*;

@Getter
@AllArgsConstructor
public class PfeEncadreResponse {
    private String titre;
    private EtatPFE etat;
}