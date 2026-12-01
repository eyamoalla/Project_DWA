package com.dwa.pfe.PFE_MANAGEMENT.enseignant.dto;

import com.dwa.pfe.PFE_MANAGEMENT.soutenance.entity.RoleJury;
import lombok.AllArgsConstructor;
import lombok.Getter;
import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@AllArgsConstructor
public class SoutenanceJuryResponse {

    private String titre;
    private LocalDate date;
    private LocalTime heure;
    private String salle;
    private RoleJury role;

}
