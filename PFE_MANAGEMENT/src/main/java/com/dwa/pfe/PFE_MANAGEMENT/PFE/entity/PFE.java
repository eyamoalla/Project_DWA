package com.dwa.pfe.PFE_MANAGEMENT.PFE.entity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import com.dwa.pfe.PFE_MANAGEMENT.enseignant.entity.Enseignant;
import com.dwa.pfe.PFE_MANAGEMENT.etudiant.entity.Etudiant;
import com.dwa.pfe.PFE_MANAGEMENT.soutenance.entity.Soutenance;
import com.dwa.pfe.PFE_MANAGEMENT.sujet.entity.Sujet;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "pfes")
public class PFE {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id; 
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private EtatPFE etat;
	
	private BigDecimal note;
	
    @Column(columnDefinition = "TEXT")
	private String remarques;
    
	@Enumerated(EnumType.STRING)
    private Mention mention; 
	
	@OneToMany(mappedBy = "pfe")
	private List<Etudiant> etudiants = new ArrayList<>();
	
	@OneToOne
	@JoinColumn(name="sujet_id",nullable = false, unique = true)
	private Sujet sujet;
	
	@ManyToOne
	@JoinColumn(name = "encadrant_id")
	private Enseignant encadrant;
	
	@OneToOne(mappedBy= "pfe")
	private Soutenance soutenance;
	
	
	@ManyToOne
	@JoinColumn(name = "binome_invite_id")
	private Etudiant binomeInvite; 
	
	
}
