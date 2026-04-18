package model;

import java.io.Serializable;

/**
 * Classe représentant un paiement avec les informations détaillées.
 */
public class Paiement implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private int idInscription;

    private String nom;
    private String prenom;
    private String formation;
    
    private double montant;
    
    private String datePaiement;

    // --- Constructeurs ---

    public Paiement() {
    }

    // Constructeur complet (utile pour charger depuis la base de données)
    public Paiement(int id, int idInscription, String nom, String prenom, String formation, double montant, String datePaiement) {
        this.id = id;
        this.idInscription = idInscription;
        this.nom = nom;
        this.prenom = prenom;
        this.formation = formation;
        this.montant = montant;
        this.datePaiement = datePaiement;
    }

    // Constructeur sans ID (utile pour l'insertion SQL)
    public Paiement(int idInscription, String nom, String prenom, String formation, double montant, String datePaiement) {
        this.idInscription = idInscription;
        this.nom = nom;
        this.prenom = prenom;
        this.formation = formation;
        this.montant = montant;
        this.datePaiement = datePaiement;
    }

    // --- Getters et Setters ---

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdInscription() { return idInscription; }
    public void setIdInscription(int idInscription) { this.idInscription = idInscription; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getFormation() { return formation; }
    public void setFormation(String formation) { this.formation = formation; }

    public double getMontant() { return montant; }
    public void setMontant(double montant) { this.montant = montant; }

    public String getDatePaiement() { return datePaiement; }
    public void setDatePaiement(String datePaiement) { this.datePaiement = datePaiement; }

    // --- Méthode toString ---

    @Override
    public String toString() {
        return "Paiement [id=" + id + ", idInscription=" + idInscription + 
               ", nom=" + nom + ", prenom=" + prenom + ", formation=" + formation + 
               ", montant=" + montant + " FCFA, date=" + datePaiement + "]";
    }
}