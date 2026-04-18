package model;

import java.io.Serializable;

public class Note implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private int idEtudiant;
    private String nomEtudiant;
    private String prenomEtudiant;
    private String classe;
    private String matiere;
    private double valeur;

    public Note() {}

    public Note(int idEtudiant, String matiere, double valeur) {
        this.idEtudiant = idEtudiant;
        this.matiere = matiere;
        this.valeur = valeur;
    }

public int getIdNote() {
    return this.id; 
}


    
    public Note(int id, int idEtudiant, String nom, String prenom, String classe, String matiere, double valeur) {
        this.id = id;
        this.idEtudiant = idEtudiant;
        this.nomEtudiant = nom;
        this.prenomEtudiant = prenom;
        this.classe = classe;
        this.matiere = matiere;
        this.valeur = valeur;
    }

    // --- GETTERS ET SETTERS ---
    public int getId() { return id; }
  public void setIdNote(int id) { 
    this.id = id; 
}
    
    public int getIdEtudiant() { return idEtudiant; }
    public void setIdEtudiant(int idEtudiant) { this.idEtudiant = idEtudiant; }

    public String getNomEtudiant() { return nomEtudiant; }
    public void setNomEtudiant(String nomEtudiant) { this.nomEtudiant = nomEtudiant; }

    public String getPrenomEtudiant() { return prenomEtudiant; }
    public void setPrenomEtudiant(String prenomEtudiant) { this.prenomEtudiant = prenomEtudiant; }

    public String getClasse() { return classe; }
    public void setClasse(String classe) { this.classe = classe; }

    public String getMatiere() { return matiere; }
    public void setMatiere(String matiere) { this.matiere = matiere; }

    public double getValeur() { return valeur; }
    public void setValeur(double valeur) { this.valeur = valeur; }
}