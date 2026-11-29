package com.dwa.pfe.PFE_MANAGEMENT.enseignant.entity;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import com.dwa.pfe.PFE_MANAGEMENT.user.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Enseignant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String prenom;

    private int nbMaxPFE;
    
    @OneToOne
    @JoinColumn(name = "user_id", unique = true)
    private User user;
}
