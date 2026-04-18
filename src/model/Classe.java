package model;

public class Classe {
    private int id;
    private String nom;

    public Classe() {}

    public Classe(int id, String nom) {
        this.id = id;
        this.nom = nom;
    }

    public Classe(String nom) {
        this.nom = nom;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }

    public void setId(int id) { this.id = id; }
    public void setNom(String nom) { this.nom = nom; }
}
