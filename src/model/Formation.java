package model;

public class Formation {
    private int id;
    private String nom;
    private String duree;
    private double prix;

    public Formation() {}

    public Formation(int id, String nom, String duree, double prix) {
        this.id = id;
        this.nom = nom;
        this.duree = duree;
        this.prix = prix;
    }

    public Formation(String nom, String duree, double prix) {
        this.nom = nom;
        this.duree = duree;
        this.prix = prix;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getDuree() { return duree; }
    public double getPrix() { return prix; }

    public void setId(int id) { this.id = id; }
    public void setNom(String nom) { this.nom = nom; }
    public void setDuree(String duree) { this.duree = duree; }
    public void setPrix(double prix) { this.prix = prix; }
}