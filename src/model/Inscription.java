package model;

import java.io.Serializable;

public class Inscription implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private int idEtudiant;
    private int idFormation;
    private String dateInscription;
    private String montant;
    
    private String nomEtudiant; 
    private String prenomEtudiant; 
    private String nomFormation;

    public Inscription() {}

    
    public Inscription(int idEtudiant, int idFormation, String dateInscription, String montant) {
        this.idEtudiant = idEtudiant;
        this.idFormation = idFormation;
        this.dateInscription = dateInscription;
        this.montant = montant;
    }



    public int getId() { 
        return id; 
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdEtudiant() { return idEtudiant; }
    public void setIdEtudiant(int idEtudiant) { this.idEtudiant = idEtudiant; }

    public int getIdFormation() { return idFormation; }
    public void setIdFormation(int idFormation) { this.idFormation = idFormation; }

    public String getDateInscription() { return dateInscription; }
    public void setDateInscription(String dateInscription) { this.dateInscription = dateInscription; }

    public void setMontant(String montant) { this.montant = montant; }
    public String getMontant() { return montant; }


    
    public String getNomEtudiant() { return nomEtudiant; }
    public void setNomEtudiant(String nom) { this.nomEtudiant = nom; }
    
    public String getPrenomEtudiant() { return prenomEtudiant; }
    public void setPrenomEtudiant(String prenom) { this.prenomEtudiant = prenom; }

    public String getNomFormation() { return nomFormation; }
    public void setNomFormation(String nom) { this.nomFormation = nom; }

    public int getEtudiantId() { return idEtudiant; }
    public String getNom() { return nomEtudiant; }
    
    public String getPrenom() { 
        return (prenomEtudiant != null) ? prenomEtudiant : ""; 
    }

    public int getIdInsc() { return id; }
    public String getFormation() { return nomFormation; }
    public String getDate() { return dateInscription; }
}