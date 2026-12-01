package com.dwa.pfe.PFE_MANAGEMENT.PFE.dto;

import lombok.*;

@Getter
@AllArgsConstructor
public class SujetDispoResponse {
    private Integer pfeId; 
    private String titre;
    private String technologies;
    private String entreprise;
}