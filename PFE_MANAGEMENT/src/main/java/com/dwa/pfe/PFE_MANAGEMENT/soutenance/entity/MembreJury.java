package com.dwa.pfe.PFE_MANAGEMENT.soutenance.entity;

import com.dwa.pfe.PFE_MANAGEMENT.enseignant.entity.Enseignant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;


@Getter 
@Setter
@Entity
public class MembreJury {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @ManyToOne
	    @JoinColumn(name = "soutenance_id", nullable = false)
	    private Soutenance soutenance;

	    @ManyToOne
	    @JoinColumn(name = "enseignant_id", nullable = false)
	    private Enseignant enseignant;

	    @Enumerated(EnumType.STRING)
	    @Column(nullable = false)
	    private RoleJury role;

}
