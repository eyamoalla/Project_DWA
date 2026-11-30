package com.dwa.pfe.PFE_MANAGEMENT.enseignant.dto;
import lombok.*;

@Getter
@AllArgsConstructor
public class EnseignantResponse {

       private Long id;
        private String nom;
        private String prenom;
        private int nbMaxPFE;
    
}
