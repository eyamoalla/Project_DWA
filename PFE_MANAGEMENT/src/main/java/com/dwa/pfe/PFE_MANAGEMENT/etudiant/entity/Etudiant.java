package com.dwa.pfe.PFE_MANAGEMENT.etudiant.entity;

import com.dwa.pfe.PFE_MANAGEMENT.PFE.entity.PFE;
import com.dwa.pfe.PFE_MANAGEMENT.user.User;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Etudiant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String matricule;

    private String nom;
    private String prenom;
    
    @Enumerated(EnumType.STRING)
    private Niveau niveau;
    
    private String filiere;
    
    @OneToOne
    @JoinColumn(name = "user_id", unique = true)
    private User user;
    
    @ManyToOne
    @JoinColumn(name = "pfe_id")
    private PFE pfe;
}