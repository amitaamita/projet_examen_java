package model;

import java.io.Serializable;

public class Inscription implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private int idEtudiant;
    private int idFormation;
    private String dateInscription;
    private String montant;
    
    // Champs pour l'affichage (Ajoute prenomEtudiant ici)
    private String nomEtudiant; 
    private String prenomEtudiant; // <--- AJOUTE CECI
    private String nomFormation;

    public Inscription() {}

    // ... (Gardez votre constructeur tel quel)

    // --- Getters et Setters mis à jour ---
    public String getNomEtudiant() { return nomEtudiant; }
    public void setNomEtudiant(String nom) { this.nomEtudiant = nom; }
    
    public String getPrenomEtudiant() { return prenomEtudiant; } // <--- AJOUTE CECI
    public void setPrenomEtudiant(String prenom) { this.prenomEtudiant = prenom; }

    public String getNomFormation() { return nomFormation; }
    public void setNomFormation(String nom) { this.nomFormation = nom; }

    // --- ALIAS UTILISÉS PAR LA VUE ---
    
    public int getEtudiantId() { return idEtudiant; }
    public String getNom() { return nomEtudiant; }
    
    // MODIFICATION ICI : On retourne le vrai prénom maintenant
    public String getPrenom() { 
        return (prenomEtudiant != null) ? prenomEtudiant : ""; 
    }

    public int getIdInsc() { return id; }
    public String getFormation() { return nomFormation; }
    public String getDate() { return dateInscription; }
    public String getMontant() { return montant; }
}