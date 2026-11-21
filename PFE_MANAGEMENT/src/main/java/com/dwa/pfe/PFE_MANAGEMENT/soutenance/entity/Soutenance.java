package com.dwa.pfe.PFE_MANAGEMENT.soutenance.entity;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

import com.dwa.pfe.PFE_MANAGEMENT.PFE.entity.PFE;
import com.dwa.pfe.PFE_MANAGEMENT.enseignant.entity.Enseignant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;


@Entity
@Getter
@Setter
public class Soutenance {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(nullable = false)
	    private LocalDate date;

	    @Column(nullable = false)
	    private LocalTime heure;

	    @Column(nullable = false)
	    private String salle;

	    @OneToOne
	    @JoinColumn(name = "pfe_id", nullable = false, unique = true)
	    private PFE pfe;

	    @ManyToMany
	    @JoinTable(
	        name = "soutenance_enseignants",
	        joinColumns = @JoinColumn(name = "soutenance_id"),
	        inverseJoinColumns = @JoinColumn(name = "enseignant_id")
	    )
	    private Map<String, Enseignant> jury = new HashMap<>();

	}

