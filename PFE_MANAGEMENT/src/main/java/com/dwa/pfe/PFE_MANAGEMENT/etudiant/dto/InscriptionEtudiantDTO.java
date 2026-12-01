package com.dwa.pfe.PFE_MANAGEMENT.etudiant.dto;

import com.dwa.pfe.PFE_MANAGEMENT.etudiant.entity.Niveau;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class InscriptionEtudiantDTO {
	 @NotBlank(message = "Le nom d'utilisateur est obligatoire.")
	    private String username;

	    @NotBlank(message = "Le mot de passe est obligatoire.")
	    @Size(min = 8, message = "Le mot de passe doit contenir au moins 8 caractères.")
	    private String password;

	    @NotBlank(message = "La confirmation du mot de passe est obligatoire.")
	    private String confirmPassword;

	    @NotBlank(message = "Le matricule est obligatoire.")
		@Pattern(regexp = "\\d{8}", message = "Le matricule doit contenir 8 chiffres.")
	    private String matricule;

	    @NotBlank(message = "Le nom est obligatoire.")
	    private String nom;

	    @NotBlank(message = "Le prénom est obligatoire.")
	    private String prenom;

	    @NotNull(message = "Le niveau est obligatoire.")
	    private Niveau niveau;

	    @NotBlank(message = "La filière est obligatoire.")
	    private String filiere;

	  

	    public String getUsername() {
	        return username;
	    }

	    public void setUsername(String username) {
	        this.username = username;
	    }

	    public String getPassword() {
	        return password;
	    }

	    public void setPassword(String password) {
	        this.password = password;
	    }

	    public String getConfirmPassword() {
	        return confirmPassword;
	    }

	    public void setConfirmPassword(String confirmPassword) {
	        this.confirmPassword = confirmPassword;
	    }

	    public String getMatricule() {
	        return matricule;
	    }

	    public void setMatricule(String matricule) {
	        this.matricule = matricule;
	    }

	    public String getNom() {
	        return nom;
	    }

	    public void setNom(String nom) {
	        this.nom = nom;
	    }

	    public String getPrenom() {
	        return prenom;
	    }

	    public void setPrenom(String prenom) {
	        this.prenom = prenom;
	    }

	    public Niveau getNiveau() {
	        return niveau;
	    }

	    public void setNiveau(Niveau niveau) {
	        this.niveau = niveau;
	    }

	    public String getFiliere() {
	        return filiere;
	    }

	    public void setFiliere(String filiere) {
	        this.filiere = filiere;
	    }

}
